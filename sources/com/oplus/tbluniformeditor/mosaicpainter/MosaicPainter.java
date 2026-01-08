package com.oplus.tbluniformeditor.mosaicpainter;

import android.content.res.AssetManager;

/* loaded from: classes12.dex */
public class MosaicPainter {
    public static final int ANDROID_LOG_DEBUG = 3;
    public static final int ANDROID_LOG_ERROR = 6;
    public static final int ANDROID_LOG_INFO = 4;
    public static final int ANDROID_LOG_VERBOSE = 2;
    public static final int ANDROID_LOG_WARN = 5;
    public static final int MOSAIC_PAINTER_AUTO_TYPE_BLUR = 2;
    public static final int MOSAIC_PAINTER_AUTO_TYPE_DOT = 1;
    public static final int MOSAIC_PAINTER_AUTO_TYPE_PIXEL = 0;
    public static final int MOSAIC_PAINTER_TYPE_BLUR = 3;
    public static final int MOSAIC_PAINTER_TYPE_BRUSH = 2;
    public static final int MOSAIC_PAINTER_TYPE_DOT = 1;
    public static final int MOSAIC_PAINTER_TYPE_PIXEL = 0;
    private long mNativeObj;

    /* loaded from: classes12.dex */
    public @interface MosaicPainterAutoType {
    }

    /* loaded from: classes12.dex */
    public @interface MosaicPainterType {
    }

    static {
        System.loadLibrary("MosaicPainterJNI");
    }

    public MosaicPainter(int i, int i2, int i3, float f, float f2, float f3) {
        this.mNativeObj = 0;
        this.mNativeObj = nInit(i, i2, i3, f, f2, f3);
    }

    public static void initAssertManager(AssetManager assetManager) {
        nInitAssertManager(assetManager);
    }

    private native void nAddPoints(float[] fArr);

    private native void nAutoMosaic(@MosaicPainterAutoType int i, int i2, int i3, int i4, float[] fArr);

    private native void nEndPaint();

    private native void nGetDrawingMosaicResult(int i, int i2, int i3, int i4, int i5, int i6);

    private native void nGetFullDrawMosaicResult(int i, int i2, int i3);

    private native long nInit(int i, int i2, int i3, float f, float f2, float f3);

    private static native void nInitAssertManager(AssetManager assetManager);

    private native void nRelease();

    private static native void nSetLogLevel(int i);

    private native void nStartPaint(@MosaicPainterType int i, float f, float[] fArr);

    public static void setLogLevel(int i) {
        nSetLogLevel(i);
    }

    public void addPoints(float[] fArr) {
        nAddPoints(fArr);
    }

    public void autoMosaic(@MosaicPainterAutoType int i, int i2, int i3, int i4, float[] fArr) {
        nAutoMosaic(i, i2, i3, i4, fArr);
    }

    public void endPaint() {
        nEndPaint();
    }

    public void getDrawingMosaicResult(int i, int i2, int i3, int i4, int i5, int i6) {
        nGetDrawingMosaicResult(i, i2, i3, i4, i5, i6);
    }

    public void getFullDrawMosaicResult(int i, int i2, int i3) {
        nGetFullDrawMosaicResult(i, i2, i3);
    }

    public boolean isValid() {
        if (this.mNativeObj != 0) {
            return true;
        }
        return false;
    }

    public void manualMosaic(@MosaicPainterType int i, int i2, int i3, int i4, float f, float[] fArr) {
        nManualMosaic(i, i2, i3, i4, f, fArr);
    }

    public native void nManualMosaic(@MosaicPainterType int i, int i2, int i3, int i4, float f, float[] fArr);

    public void release() {
        if (this.mNativeObj != 0) {
            nRelease();
            this.mNativeObj = 0;
        }
    }

    public void startPaint(@MosaicPainterType int i, float f, float[] fArr) {
        nStartPaint(i, f, fArr);
    }
}
