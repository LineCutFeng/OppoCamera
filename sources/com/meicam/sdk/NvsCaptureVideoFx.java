package com.meicam.sdk;

import android.graphics.PointF;

/* loaded from: classes6.dex */
public class NvsCaptureVideoFx extends NvsFx {
    public static final int CAPTURE_VIDEOFX_TYPE_BUILTIN = 0;
    public static final int CAPTURE_VIDEOFX_TYPE_CUSTOM = 2;
    public static final int CAPTURE_VIDEOFX_TYPE_PACKAGE = 1;

    private native long nativeCaptureChangeDuration(long j, long j2);

    private native long nativeCaptureChangeOffsetPoint(long j, long j2);

    private native long nativeCaptureGetDuration(long j);

    private native long nativeCaptureGetOffsetPoint(long j);

    private native void nativeCaptureResetStartTime(long j);

    private native void nativeCaptureSetStartTime(long j, long j2);

    private native String nativeGetBuiltinCaptureVideoFxName(long j);

    private native String nativeGetCaptureVideoFxPackageId(long j);

    private native int nativeGetCaptureVideoFxType(long j);

    private native int nativeGetIndex(long j);

    private native PointF nativeMapPointFromImageCoordToParticeSystemCoord(long j, int i, int i2, PointF pointF);

    public long changeDuration(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCaptureChangeDuration(this.m_internalObject, j);
    }

    public long changeOffsetPoint(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeCaptureChangeOffsetPoint(this.m_internalObject, j);
    }

    public String getBuiltinCaptureVideoFxName() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBuiltinCaptureVideoFxName(this.m_internalObject);
    }

    public String getCaptureVideoFxPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptureVideoFxPackageId(this.m_internalObject);
    }

    public int getCaptureVideoFxType() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptureVideoFxType(this.m_internalObject);
    }

    public long getDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeCaptureGetDuration(this.m_internalObject);
    }

    public int getIndex() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetIndex(this.m_internalObject);
    }

    public long getOffsetPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeCaptureGetOffsetPoint(this.m_internalObject);
    }

    public PointF mapPointFromImageCoordToParticeSystemCoord(int i, int i2, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        return nativeMapPointFromImageCoordToParticeSystemCoord(this.m_internalObject, i, i2, pointF);
    }

    public void resetStartTime() {
        NvsUtils.checkFunctionInMainThread();
        nativeCaptureResetStartTime(this.m_internalObject);
    }

    public void setStartTime(long j) {
        NvsUtils.checkFunctionInMainThread();
        nativeCaptureSetStartTime(this.m_internalObject, j);
    }
}
