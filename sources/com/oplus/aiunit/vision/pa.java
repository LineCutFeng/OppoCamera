package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIEliminateFuncGuard.kt */
/* loaded from: classes8.dex */
public final class pa extends Lambda implements Function0<Set<? extends Integer>> {
    public static final pa INSTANCE = new pa();

    public pa() {
        super(0);
    }

    /* Return type fixed from 'java.util.Set<java.lang.Integer>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final Set<? extends Integer> invoke() {
        return SetsKt.setOf((Object[]) new Integer[]{12, 8, 9, 10});
    }
}
