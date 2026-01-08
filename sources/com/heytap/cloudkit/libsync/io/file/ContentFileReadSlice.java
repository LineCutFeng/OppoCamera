package com.heytap.cloudkit.libsync.io.file;

import android.content.res.AssetFileDescriptor;
import com.oplus.aiunit.vision.s65;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes6.dex */
public class ContentFileReadSlice implements IReadFileSlice {
    private static final String TAG = "ContentFileReadSlice";
    private AssetFileDescriptor parcelFileDescriptor;

    public ContentFileReadSlice(AssetFileDescriptor assetFileDescriptor) {
        this.parcelFileDescriptor = assetFileDescriptor;
    }

    @Override // com.heytap.cloudkit.libsync.io.file.IReadFileSlice
    public void close() {
        AssetFileDescriptor assetFileDescriptor = this.parcelFileDescriptor;
        if (assetFileDescriptor != null) {
            try {
                assetFileDescriptor.close();
            } catch (Exception e) {
                s65.a(e, new StringBuilder("readFdSlice parcelFileDescriptor.close exception "), TAG);
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.file.IReadFileSlice
    public byte[] readFileSlice(long j, byte[] bArr) {
        FileInputStream fileInputStream = new FileInputStream(this.parcelFileDescriptor.getFileDescriptor());
        try {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() != 0) {
                ByteBuffer wrap = ByteBuffer.wrap(bArr);
                if (((long) channel.read(wrap, j)) >= 0) {
                    byte[] array = wrap.array();
                    fileInputStream.close();
                    return array;
                }
                throw new FileNotFoundException("readFdSlice fileChannel file read < 0.");
            }
            throw new FileNotFoundException("readFdSlice fileSize = 0 ${IOLogUtil.getFileLog(fileTransferTaskEntity!!)}");
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
