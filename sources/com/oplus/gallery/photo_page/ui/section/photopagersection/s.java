package com.oplus.gallery.photo_page.ui.section.photopagersection;

import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class s extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s(PhotoPagerSection photoPagerSection) {
        super(1);
        this.this$0 = photoPagerSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        PhotoPageManagementViewModel.n(((PhotoViewModel) this.this$0.f13946a.B0()).S(), true, "OPERATION_TYPE_DOUBLE", 2);
    }
}
