package com.oua.util;

import android.util.Log;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.LongBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes4.dex */
public class BufferUtil {
    private static final String TAG = "com.oua.util.BufferUtil";

    public static ByteBuffer addByte(ByteBuffer byteBuffer, byte[] bArr) {
        byteBuffer.put(bArr);
        return byteBuffer;
    }

    public static ByteBuffer addFloat(ByteBuffer byteBuffer, float[] fArr) {
        byteBuffer.asFloatBuffer().put(fArr);
        return byteBuffer;
    }

    public static void copyBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        copyBuffer(byteBuffer, byteBuffer2, byteBuffer2.remaining());
    }

    public static void saveRawBuffer(ByteBuffer byteBuffer, String str) {
        try {
            Log.d(TAG, String.format("saveRawBuffer %s", str));
            FileChannel channel = new FileOutputStream(str).getChannel();
            channel.write(byteBuffer);
            channel.close();
            byteBuffer.flip();
        } catch (Exception e) {
            Log.e(TAG, e.toString());
        }
    }

    public static float[] toArray(FloatBuffer floatBuffer, int i) {
        if (i <= 0) {
            i = floatBuffer.remaining();
        }
        float[] fArr = new float[i];
        floatBuffer.get(fArr, 0, i);
        return fArr;
    }

    public static void copyBuffer(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i) {
        int limit = byteBuffer.limit();
        byteBuffer.limit(byteBuffer.position() + i);
        byteBuffer2.put(byteBuffer);
        byteBuffer.limit(limit);
    }

    public static long[] toArray(LongBuffer longBuffer, int i) {
        if (i <= 0) {
            i = longBuffer.remaining();
        }
        long[] jArr = new long[i];
        longBuffer.get(jArr, 0, i);
        return jArr;
    }
}
