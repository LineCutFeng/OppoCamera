package com.oplus.vfxsdk.magicediteffect;

import android.graphics.Bitmap;
import android.view.Surface;

/* access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public class VFXNative {
    static {
        System.loadLibrary("vfxmagicediteffect");
    }

    public static native boolean checkBitmap(Bitmap bitmap);

    public static native void nativeClearCanvas(long j);

    public static native void nativeClearContent(long j);

    public static native void nativeClearSubData(long j);

    public static native void nativeDestroySurface(long j);

    public static native void nativeEnterLowEndMode(long j);

    public static native void nativeExit(long j);

    public static native void nativeHideSubImageByID(long j, int[] iArr);

    public static native long nativeInit(VFXInstance vFXInstance, float f, int i, boolean z);

    public static native void nativeReturnToWaitEliminateStatus(long j, int[] iArr);

    public static native void nativeSetAnimationRect(long j, int i, float f, float f2);

    public static native void nativeSetAnimationTime(long j, float[] fArr);

    public static native void nativeSetBlueColorStyle(long j);

    public static native void nativeSetCleanFaceBitmap(long j, Bitmap bitmap);

    public static native void nativeSetDisplayRect(long j, int i, int i2, int i3, int i4);

    public static native void nativeSetEliminateType(long j, int i);

    public static native void nativeSetImageBitmap(long j, Bitmap bitmap);

    public static native void nativeSetImageSize(long j, int i, int i2);

    public static native void nativeSetLightBitmap(long j, Bitmap bitmap);

    public static native void nativeSetLnsBitmap(long j, int i, Bitmap bitmap);

    public static native void nativeSetLnsBorderPoints(long j, int i, float[] fArr, int i2, int i3, int i4, int i5);

    public static native void nativeSetLnsCompleted(long j);

    public static native void nativeSetLnsShowInfo(long j, int i, int i2, int i3, int i4);

    public static native void nativeSetMaskBitmap(long j, int i, Bitmap bitmap);

    public static native void nativeSetNoiseBitmap(long j, Bitmap bitmap);

    public static native void nativeSetOutLineVisibility(long j, boolean z);

    public static native void nativeSetPointBitmap(long j, Bitmap bitmap);

    public static native void nativeSetReflectiveMask(long j, Bitmap bitmap);

    public static native void nativeSetResultFinish(long j);

    public static native void nativeSetStrokeSize(long j, float f);

    public static native void nativeSetSurface(long j, Surface surface);

    public static native void nativeSetUnRepairedImage(long j, Bitmap bitmap);

    public static native void nativeShowSubImageByID(long j, int[] iArr, boolean z);

    public static native void nativeStartDeBlurAnimation(long j, float f);

    public static native void nativeStartDetectAnimation(long j);

    public static native void nativeStartEliminate(long j, int[] iArr, float f);

    public static native void nativeStartFaceFocusAnimation(long j, float[] fArr, float f);

    public static native void nativeStartFaceRepairAnimation(long j, float f);

    public static native void nativeStartFaceScanAnimation(long j, float[] fArr, float f);

    public static native void nativeStartFirstStage(long j, int i, Bitmap bitmap);

    public static native void nativeStartGoReflectiveAnimation(long j, float f);

    public static native void nativeStartGridsAnimation(long j);

    public static native void nativeStartQualityEnhanceAnimation(long j, float f);

    public static native void nativeStartSecondStage(long j);

    public static native void nativeTouchEvent(long j, int i, float f, float f2);
}
