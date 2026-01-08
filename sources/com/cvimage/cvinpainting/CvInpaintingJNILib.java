package com.cvimage.cvinpainting;

import android.graphics.Bitmap;

/* loaded from: classes5.dex */
public class CvInpaintingJNILib {
    public static native int doInpainting(Bitmap bitmap, int[] iArr, int i, int i2, long j);

    public static native int doInpaintingWithMask(Bitmap bitmap, Bitmap bitmap2, int[] iArr, int i, int i2, long j);

    public static native String getSDKVersion();

    public static native long initCvInpaintingFromBuffer(int[] iArr);

    public static native void release(long j);

    public static native void setDebug();
}
