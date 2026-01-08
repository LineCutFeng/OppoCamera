package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.gallery.photo_page.ui.DynamicVisibility;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoCropComponent.kt */
/* loaded from: classes9.dex */
public final class clf extends Lambda implements Function1<PhotoPageManagementViewModel.PageTransitionState, Unit> {
    final /* synthetic */ PhotoCropComponent this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public clf(PhotoCropComponent photoCropComponent) {
        super(1);
        this.this$0 = photoCropComponent;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        invoke(pageTransitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        if (pageTransitionState.compareTo(PhotoPageManagementViewModel.PageTransitionState.EXITING) >= 0) {
            PhotoCropComponent photoCropComponent = this.this$0;
            DynamicVisibility dynamicVisibility = DynamicVisibility.HIDE_IMMEDIATELY;
            COUIEaseInterpolator cOUIEaseInterpolator = PhotoCropComponent.k;
            photoCropComponent.o(dynamicVisibility, "page_exit", elf.INSTANCE);
        }
    }
}
