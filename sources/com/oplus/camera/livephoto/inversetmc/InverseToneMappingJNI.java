package com.oplus.camera.livephoto.inversetmc;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class InverseToneMappingJNI {

    /* loaded from: classes7.dex */
    public class ColorChannel {
        public float fB;
        public float fG;
        public float fR;

        public ColorChannel() {
        }
    }

    static {
        System.loadLibrary("InverseToneMappingJNI");
    }

    public native int cancel();

    public native int closeLib();

    public native long getVersion();

    public native int init();

    public native int openLib(String str);

    public native int processImage(Bitmap bitmap, Bitmap bitmap2, HdrXmpInfo hdrXmpInfo);

    public native int readImage(Bitmap bitmap, Bitmap bitmap2, HdrXmpInfo hdrXmpInfo);

    public native int unInit();
}
