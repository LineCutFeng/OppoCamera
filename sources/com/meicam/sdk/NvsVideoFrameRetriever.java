package com.meicam.sdk;

import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public class NvsVideoFrameRetriever {
    public static final int CREATE_RETRIEVER_FLAG_PREFERENTIAL_DISABLE_COLOR_PRIMARIES = 8;
    public static final int CREATE_RETRIEVER_FLAG_PREFERENTIAL_EXPORT_HLG_RGB10A2_BITMAP = 16;
    public static final int CREATE_RETRIEVER_FLAG_PREFERENTIAL_USE_HARDWARE_READER = 1;
    public static final int VIDEO_FRAME_HEIGHT_GRADE_360 = 0;
    public static final int VIDEO_FRAME_HEIGHT_GRADE_480 = 1;
    public static final int VIDEO_FRAME_HEIGHT_GRADE_720 = 2;
    long m_internalReader = 0;

    /* loaded from: classes6.dex */
    public static class KeyFrameRange {
        public long nextKeyFrame;
        public long preKeyFrame;
    }

    public NvsVideoFrameRetriever(String str) {
        nativeCreateVideoRetrieverReader(str, 0);
    }

    private native void nativeCleanup(long j);

    private native void nativeCreateVideoRetrieverReader(String str, int i);

    private native Bitmap nativeGetFrameAtTime(long j, long j2, int i, int i2);

    private native KeyFrameRange nativeGetKeyFramePositionAtTime(long j, long j2);

    private native NvsVideoStreamInfo nativeGetNvVideoStreamInfo(long j);

    private native void nativeSetFrameTimeTolerance(long j, long j2);

    public void finalize() {
        release();
        super.finalize();
    }

    public Bitmap getFrameAtTime(long j, int i) {
        long j2 = this.m_internalReader;
        if (j2 == 0) {
            return null;
        }
        return nativeGetFrameAtTime(j2, j, i, 0);
    }

    public Bitmap getFrameAtTimeWithCustomVideoFrameHeight(long j, int i) {
        long j2 = this.m_internalReader;
        if (j2 == 0 || i <= 0) {
            return null;
        }
        return nativeGetFrameAtTime(j2, j, 0, i);
    }

    public KeyFrameRange getKeyFramePositionAtTime(long j) {
        return nativeGetKeyFramePositionAtTime(this.m_internalReader, j);
    }

    public NvsVideoStreamInfo getNvVideoStreamInfo() {
        long j = this.m_internalReader;
        if (j == 0) {
            return null;
        }
        return nativeGetNvVideoStreamInfo(j);
    }

    public void release() {
        long j = this.m_internalReader;
        if (j != 0) {
            nativeCleanup(j);
            this.m_internalReader = 0;
        }
    }

    public void setFrameTimeTolerance(long j) {
        long j2 = this.m_internalReader;
        if (j2 != 0) {
            nativeSetFrameTimeTolerance(j2, j);
        }
    }

    public NvsVideoFrameRetriever(String str, int i) {
        nativeCreateVideoRetrieverReader(str, i);
    }
}
