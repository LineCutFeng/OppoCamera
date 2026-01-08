package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicEffector.kt */
/* loaded from: classes10.dex */
public final class p4d extends Lambda implements Function1<mp6, Unit> {
    public static final p4d INSTANCE = new p4d();

    public p4d() {
        super(1);
    }

    public final void invoke(mp6 mp6) {
        Intrinsics.checkNotNullParameter(mp6, "it");
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }
}
