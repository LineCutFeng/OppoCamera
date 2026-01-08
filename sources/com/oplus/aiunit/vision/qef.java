package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.concisephotopage.ui.section.masktips.PhotoConciseMaskTipsSection;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseMaskTipsSection.kt */
/* loaded from: classes8.dex */
public final class qef extends Lambda implements Function1<PhotoReactiveFoldViewModel.a, Unit> {
    final /* synthetic */ PhotoConciseMaskTipsSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qef(PhotoConciseMaskTipsSection photoConciseMaskTipsSection) {
        super(1);
        this.this$0 = photoConciseMaskTipsSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoReactiveFoldViewModel.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoReactiveFoldViewModel.a aVar) {
        View view = ((PhotoFragment) this.this$0.f13946a.w1()).getView();
        if (view != null) {
            view.postOnAnimation(new cz2(this.this$0, 4));
        }
    }
}
