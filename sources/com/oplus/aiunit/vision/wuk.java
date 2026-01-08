package com.oplus.aiunit.vision;

import com.oplus.gallery.slidingshow_page.viewmodel.SlidingShowViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlidingShowViewModel.kt */
/* loaded from: classes10.dex */
public final class wuk extends Lambda implements Function1<vei, Unit> {
    final /* synthetic */ SlidingShowViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wuk(SlidingShowViewModel slidingShowViewModel) {
        super(1);
        this.this$0 = slidingShowViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vei vei) {
        invoke(vei);
        return Unit.INSTANCE;
    }

    public final void invoke(vei vei) {
        Intrinsics.checkNotNullParameter(vei, "newRange");
        this.this$0.c.j(vei.e());
        this.this$0.d.j(vei.e());
    }
}
