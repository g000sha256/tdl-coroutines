"""Zero the uninitialized alignment bytes left by Apple ranlib in the symbol index."""

import struct
import sys


def normalize(path):
    with open(path, "r+b") as archive:
        header = archive.read(68)
        if not header.startswith(b"!<arch>\n#1/"):
            raise ValueError(f"Unexpected archive format in {path}")
        name = archive.read(int(header[11:24])).rstrip(b"\0")
        if name not in (b"__.SYMDEF", b"__.SYMDEF SORTED"):
            raise ValueError(f"Unexpected symbol index {name!r} in {path}")

        entries_size, = struct.unpack("<I", archive.read(4))
        entries = archive.read(entries_size)
        strings_size, = struct.unpack("<I", archive.read(4))
        strings_start = archive.tell()
        strings = archive.read(strings_size)
        last = max(offset for offset, _ in struct.iter_unpack("<II", entries))
        end = strings.index(b"\0", last) + 1
        padding = strings_size - end
        if not 0 <= padding < 8 or strings_start + strings_size != 68 + int(header[56:66]):
            raise ValueError(f"Invalid symbol index in {path}")
        archive.seek(strings_start + end)
        archive.write(bytes(padding))


for argument in sys.argv[1:]:
    normalize(argument)
