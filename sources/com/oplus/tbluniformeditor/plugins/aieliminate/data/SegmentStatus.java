package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester;

/* loaded from: classes12.dex */
public class SegmentStatus {
    private final int mProgress;
    private final IExecuteRequester mRequester;
    private final SegmentState mSegmentState;
    private final SegmentationInfo mSegmentationInfo;

    public SegmentStatus(SegmentState segmentState, IExecuteRequester iExecuteRequester, SegmentationInfo segmentationInfo, int i) {
        this.mSegmentState = segmentState;
        this.mRequester = iExecuteRequester;
        this.mSegmentationInfo = segmentationInfo;
        this.mProgress = i;
    }

    public int getProgress() {
        return this.mProgress;
    }

    public IExecuteRequester getRequester() {
        return this.mRequester;
    }

    public SegmentState getSegmentState() {
        return this.mSegmentState;
    }

    public SegmentationInfo getSegmentationInfo() {
        return this.mSegmentationInfo;
    }
}
