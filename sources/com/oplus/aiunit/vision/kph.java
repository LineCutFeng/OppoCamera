package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationManager.kt */
/* loaded from: classes8.dex */
public final class kph extends Lambda implements Function1<jt1<?>, Unit> {
    final /* synthetic */ int $paddingBottom;
    final /* synthetic */ int $paddingTop;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kph(int i, int i2) {
        super(1);
        this.$paddingTop = i;
        this.$paddingBottom = i2;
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
        jt1.I(this.$paddingTop, this.$paddingBottom);
    }
}
