package com.meicam.sdk;

/* loaded from: classes6.dex */
public class NvsClipCompoundCaption extends NvsCompoundCaption {
    private native long nativeChangeClipInPoint(long j, long j2);

    private native long nativeChangeClipOutPoint(long j, long j2);

    private native boolean nativeGetAbsoluteTimeUsed(long j);

    private native long nativeGetClipInPoint(long j);

    private native long nativeGetClipOutPoint(long j);

    private native void nativeMoveClipPosition(long j, long j2);

    private native void nativeSetAbsoluteTimeUsed(long j, boolean z);

    public long changeInPoint(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeClipInPoint(this.m_internalObject, j);
    }

    public long changeOutPoint(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeClipOutPoint(this.m_internalObject, j);
    }

    public boolean getAbsoluteTimeUsed() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAbsoluteTimeUsed(this.m_internalObject);
    }

    public long getInPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipInPoint(this.m_internalObject);
    }

    public long getOutPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipOutPoint(this.m_internalObject);
    }

    public void movePosition(long j) {
        NvsUtils.checkFunctionInMainThread();
        nativeMoveClipPosition(this.m_internalObject, j);
    }

    public void setAbsoluteTimeUsed(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAbsoluteTimeUsed(this.m_internalObject, z);
    }
}
