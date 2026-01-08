package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetailOverlayManger.kt */
/* loaded from: classes9.dex */
public final class ye5 extends Lambda implements Function1<lpf, Unit> {
    public static final ye5 INSTANCE = new ye5();

    public ye5() {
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
        lpf.getClass();
        kg8.c("PhotoDetailsOverlay", 3, new spf(lpf));
        lpf.f();
    }
}
