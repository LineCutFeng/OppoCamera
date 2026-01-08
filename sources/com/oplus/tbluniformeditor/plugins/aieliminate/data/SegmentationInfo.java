package com.oplus.tbluniformeditor.plugins.aieliminate.data;

/* loaded from: classes12.dex */
public class SegmentationInfo {
    private final int mCode;
    private final boolean mIsContentDoubtful;
    private final boolean mIsContentSensitive;
    private final boolean mIsSizeSupport;
    private final String mMessage;
    private final SegmentResult mSegmentResult;
    private final int mSpecificCode;

    public SegmentationInfo() {
        this.mIsSizeSupport = false;
        this.mSegmentResult = null;
        this.mIsContentSensitive = false;
        this.mIsContentDoubtful = false;
        this.mCode = -1;
        this.mSpecificCode = -1;
        this.mMessage = "";
    }

    public void clear() {
        SegmentResult segmentResult = this.mSegmentResult;
        if (segmentResult != null && segmentResult.getMask() != null) {
            this.mSegmentResult.getMask().recycle();
        }
    }

    public int getCode() {
        return this.mCode;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public SegmentResult getSegmentResult() {
        return this.mSegmentResult;
    }

    public int getSpecificCode() {
        return this.mSpecificCode;
    }

    public boolean isContentDoubtful() {
        return this.mIsContentDoubtful;
    }

    public boolean isContentSensitive() {
        return this.mIsContentSensitive;
    }

    public boolean isImageSizeSupport() {
        return this.mIsSizeSupport;
    }

    public boolean isSuccess() {
        if (this.mSegmentResult != null || ((this.mCode == 0 && this.mSpecificCode == 0) || isContentSensitive() || isContentDoubtful())) {
            return true;
        }
        return false;
    }

    public SegmentationInfo(SegmentResult segmentResult, boolean z, boolean z2, boolean z3, int i, int i2, String str) {
        this.mSegmentResult = segmentResult;
        this.mIsContentSensitive = z;
        this.mIsContentDoubtful = z2;
        this.mIsSizeSupport = z3;
        this.mCode = i;
        this.mSpecificCode = i2;
        this.mMessage = str;
    }
}
