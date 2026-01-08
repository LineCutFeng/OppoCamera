package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Queries.kt */
/* loaded from: classes8.dex */
public final class b54 extends Lambda implements Function0<String> {
    public static final b54 INSTANCE = new b54();

    public b54() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[rebuildQueryCache] Query cache should be clear before rebuilding.";
    }
}
