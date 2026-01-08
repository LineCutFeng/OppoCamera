package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveWatermarkOperator.kt */
/* loaded from: classes9.dex */
public final class s8e extends Lambda implements Function1<Throwable, Unit> {
    public static final s8e INSTANCE = new s8e();

    public s8e() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        invoke(th);
        return Unit.INSTANCE;
    }

    public final void invoke(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        kg8.l("OliveWatermarkOperator", 3, "[removeWatermarkTargetVideoNormal] export cover err = ", th);
    }
}
