package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: classes12.dex */
public class LayerRecognizeResult {
    private final Bitmap mCompleteMask;
    private final int mCompleteMaskArea;
    private final String mFlagType;
    private final boolean mIsCompleteResultExpand;
    private final boolean mIsOnlyPreComplete;
    private final boolean mIsRefuseEliminate;
    private final List<LayerInfo> mLayerInfoList;
    private final Bitmap mPersonMask;
    private final Bitmap mTextMask;

    public LayerRecognizeResult(@NonNull Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, boolean z3, Bitmap bitmap3, int i, List<LayerInfo> list, String str) {
        this.mCompleteMask = bitmap;
        this.mPersonMask = bitmap2;
        this.mIsOnlyPreComplete = z;
        this.mIsCompleteResultExpand = z2;
        this.mIsRefuseEliminate = z3;
        this.mTextMask = bitmap3;
        this.mCompleteMaskArea = i;
        this.mLayerInfoList = list;
        this.mFlagType = str;
    }

    public Bitmap getCompleteMask() {
        return this.mCompleteMask;
    }

    public int getCompleteMaskArea() {
        return this.mCompleteMaskArea;
    }

    public String getFlagType() {
        return this.mFlagType;
    }

    public List<LayerInfo> getLayerInfoList() {
        return this.mLayerInfoList;
    }

    public Bitmap getPersonMask() {
        return this.mPersonMask;
    }

    public Bitmap getTextMask() {
        return this.mTextMask;
    }

    public boolean isCompleteResultExpand() {
        return this.mIsCompleteResultExpand;
    }

    public boolean isLayerSelected() {
        return this.mIsCompleteResultExpand;
    }

    public boolean isOnlyPreComplete() {
        return this.mIsOnlyPreComplete;
    }

    public boolean isRefuseEliminate() {
        return this.mIsRefuseEliminate;
    }

    public void recycle() {
        this.mCompleteMask.recycle();
        Bitmap bitmap = this.mPersonMask;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.mTextMask;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
    }
}
