package com.oplus.ocs.ipu.watermark.jni;

import android.graphics.Bitmap;

/* loaded from: classes11.dex */
public class ColorSelectProcessor {
    static {
        System.loadLibrary("color_select");
        System.loadLibrary("c++_shared");
        System.loadLibrary("ColorMark");
    }

    public native String selectColor(Bitmap bitmap, int i);
}
