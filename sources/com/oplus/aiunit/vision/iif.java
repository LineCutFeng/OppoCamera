package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class iif extends Lambda implements Function1<PhotoPageManagementViewModel.PageTransitionState, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public iif(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        invoke(pageTransitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        PhotoContainerSection photoContainerSection = this.this$0;
        boolean z = false;
        photoContainerSection.o = pageTransitionState == PhotoPageManagementViewModel.PageTransitionState.EXITING || pageTransitionState == PhotoPageManagementViewModel.PageTransitionState.DESTROYED;
        PhotoPageManagementViewModel.PageTransitionState pageTransitionState2 = PhotoPageManagementViewModel.PageTransitionState.NEW;
        boolean z2 = pageTransitionState == PhotoPageManagementViewModel.PageTransitionState.ENTERING || pageTransitionState == PhotoPageManagementViewModel.PageTransitionState.PRESENTED;
        PhotoInputArgumentsViewModel.c value = PhotoContainerSection.c0(photoContainerSection).J().n.getValue();
        if (value != null && value.q) {
            z = true;
        }
        if (z2 && z) {
            PhotoPageManagementViewModel.n(PhotoContainerSection.c0(this.this$0).S(), true, "OPERATION_TYPE_ENTER", 2);
        }
    }
}
