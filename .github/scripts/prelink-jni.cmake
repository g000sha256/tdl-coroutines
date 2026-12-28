add_library(tdjni_bridge OBJECT ${jni_sources})
set_target_properties(tdjni_bridge PROPERTIES POSITION_INDEPENDENT_CODE ON)
target_link_libraries(tdjni_bridge PRIVATE Td::TdJsonStatic tdutils)
target_compile_definitions(tdjni_bridge PRIVATE TD_JSON_JAVA=1 PACKAGE_NAME="${TD_API_JAVA_PACKAGE}")
if (NOT ANDROID)
    target_include_directories(tdjni_bridge SYSTEM PRIVATE ${JNI_INCLUDE_DIRS})
endif ()

set(inputs)
foreach (target IN ITEMS tdjson_static tdjson_private tdclient tdcore tdapi tdmtproto tdnet
        tddb tdsqlite tde2e tdactor tdutils)
    list(APPEND inputs "$<TARGET_FILE:${target}>")
endforeach ()
list(APPEND inputs ${OPENSSL_LIBRARIES} ${ZLIB_LIBRARIES})

if (ANDROID)
    get_filename_component(toolchain "${CMAKE_CXX_COMPILER}" DIRECTORY)
    set(linker "${toolchain}/ld.lld")
    set(objcopy "${toolchain}/llvm-objcopy")
else ()
    find_program(linker ld.lld REQUIRED)
    find_program(objcopy llvm-objcopy REQUIRED)
endif ()
set(exports "${CMAKE_CURRENT_LIST_DIR}/jvm/jni.map")
set(prelink "${linker}" -shared --lto-O0 --plugin-opt=emit-llvm
        --undefined=JNI_OnLoad "--version-script=${exports}")
set_source_files_properties(tdjni.bc PROPERTIES LANGUAGE CXX COMPILE_OPTIONS "-x;ir;-fno-lto")

add_custom_command(OUTPUT tdjni.bc
        COMMAND ${prelink} $<TARGET_OBJECTS:tdjni_bridge> ${inputs} -o tdjni.bc
        DEPENDS tdjni_bridge $<TARGET_OBJECTS:tdjni_bridge> ${inputs} ${exports}
        COMMENT "Prelink TDLib, OpenSSL and zlib for JNI"
        COMMAND_EXPAND_LISTS VERBATIM)

add_library(tdjni_ir OBJECT tdjni.bc)
set_target_properties(tdjni_ir PROPERTIES POSITION_INDEPENDENT_CODE ON)
# COMDAT groups left by LTO can discard matching definitions from the static C++ runtime.
add_custom_command(OUTPUT tdjni.o
        COMMAND "${objcopy}" --remove-section=.group $<TARGET_OBJECTS:tdjni_ir> tdjni.o
        DEPENDS tdjni_ir $<TARGET_OBJECTS:tdjni_ir> VERBATIM)

add_library(tdjni SHARED tdjni.o)
set_target_properties(tdjni PROPERTIES LINKER_LANGUAGE CXX OUTPUT_NAME tdjsonjava)
target_link_libraries(tdjni PRIVATE "${OPENSSL_CRYPTO_LIBRARY}" ${CMAKE_DL_LIBS})
set_property(TARGET tdjni APPEND PROPERTY LINK_DEPENDS "${exports}")
target_link_options(tdjni PRIVATE -fuse-ld=lld
        "LINKER:--version-script=${exports}" "LINKER:--gc-sections,--icf=all,-z,defs")
if (ANDROID)
    target_link_libraries(tdjni PRIVATE log atomic)
else ()
    find_package(Threads REQUIRED)
    target_link_libraries(tdjni PRIVATE Threads::Threads)
    target_link_options(tdjni PRIVATE -static-libstdc++ -static-libgcc
            "LINKER:--strip-all,-O2,-z,noexecstack,-z,relro,-z,now")
endif ()
