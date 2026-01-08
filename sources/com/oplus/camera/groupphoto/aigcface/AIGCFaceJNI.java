package com.oplus.camera.groupphoto.aigcface;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class AIGCFaceJNI {
    static {
        System.loadLibrary("AIGCFaceJNI");
    }

    public native int closeLib();

    public native int getCameraMode();

    public native int getRes(byte[] bArr);

    public native int getResLength();

    public native long getVersion();

    public native int init();

    public native int openLib(String str, boolean z);

    public native int pasteFaces(Bitmap bitmap, Bitmap bitmap2, int i, int i2, byte[] bArr);

    public native int processAsync(Bitmap bitmap, byte[] bArr, byte[] bArr2, int i);

    public native int releaseMemory();

    public native int setParam(int i);

    public native int unInit();
}
