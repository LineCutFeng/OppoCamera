package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOutputChannelsViewModel.kt */
/* loaded from: classes8.dex */
public final class oig extends Lambda implements Function0<Unit> {
    final /* synthetic */ PhotoPageManagementViewModel.PageTransitionState $pageTransitionState;
    final /* synthetic */ nig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oig(nig nig, PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        super(0);
        this.this$0 = nig;
        this.$pageTransitionState = pageTransitionState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.j(this.$pageTransitionState);
    }
}
