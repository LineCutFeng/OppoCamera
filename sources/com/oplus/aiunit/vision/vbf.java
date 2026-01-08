package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCastingSection.kt */
/* loaded from: classes9.dex */
public final class vbf extends Lambda implements Function1<PhotoPageManagementViewModel.PageTransitionState, Unit> {
    final /* synthetic */ PhotoCastingSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vbf(PhotoCastingSection photoCastingSection) {
        super(1);
        this.this$0 = photoCastingSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        invoke(pageTransitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        if (!pageTransitionState.isDoingTransition() && Intrinsics.areEqual(this.this$0.D().P().h().f.getValue(), Boolean.TRUE)) {
            PhotoPageManagementViewModel.n(this.this$0.D().S(), false, null, 6);
        }
    }
}
