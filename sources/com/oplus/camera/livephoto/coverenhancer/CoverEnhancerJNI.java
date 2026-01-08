package com.oplus.camera.livephoto.coverenhancer;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class CoverEnhancerJNI {
    static {
        System.loadLibrary("CoverEnhancerJNI");
    }

    public native int closeLib();

    public native long getVersion();

    public native int init();

    public native int openLib(String str, boolean z);

    public native int process(Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, boolean z, float f, float f2, int i, boolean z2, int[] iArr, int[] iArr2);

    public native int setParam(int i);

    public native int unInit();
}
