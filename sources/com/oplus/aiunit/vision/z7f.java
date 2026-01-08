package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSection;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSection.kt */
/* loaded from: classes9.dex */
public final class z7f extends Lambda implements Function1<PhotoInputArgumentsViewModel.f, Unit> {
    final /* synthetic */ PhotoBrightenSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z7f(PhotoBrightenSection photoBrightenSection) {
        super(1);
        this.this$0 = photoBrightenSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoInputArgumentsViewModel.f fVar) {
        invoke(fVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoInputArgumentsViewModel.f fVar) {
        al2.b(new StringBuilder("subscribeLiveData. Input thumbnail is hdr bitmap? "), fVar.f, "PhotoBrightenSection", 3);
        if (fVar.f) {
            PhotoBrightenSection photoBrightenSection = this.this$0;
            int i = PhotoBrightenSection.r;
            photoBrightenSection.j0(true);
            PhotoBrightenSection photoBrightenSection2 = this.this$0;
            photoBrightenSection2.b0(photoBrightenSection2.d0());
        }
    }
}
