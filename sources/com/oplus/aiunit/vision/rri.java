package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderPass.kt */
/* loaded from: classes8.dex */
public final class rri extends Lambda implements Function2<Class<?>, uj9, Unit> {
    final /* synthetic */ pri this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rri(pri pri) {
        super(2);
        this.this$0 = pri;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Class<?> cls, uj9 uj9) {
        invoke(cls, uj9);
        return Unit.INSTANCE;
    }

    public final void invoke(Class<?> cls, uj9 uj9) {
        Intrinsics.checkNotNullParameter(cls, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(uj9, "value");
        if (uj9 instanceof ch9) {
            this.this$0.f8638a.getResources().w((ch9) uj9);
        } else if (uj9 instanceof z5i) {
            this.this$0.f8638a.getResources().a((z5i) uj9);
        } else if (uj9 instanceof ran) {
            this.this$0.f8638a.getResources().r((ran) uj9);
        }
    }
}
