-keepattributes 'EnclosingMethod'
-keepattributes 'InnerClasses'

-keepclasseswithmembers class dev.g000sha256.tdl.internal.JsonClient {

    native <methods>;

}

-keepclasseswithmembers class dev.g000sha256.tdl.internal.JsonClient$LogMessageHandler {

    onLogMessage(int, java.lang.String);

}
