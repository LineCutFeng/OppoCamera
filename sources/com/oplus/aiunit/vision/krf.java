package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.details.DetailsPanelTransitionStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsViewModel.kt */
/* loaded from: classes7.dex */
public final class krf extends Lambda implements Function0<String> {
    final /* synthetic */ DetailsPanelTransitionStatus $status;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public krf(DetailsPanelTransitionStatus detailsPanelTransitionStatus) {
        super(0);
        this.$status = detailsPanelTransitionStatus;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyTransitionStatusChanged] status: " + this.$status;
    }
}
