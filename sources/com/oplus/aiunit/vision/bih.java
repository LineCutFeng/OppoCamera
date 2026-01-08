package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutFetcher.kt */
/* loaded from: classes8.dex */
public final class bih extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ dih<Object> $reply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bih(dih<Object> dih) {
        super(1);
        this.$reply = dih;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Float f) {
        invoke(f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        dih<Object> dih = this.$reply;
        if (!(f == dih.e)) {
            dih.e = f;
        }
        dih.j.invoke(Float.valueOf(f));
    }
}
