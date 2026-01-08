package com.oplus.gallery.photo_page.ui.section.photopagersection;

import com.oplus.aiunit.vision.h2h;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerSection.kt */
/* loaded from: classes9.dex */
public final class r extends Lambda implements Function1<Integer, Unit> {
    final /* synthetic */ PhotoPagerSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r(PhotoPagerSection photoPagerSection) {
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
        PhotoPagerSection photoPagerSection = this.this$0;
        if (!photoPagerSection.B) {
            PhotoPageManagementViewModel S = ((PhotoViewModel) photoPagerSection.f13946a.B0()).S();
            Boolean value = ((PhotoViewModel) this.this$0.f13946a.B0()).S().A.getValue();
            if (value == null) {
                value = Boolean.FALSE;
            }
            PhotoPageManagementViewModel.n(S, !value.booleanValue(), null, 6);
        } else {
            photoPagerSection.B = false;
        }
        for (Function1 function1 : CollectionsKt.toList(this.this$0.n)) {
            function1.invoke(Integer.valueOf(i));
        }
        h2h a0 = PhotoPagerSection.a0(this.this$0).a0();
        a0.n(a0, "clickView");
    }
}
