package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlgoSourcePool.kt */
/* loaded from: classes9.dex */
public final class ko0 extends Lambda implements Function0<String> {
    public static final ko0 INSTANCE = new ko0();

    public ko0() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cancelExecutingEffect] failed, algo source is null.";
    }
}
