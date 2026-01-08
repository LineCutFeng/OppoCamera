package com.meicam.sdk;

/* loaded from: classes6.dex */
public class NvsTrackAnimatedSticker extends NvsAnimatedSticker {
    private native long nativeChangeTrackInPoint(long j, long j2);

    private native long nativeChangeTrackOutPoint(long j, long j2);

    private native boolean nativeGetTrackClipAffinityEnabled(long j);

    private native long nativeGetTrackInPoint(long j);

    private native long nativeGetTrackOutPoint(long j);

    private native void nativeMoveTrackPosition(long j, long j2);

    private native void nativeSetTrackClipAffinityEnabled(long j, boolean z);

    public long changeInPoint(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeTrackInPoint(this.m_internalObject, j);
    }

    public long changeOutPoint(long j) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeTrackOutPoint(this.m_internalObject, j);
    }

    public boolean getClipAffinityEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackClipAffinityEnabled(this.m_internalObject);
    }

    public long getInPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackInPoint(this.m_internalObject);
    }

    public long getOutPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackOutPoint(this.m_internalObject);
    }

    public void movePosition(long j) {
        NvsUtils.checkFunctionInMainThread();
        nativeMoveTrackPosition(this.m_internalObject, j);
    }

    public void setClipAffinityEnabled(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTrackClipAffinityEnabled(this.m_internalObject, z);
    }
}
