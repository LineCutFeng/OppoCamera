package com.oplus.aiunit.vision;

import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RealBus.kt */
/* loaded from: classes8.dex */
public final class qfi extends Lambda implements Function1<g0d, WeakHashMap<Object, Object>> {
    public static final qfi INSTANCE = new qfi();

    public qfi() {
        super(1);
    }

    public final WeakHashMap<Object, Object> invoke(g0d g0d) {
        Intrinsics.checkNotNullParameter(g0d, "it");
        return new WeakHashMap<>();
    }
}
