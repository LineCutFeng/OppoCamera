package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationCast.kt */
/* loaded from: classes9.dex */
public final class mnh extends Lambda implements Function1<fbh, Unit> {
    final /* synthetic */ lnh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mnh(lnh lnh) {
        super(1);
        this.this$0 = lnh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(fbh fbh) {
        invoke(fbh);
        return Unit.INSTANCE;
    }

    public final void invoke(fbh fbh) {
        w5a w5a;
        if (fbh != null && (w5a = this.this$0.j) != null) {
            w5a.c(fbh.b, fbh.f4067a, fbh.c);
        }
    }
}
