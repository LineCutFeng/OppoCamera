package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.ull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EventDispatcher.kt */
/* loaded from: classes8.dex */
public final class yll extends Lambda implements Function1<okm.a, Unit> {
    final /* synthetic */ ull.a $gestureEvent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yll(ull.a aVar) {
        super(1);
        this.$gestureEvent = aVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(okm.a aVar) {
        invoke(aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(okm.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "subscriber");
        ull.a aVar2 = this.$gestureEvent;
        aVar.d(((ull.a.i) aVar2).f10869a, ((ull.a.i) aVar2).b, ((ull.a.i) aVar2).c, ((ull.a.i) aVar2).g, ((ull.a.i) aVar2).d, ((ull.a.i) aVar2).e, ((ull.a.i) aVar2).f);
    }
}
