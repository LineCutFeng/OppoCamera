package com.oplus.tbluniformeditor.plugins.aieliminate.data;

/* loaded from: classes12.dex */
public class SegmentInfo {
    private final boolean mIsContentDoubtful;
    private final boolean mIsContentSensitive;
    private final SegmentationMetadata mMaskMetadata;
    private final int mSegmentCode;
    private final String mSegmentMsg;
    private final int mSegmentSpecificCode;

    public SegmentInfo(SegmentationMetadata segmentationMetadata, boolean z, boolean z2, int i, int i2, String str) {
        this.mMaskMetadata = segmentationMetadata;
        this.mIsContentSensitive = z;
        this.mIsContentDoubtful = z2;
        this.mSegmentCode = i;
        this.mSegmentSpecificCode = i2;
        this.mSegmentMsg = str;
    }

    public SegmentationMetadata getMaskMetadata() {
        return this.mMaskMetadata;
    }

    public int getSegmentCode() {
        return this.mSegmentCode;
    }

    public String getSegmentMsg() {
        return this.mSegmentMsg;
    }

    public int getSegmentSpecificCode() {
        return this.mSegmentSpecificCode;
    }

    public boolean isContentDoubtful() {
        return this.mIsContentDoubtful;
    }

    public boolean isContentSensitive() {
        return this.mIsContentSensitive;
    }
}
