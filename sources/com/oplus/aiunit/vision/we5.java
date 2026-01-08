package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailOverlayManger.kt */
/* loaded from: classes9.dex */
public final class we5 extends Lambda implements Function1<lpf, Unit> {
    public static final we5 INSTANCE = new we5();

    public we5() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(lpf lpf) {
        invoke(lpf);
        return Unit.INSTANCE;
    }

    public final void invoke(lpf lpf) {
        Intrinsics.checkNotNullParameter(lpf, "it");
        lpf.k().i();
        if (!Intrinsics.areEqual(Boolean.valueOf(lpf.j()), lpf.g)) {
            lpf.k().h();
            lpf.g = Boolean.valueOf(lpf.j());
        }
    }
}
