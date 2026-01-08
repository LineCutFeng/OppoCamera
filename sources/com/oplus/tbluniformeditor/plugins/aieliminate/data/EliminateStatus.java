package com.oplus.tbluniformeditor.plugins.aieliminate.data;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.tbluniformeditor.plugins.aieliminate.engine.IExecuteRequester;
import java.util.List;

/* loaded from: classes12.dex */
public class EliminateStatus {
    private final int mCompleteProgress;
    private final EliminateState mEliminateState;
    private final List<Integer> mEliminatedLayerIds;
    private final String mFlagType;
    private final boolean mIsLayerSelected;
    private final boolean mIsOnlyPreComplete;
    private final List<LayerInfo> mLayerInfoList;
    private final IExecuteRequester mRequester;
    private final CompletionInfo mResult;
    private final Bitmap mTextMask;

    public EliminateStatus(@NonNull EliminateState eliminateState, IExecuteRequester iExecuteRequester, CompletionInfo completionInfo, List<LayerInfo> list, int i, boolean z, boolean z2, String str, Bitmap bitmap, List<Integer> list2) {
        this.mEliminateState = eliminateState;
        this.mRequester = iExecuteRequester;
        this.mResult = completionInfo;
        this.mLayerInfoList = list;
        this.mCompleteProgress = i;
        this.mIsOnlyPreComplete = z;
        this.mIsLayerSelected = z2;
        this.mFlagType = str;
        this.mTextMask = bitmap;
        this.mEliminatedLayerIds = list2;
    }

    public int getCompleteProgress() {
        return this.mCompleteProgress;
    }

    public EliminateState getEliminateState() {
        return this.mEliminateState;
    }

    public List<Integer> getEliminatedLayerIds() {
        return this.mEliminatedLayerIds;
    }

    public String getFlagType() {
        return this.mFlagType;
    }

    public List<LayerInfo> getLayerInfoList() {
        return this.mLayerInfoList;
    }

    public IExecuteRequester getRequester() {
        return this.mRequester;
    }

    public CompletionInfo getResult() {
        return this.mResult;
    }

    public Bitmap getTextMask() {
        return this.mTextMask;
    }

    public boolean isLayerSelected() {
        return this.mIsLayerSelected;
    }

    public boolean isOnlyPreComplete() {
        return this.mIsOnlyPreComplete;
    }
}
