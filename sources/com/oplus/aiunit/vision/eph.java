package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationManager.kt */
/* loaded from: classes8.dex */
public final class eph extends Lambda implements Function1<jt1<?>, Unit> {
    final /* synthetic */ int $height;
    final /* synthetic */ int $width;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eph(int i, int i2) {
        super(1);
        this.$width = i;
        this.$height = i2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(jt1<?> jt1) {
        invoke(jt1);
        return Unit.INSTANCE;
    }

    public final void invoke(jt1<?> jt1) {
        Intrinsics.checkNotNullParameter(jt1, "it");
        int i = this.$width;
        int i2 = this.$height;
        jt1.z = jt1.i().c() != 0 && jt1.b != i2 && jt1.i().y() && jt1.k();
        jt1.f6034a = i;
        jt1.b = i2;
        jt1.i().D(i, i2, true);
    }
}
