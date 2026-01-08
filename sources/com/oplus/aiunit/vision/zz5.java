package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vz5;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final class zz5 extends Lambda implements Function1<vz5.f<Comparable<Object>>, Unit> {
    public static final zz5 INSTANCE = new zz5();

    public zz5() {
        super(1);
    }

    public final void invoke(vz5.f<Comparable<Object>> fVar) {
        Intrinsics.checkNotNullParameter(fVar, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(vz5.f<Comparable<Object>> fVar) {
        invoke(fVar);
        return Unit.INSTANCE;
    }
}
