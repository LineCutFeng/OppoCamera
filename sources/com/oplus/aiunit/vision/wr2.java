package com.oplus.aiunit.vision;

import androidx.window.layout.FoldingFeature;
import com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CShotViewModel.kt */
/* loaded from: classes8.dex */
public final class wr2 extends Lambda implements Function0<String> {
    final /* synthetic */ FoldingFeature $foldingFeature;
    final /* synthetic */ BaseViewModel.FoldStatus $newFoldStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wr2(FoldingFeature foldingFeature, BaseViewModel.FoldStatus foldStatus) {
        super(0);
        this.$foldingFeature = foldingFeature;
        this.$newFoldStatus = foldStatus;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[observeFoldingFeatureFlow] foldingFeature changed ");
        FoldingFeature foldingFeature = this.$foldingFeature;
        sb.append(foldingFeature != null ? foldingFeature.getState() : null);
        sb.append(", newFoldStatus:");
        sb.append(this.$newFoldStatus);
        return sb.toString();
    }
}
