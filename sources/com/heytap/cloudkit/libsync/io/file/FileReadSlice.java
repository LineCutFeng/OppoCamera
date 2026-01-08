package com.heytap.cloudkit.libsync.io.file;

import com.oplus.aiunit.vision.el3;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes6.dex */
public class FileReadSlice implements IReadFileSlice {
    private static final String TAG = "FileReadSlice";
    private RandomAccessFile randomAccessFile;

    public FileReadSlice(RandomAccessFile randomAccessFile) {
        this.randomAccessFile = randomAccessFile;
    }

    @Override // com.heytap.cloudkit.libsync.io.file.IReadFileSlice
    public void close() {
        RandomAccessFile randomAccessFile = this.randomAccessFile;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Exception e) {
                el3.b(TAG, "readFileSlice IOException e:" + e.getMessage() + ", ");
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.file.IReadFileSlice
    public byte[] readFileSlice(long j, byte[] bArr) {
        try {
            int length = bArr.length;
            this.randomAccessFile.seek(j);
            long read = (long) this.randomAccessFile.read(bArr, 0, length);
            if (read >= 0) {
                return bArr;
            }
            el3.b(TAG, "readSlice failed randomAccessFile end offset:" + j + ", chunkSize:" + length);
            throw new FileNotFoundException("readSlice() randomAccessFile file read < 0. read:" + read);
        } catch (IOException e) {
            el3.b(TAG, "readFileSlice IOException e:" + e.getMessage());
            throw e;
        }
    }
}
