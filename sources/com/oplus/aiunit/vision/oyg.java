package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import com.oplus.gallery.photo_page.ui.section.photopagersection.PhotoPagerSection;
import com.oplus.gallery.photo_page.ui.section.supertext.PhotoSuperTextSection;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSuperTextSection.kt */
/* loaded from: classes9.dex */
public final class oyg extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoSuperTextSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oyg(PhotoSuperTextSection photoSuperTextSection) {
        super(1);
        this.this$0 = photoSuperTextSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        d e0;
        bd2.g((MutableLiveData) this.this$0.D().Z().e.getValue(), Boolean.valueOf(z));
        if (z) {
            PhotoPageManagementViewModel.n(this.this$0.D().S(), z, null, 6);
            PhotoSuperTextSection photoSuperTextSection = this.this$0;
            SuperTextSelectionLayout superTextSelectionLayout = photoSuperTextSection.d;
            if (superTextSelectionLayout != null) {
                PhotoPagerSection b0 = photoSuperTextSection.b0();
                if (b0 == null || (e0 = b0.e0(photoSuperTextSection.W())) == null) {
                    kg8.K("PhotoSuperTextSection", "attachSuperTextOverlayIfNeed, find photoSlot null", null);
                } else if (photoSuperTextSection.e != null) {
                    kg8.e("PhotoSuperTextSection", "attachSuperTextOverlayIfNeed, superTextOverlay is created, so return", null);
                } else {
                    ajl ajl = new ajl(superTextSelectionLayout);
                    e0.c(ajl);
                    photoSuperTextSection.e = ajl;
                }
            } else {
                kg8.K("PhotoSuperTextSection", "attachSuperTextOverlayIfNeed, can't bind superTextSelectionView because selectionLayout is null", null);
            }
        }
    }
}
