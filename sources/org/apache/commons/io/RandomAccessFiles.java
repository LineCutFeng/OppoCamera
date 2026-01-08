package org.apache.commons.io;

import com.oplus.aiunit.vision.qum;
import java.io.RandomAccessFile;
import java.util.Objects;
import org.apache.commons.io.channels.FileChannels;

/* loaded from: classes3.dex */
public class RandomAccessFiles {
    public static boolean contentEquals(RandomAccessFile randomAccessFile, RandomAccessFile randomAccessFile2) {
        if (Objects.equals(randomAccessFile, randomAccessFile2)) {
            return true;
        }
        long length = length(randomAccessFile);
        long length2 = length(randomAccessFile2);
        if (length != length2) {
            return false;
        }
        if (length == 0 && length2 == 0) {
            return true;
        }
        return FileChannels.contentEquals(randomAccessFile.getChannel(), randomAccessFile2.getChannel(), 8192);
    }

    private static long length(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            return randomAccessFile.length();
        }
        return 0;
    }

    public static byte[] read(RandomAccessFile randomAccessFile, long j, int i) {
        randomAccessFile.seek(j);
        return IOUtils.toByteArray(new qum(randomAccessFile), i);
    }

    public static RandomAccessFile reset(RandomAccessFile randomAccessFile) {
        randomAccessFile.seek(0);
        return randomAccessFile;
    }
}
