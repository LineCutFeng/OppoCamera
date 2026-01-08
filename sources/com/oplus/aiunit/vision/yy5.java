package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.xy5;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DynamicDistinctPriorityRateLimiter.kt */
/* loaded from: classes8.dex */
public final class yy5 extends Lambda implements Function3<xy5.e<Object>, Boolean, xy5.a, Unit> {
    public static final yy5 INSTANCE = new yy5();

    public yy5() {
        super(3);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(xy5.e<Object> eVar, Boolean bool, xy5.a aVar) {
        invoke(eVar, bool.booleanValue(), aVar);
        return Unit.INSTANCE;
    }

    public final void invoke(xy5.e<Object> eVar, boolean z, xy5.a aVar) {
        Intrinsics.checkNotNullParameter(eVar, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(aVar, "taskReply");
        aVar.a();
    }
}
