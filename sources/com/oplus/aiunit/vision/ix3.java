package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class ix3 extends Lambda implements Function1 {
    public static final ix3 INSTANCE = new ix3();

    public ix3() {
        super(1);
    }

    public final void invoke(Deferred deferred) {
        Intrinsics.checkNotNullParameter(deferred, "<anonymous parameter 0>");
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Deferred) obj);
        return Unit.INSTANCE;
    }
}
