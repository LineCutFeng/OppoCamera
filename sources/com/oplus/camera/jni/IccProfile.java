package com.oplus.camera.jni;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.tsb;

/* loaded from: classes7.dex */
public class IccProfile {
    static {
        tsb.b("IccProfileJniForGallery");
    }

    public static native byte[] compressBitmap(Bitmap bitmap, int i);

    public static native int compressBitmapToFile(Bitmap bitmap, int i, String str);

    public static native int compressBitmapToFileForJpegr(Bitmap bitmap, int i, float f, String str);

    public static native byte[] convertYuv2JpegWithColorProfile(byte[] bArr, int i, int i2, int i3);

    public static native void writeHeifIccProfile(int i);

    public static native void writeJpegIccProfile(int i);
}
