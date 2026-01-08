package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;

/* compiled from: SolutionDecoder.kt */
/* loaded from: classes8.dex */
public final class zzk extends Lambda implements Function1<b2n, Unit> {
    final /* synthetic */ pan $valueRecord;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(pan pan) {
        super(1);
        this.$valueRecord = pan;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(b2n b2n) {
        invoke(b2n);
        return Unit.INSTANCE;
    }

    public final void invoke(b2n b2n) {
        Intrinsics.checkNotNullParameter(b2n, "newValue");
        this.$valueRecord.a().f2198a = b2n.f2198a;
        b2n a2 = this.$valueRecord.a();
        KClass<?> kClass = b2n.b;
        a2.getClass();
        Intrinsics.checkNotNullParameter(kClass, "<set-?>");
        a2.b = kClass;
        this.$valueRecord.a().c = b2n.c;
    }
}
