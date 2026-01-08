package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TileAdapter.kt */
/* loaded from: classes10.dex */
public final class b7m extends Lambda implements Function1<e7m, Unit> {
    public static final b7m INSTANCE = new b7m();

    public b7m() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(e7m e7m) {
        invoke(e7m);
        return Unit.INSTANCE;
    }

    public final void invoke(e7m e7m) {
        Intrinsics.checkNotNullParameter(e7m, "observer");
        e7m.c();
    }
}
