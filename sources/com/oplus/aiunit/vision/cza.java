package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImmersiveDecorationSection.kt */
/* loaded from: classes9.dex */
public final class cza extends Lambda implements Function0<List<? extends PhotoCropComponent>> {
    final /* synthetic */ cla<PhotoFragment, PhotoViewModel> $sectionPage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cza(cla<PhotoFragment, PhotoViewModel> cla) {
        super(0);
        this.$sectionPage = cla;
    }

    /* Return type fixed from 'java.util.List<com.oplus.gallery.photo_page.ui.section.immersivedecoration.component.PhotoCropComponent>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends PhotoCropComponent> invoke() {
        return CollectionsKt.listOf(new PhotoCropComponent(this.$sectionPage));
    }
}
