package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.systemdependencies.config.t1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpawnSystem.kt */
/* loaded from: classes8.dex */
public final class c3l extends Lambda implements Function1<t1, Unit> {
    public static final c3l INSTANCE = new c3l();

    public c3l() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(t1 t1Var) {
        invoke(t1Var);
        return Unit.INSTANCE;
    }

    public final void invoke(t1 t1Var) {
        Intrinsics.checkNotNullParameter(t1Var, "$this$lock");
        t1Var.k().f();
    }
}
