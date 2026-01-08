package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class kkf extends Lambda implements Function1<a, Unit> {
    final /* synthetic */ tjf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kkf(tjf tjf) {
        super(1);
        this.this$0 = tjf;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(a aVar) {
        tjf tjf = this.this$0;
        if (tjf.n) {
            tjf.h(tjf, tjf.c.H().f.getValue());
        }
    }
}
