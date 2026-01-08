package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.details.transition.controller.DetailsTransitionController;
import com.oplus.gallery.photo_page.ui.section.pagecontainer.PhotoContainerSection;
import com.oplus.gallery.photopager.PhotoPager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContainerSection.kt */
/* loaded from: classes9.dex */
public final class qhf extends Lambda implements Function1<DetailsTransitionController.DisplayState, Unit> {
    final /* synthetic */ PhotoContainerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qhf(PhotoContainerSection photoContainerSection) {
        super(1);
        this.this$0 = photoContainerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DetailsTransitionController.DisplayState displayState) {
        invoke(displayState);
        return Unit.INSTANCE;
    }

    public final void invoke(DetailsTransitionController.DisplayState displayState) {
        PhotoContainerSection photoContainerSection = this.this$0;
        Integer value = photoContainerSection.D().I().o.getValue();
        boolean z = value != null && value.intValue() == 0;
        if (photoContainerSection.v != null && z && ((Boolean) photoContainerSection.w.getValue()).booleanValue()) {
            PhotoPager photoPager = photoContainerSection.f;
            if (photoPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager = null;
            }
            photoPager.removeCallbacks(photoContainerSection.v);
            PhotoPager photoPager2 = photoContainerSection.f;
            if (photoPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPager");
                photoPager2 = null;
            }
            photoPager2.post(photoContainerSection.v);
            photoContainerSection.v = null;
        }
    }
}
