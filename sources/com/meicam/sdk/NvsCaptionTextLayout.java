package com.meicam.sdk;

import android.graphics.RectF;

/* loaded from: classes6.dex */
public class NvsCaptionTextLayout {
    protected long m_internalObject = 0;

    private native RectF nativeGetBoundingRectAtLine(long j, int i);

    private native RectF nativeGetGlyphBoundingRect(long j, int i, int i2);

    private native int nativeGetGlyphCountInLine(long j, int i);

    private native int nativeGetLineCount(long j);

    public RectF getBoundingRectAtLine(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBoundingRectAtLine(this.m_internalObject, i);
    }

    public RectF getGlyphBoundingRect(int i, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetGlyphBoundingRect(this.m_internalObject, i, i2);
    }

    public int getGlyphCountInLine(int i) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetGlyphCountInLine(this.m_internalObject, i);
    }

    public long getInternalObject() {
        return this.m_internalObject;
    }

    public int getLineCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLineCount(this.m_internalObject);
    }

    public void setInternalObject(long j) {
        this.m_internalObject = j;
    }
}
