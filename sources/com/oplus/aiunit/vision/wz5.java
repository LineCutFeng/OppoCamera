package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final class wz5 extends Lambda implements Function1<vz5.b, Unit> {
    public static final wz5 INSTANCE = new wz5();

    public wz5() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vz5.b bVar) {
        invoke(bVar);
        return Unit.INSTANCE;
    }

    public final void invoke(vz5.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "it");
        bVar.a();
    }
}
