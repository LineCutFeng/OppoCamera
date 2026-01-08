package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public class EliminateOptions {
    private final EliminatePath mEliminatePath;
    private final int mExtractSize;
    private final boolean mIsEliminateAllPasserby;
    private final boolean mIsInteractiveSegmentationSupport;
    private final PasserbyInfo mPasserbyInfo;
    private final SegmentationInfo mSegmentationInfo;
    private final Bitmap mTextBitmap;

    public EliminateOptions(SegmentationInfo segmentationInfo, Bitmap bitmap, EliminatePath eliminatePath, PasserbyInfo passerbyInfo, boolean z, boolean z2, int i) {
        this.mSegmentationInfo = segmentationInfo;
        this.mTextBitmap = bitmap;
        this.mEliminatePath = eliminatePath;
        this.mPasserbyInfo = passerbyInfo;
        this.mIsEliminateAllPasserby = z;
        this.mIsInteractiveSegmentationSupport = z2;
        this.mExtractSize = i;
    }

    public EliminatePath getEliminatePath() {
        return this.mEliminatePath;
    }

    public int getExtractSize() {
        return this.mExtractSize;
    }

    public PasserbyInfo getPasserbyInfo() {
        return this.mPasserbyInfo;
    }

    public SegmentationInfo getSegmentationInfo() {
        return this.mSegmentationInfo;
    }

    public Bitmap getTextBitmap() {
        return this.mTextBitmap;
    }

    public boolean isEliminateAllPasserby() {
        return this.mIsEliminateAllPasserby;
    }

    public boolean isInteractiveSegmentationSupport() {
        return this.mIsInteractiveSegmentationSupport;
    }
}
