package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoBrightenViewModel.kt */
/* loaded from: classes7.dex */
public final class kaf extends Lambda implements Function1<PhotoPageManagementViewModel.PageTransitionState, Unit> {
    final /* synthetic */ i9f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kaf(i9f i9f) {
        super(1);
        this.this$0 = i9f;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        invoke(pageTransitionState);
        return Unit.INSTANCE;
    }

    public final void invoke(PhotoPageManagementViewModel.PageTransitionState pageTransitionState) {
        this.this$0.x();
    }
}
