package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.ull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EventDispatcher.kt */
/* loaded from: classes8.dex */
public final class xll extends Lambda implements Function1<okm.a, Unit> {
    final /* synthetic */ ull.a $gestureEvent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xll(ull.a aVar) {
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
        aVar.e(((ull.a.g) aVar2).f10867a, ((ull.a.g) aVar2).b, ((ull.a.g) aVar2).c, ((ull.a.g) aVar2).g, ((ull.a.g) aVar2).d, ((ull.a.g) aVar2).e, ((ull.a.g) aVar2).f);
    }
}
