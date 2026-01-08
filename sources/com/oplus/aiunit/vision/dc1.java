package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioMixSystem.kt */
/* loaded from: classes8.dex */
public final class dc1 extends Lambda implements Function1<z9i, Unit> {
    public static final dc1 INSTANCE = new dc1();

    public dc1() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(z9i z9i) {
        invoke(z9i);
        return Unit.INSTANCE;
    }

    public final void invoke(z9i z9i) {
        Intrinsics.checkNotNullParameter(z9i, "$this$createQuery");
        z9i.a(jcc.l, kbh.g);
    }
}
