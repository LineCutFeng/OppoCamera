package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.Bitmap;

/* loaded from: classes12.dex */
public class EliminateRequesterParams {
    private final Bitmap bitmap;
    private final int extractSize;
    private final boolean isEliminateAllPasserby;
    private final boolean isInteractiveSegmentationSupport;
    private final PasserbyInfo passerbyInfo;
    private final EliminatePath path;
    private final SegmentationInfo segmentationInfo;
    private final Bitmap textBitmap;

    public EliminateRequesterParams(Bitmap bitmap, EliminatePath eliminatePath, SegmentationInfo segmentationInfo, Bitmap bitmap2, PasserbyInfo passerbyInfo, boolean z, boolean z2, int i) {
        this.bitmap = bitmap;
        this.path = eliminatePath;
        this.segmentationInfo = segmentationInfo;
        this.textBitmap = bitmap2;
        this.passerbyInfo = passerbyInfo;
        this.isEliminateAllPasserby = z;
        this.isInteractiveSegmentationSupport = z2;
        this.extractSize = i;
    }

    public Bitmap getBitmap() {
        return this.bitmap;
    }

    public int getExtractSize() {
        return this.extractSize;
    }

    public PasserbyInfo getPasserbyInfo() {
        return this.passerbyInfo;
    }

    public EliminatePath getPath() {
        return this.path;
    }

    public SegmentationInfo getSegmentationInfo() {
        return this.segmentationInfo;
    }

    public Bitmap getTextBitmap() {
        return this.textBitmap;
    }

    public boolean isEliminateAllPasserby() {
        return this.isEliminateAllPasserby;
    }

    public boolean isInteractiveSegmentationSupport() {
        return this.isInteractiveSegmentationSupport;
    }
}
