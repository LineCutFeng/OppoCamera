package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gsi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewSection.kt */
/* loaded from: classes10.dex */
public final class uuh extends Lambda implements Function1<ksi, Unit> {
    public static final uuh INSTANCE = new uuh();

    public uuh() {
        super(1);
    }

    public final void invoke(ksi ksi) {
        Intrinsics.checkNotNullParameter(ksi, "it");
        ksi.h.clear();
        gsi.d.getClass();
        ksi.m(ksi, gsi.b.b(ixa.class));
        ksi.m(ksi, gsi.b.b(whn.class));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ksi ksi) {
        invoke(ksi);
        return Unit.INSTANCE;
    }
}
