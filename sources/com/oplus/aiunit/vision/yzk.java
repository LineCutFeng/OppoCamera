package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;

/* compiled from: SolutionDecoder.kt */
/* loaded from: classes8.dex */
public final class yzk extends Lambda implements Function1<b2n, Unit> {
    final /* synthetic */ b2n $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yzk(b2n b2n) {
        super(1);
        this.$value = b2n;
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
        b2n b2n2 = this.$value;
        b2n2.f2198a = b2n.f2198a;
        KClass<?> kClass = b2n.b;
        Intrinsics.checkNotNullParameter(kClass, "<set-?>");
        b2n2.b = kClass;
        this.$value.c = b2n.c;
    }
}
