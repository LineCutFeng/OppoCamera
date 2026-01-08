package com.cv.imageapi;

import android.graphics.Bitmap;
import com.cv.imageapi.model.CvClassifyLabel;

/* loaded from: classes5.dex */
public class CvImageLibrary {
    static {
        System.loadLibrary("cv_image_understanding");
        System.loadLibrary("jni_cvimage_api");
    }

    public static native CvClassifyLabel[] cvClassifyImageBitmap(long j, Bitmap bitmap, int[] iArr);

    public static native String getVersion();

    public static native synchronized long initClassifyHandle(String str, String str2, String str3, int[] iArr);

    public static native synchronized long initHandle(int i, String str, int[] iArr);

    public static native float iqaGetScoreBitmap(long j, Bitmap bitmap, int[] iArr);

    public static native void releaseHandle(long j, int i, int[] iArr);

    public static native float[] saGetFeaturesBitmap(long j, Bitmap bitmap, int[] iArr);

    public static native void setDebug(boolean z);
}
