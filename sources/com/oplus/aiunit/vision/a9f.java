package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.brighten.PhotoBrightenSectionCompatLHDR;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenSectionCompatLHDR.kt */
/* loaded from: classes9.dex */
public final class a9f extends Lambda implements Function1<PhotoReactiveFoldViewModel.b, Unit> {
    final /* synthetic */ PhotoBrightenSectionCompatLHDR this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a9f(PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR) {
        super(1);
        this.this$0 = photoBrightenSectionCompatLHDR;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoReactiveFoldViewModel.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoReactiveFoldViewModel.b bVar) {
        if (bVar != null) {
            PhotoBrightenSectionCompatLHDR photoBrightenSectionCompatLHDR = this.this$0;
            Boolean valueOf = Boolean.valueOf(bVar.b.isClosed());
            if (!Intrinsics.areEqual(valueOf, photoBrightenSectionCompatLHDR.v) && photoBrightenSectionCompatLHDR.v != null) {
                kg8.c("PhotoBrightenSectionCompatLHDR", 3, new m8f(photoBrightenSectionCompatLHDR, valueOf));
                photoBrightenSectionCompatLHDR.o0(false, false);
                View view = photoBrightenSectionCompatLHDR.d;
                kkk kkk = photoBrightenSectionCompatLHDR.w;
                if (view != null) {
                    view.removeCallbacks(kkk);
                }
                View view2 = photoBrightenSectionCompatLHDR.d;
                if (view2 != null) {
                    view2.postOnAnimationDelayed(kkk, 800);
                }
            }
            photoBrightenSectionCompatLHDR.v = valueOf;
            return;
        }
        kg8.b("PhotoBrightenSectionCompatLHDR", 3, "subscribeLiveDataFromViewModel:foldStatus is null");
    }
}
