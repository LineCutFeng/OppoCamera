package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsInfoSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsInfoSection.kt */
/* loaded from: classes9.dex */
public final class dpf extends Lambda implements Function1<PhotoPageManagementViewModel.PageTransitionState, Unit> {
    final /* synthetic */ PhotoDetailsInfoSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dpf(PhotoDetailsInfoSection photoDetailsInfoSection) {
        super(1);
        this.this$0 = photoDetailsInfoSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        invoke(pageTransitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        if (this.this$0.h0()) {
            this.this$0.g0(false, false);
        }
    }
}
