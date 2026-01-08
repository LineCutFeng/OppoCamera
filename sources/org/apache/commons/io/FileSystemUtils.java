package org.apache.commons.io;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

@Deprecated
/* loaded from: classes3.dex */
public class FileSystemUtils {
    @Deprecated
    public static long freeSpace(String str) {
        return getFreeSpace(str);
    }

    @Deprecated
    public static long freeSpaceKb() {
        return freeSpaceKb(-1);
    }

    public static long getFreeSpace(String str) {
        Objects.requireNonNull(str, "pathStr");
        Path path = Paths.get(str, new String[0]);
        if (Files.exists(path, new LinkOption[0])) {
            return Files.getFileStore(path.toAbsolutePath()).getUsableSpace();
        }
        throw new IllegalArgumentException(path.toString());
    }

    @Deprecated
    public static long freeSpaceKb(long j) {
        return freeSpaceKb(FileUtils.current().getAbsolutePath(), j);
    }

    @Deprecated
    public static long freeSpaceKb(String str) {
        return freeSpaceKb(str, -1);
    }

    @Deprecated
    public static long freeSpaceKb(String str, long j) {
        return getFreeSpace(str) / 1024;
    }
}
