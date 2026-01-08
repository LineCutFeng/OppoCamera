package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* compiled from: PresentationSystem.kt */
/* loaded from: classes8.dex */
public final class krh extends Lambda implements Function2<hlb, hlb, Unit> {
    final /* synthetic */ nrh this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public krh(nrh nrh) {
        super(2);
        this.this$0 = nrh;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(hlb hlb, hlb hlb2) {
        invoke(hlb, hlb2);
        return Unit.INSTANCE;
    }

    public final void invoke(hlb hlb, hlb hlb2) {
        nrh nrh = this.this$0;
        KProperty<Object>[] kPropertyArr = nrh.w;
        nrh.l().B0(hlb2);
    }
}
