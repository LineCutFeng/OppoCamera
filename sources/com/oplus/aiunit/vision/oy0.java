package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimationControl.kt */
/* loaded from: classes10.dex */
public final class oy0 extends Lambda implements Function3<tx0, Float, Float, Unit> {
    public static final oy0 INSTANCE = new oy0();

    public oy0() {
        super(3);
    }

    public final void invoke(tx0 tx0, float f, float f2) {
        Intrinsics.checkNotNullParameter(tx0, "<anonymous parameter 0>");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(tx0 tx0, Float f, Float f2) {
        invoke(tx0, f.floatValue(), f2.floatValue());
        return Unit.INSTANCE;
    }
}
