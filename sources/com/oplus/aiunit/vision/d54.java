package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Queries.kt */
/* loaded from: classes8.dex */
public final class d54 extends Lambda implements Function0<String> {
    public static final d54 INSTANCE = new d54();

    public d54() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[rebuildQueryCache] Queries has not attach to ECSContext yet, ignore cache rebuilding request";
    }
}
