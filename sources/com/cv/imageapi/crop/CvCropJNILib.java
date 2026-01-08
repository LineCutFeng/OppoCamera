package com.cv.imageapi.crop;

import android.graphics.Rect;

/* loaded from: classes5.dex */
public class CvCropJNILib {
    static {
        System.loadLibrary("op_cv");
        System.loadLibrary("cv_crop");
    }

    public static native String getVersion();

    public static native long initCropBackboneFromFile(String str, int[] iArr);

    public static native long initCropFromFile(String str, int[] iArr);

    public static native long initDetFromFile(String str, int[] iArr);

    public static native long initPipeline(int[] iArr);

    public static native int releaseCrop(long j);

    public static native int releaseCropBackbone(long j);

    public static native int releaseDet(long j);

    public static native int releasePipeline(long j);

    public static native Rect[] runCropPipeline(long j, long j2, long j3, long j4, byte[] bArr, int i, int i2, float[] fArr, Rect[] rectArr, int[] iArr);

    public static native void setDebug();

    public static native int testDet(long j, byte[] bArr, int i, int i2, float f);
}
