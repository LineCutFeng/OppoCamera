package com.oplus.aiunit.vision;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.okm;
import com.oplus.aiunit.vision.ull;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EventDispatcher.kt */
/* loaded from: classes8.dex */
public final class hml extends Lambda implements Function1<okm.a, Unit> {
    final /* synthetic */ ull.a $gestureEvent;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hml(ull.a aVar) {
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
        ull.a.d dVar = (ull.a.d) this.$gestureEvent;
        MotionEvent motionEvent = dVar.f10864a;
        aVar.f(dVar.b, dVar.c, dVar.d);
    }
}
