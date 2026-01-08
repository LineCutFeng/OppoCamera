package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.Deferred;

/* compiled from: CoBoxAssetManager.kt */
/* loaded from: classes8.dex */
public final class jx3 extends Lambda implements Function3 {
    public static final jx3 INSTANCE = new jx3();

    public jx3() {
        super(3);
    }

    public final void invoke(Deferred deferred, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(deferred, "<anonymous parameter 0>");
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((Deferred) obj, obj2, ((Boolean) obj3).booleanValue());
        return Unit.INSTANCE;
    }
}
