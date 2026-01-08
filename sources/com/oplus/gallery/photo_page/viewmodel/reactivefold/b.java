package com.oplus.gallery.photo_page.viewmodel.reactivefold;

import androidx.window.layout.FoldingFeature;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoReactiveFoldViewModel.kt */
/* loaded from: classes8.dex */
public final class b extends Lambda implements Function0<String> {
    final /* synthetic */ FoldingFeature $foldingFeature;
    final /* synthetic */ PhotoReactiveFoldViewModel.FoldStatus $newFoldStatus;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(FoldingFeature foldingFeature, PhotoReactiveFoldViewModel.FoldStatus foldStatus) {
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
