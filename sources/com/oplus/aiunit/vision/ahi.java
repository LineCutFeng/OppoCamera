package com.oplus.aiunit.vision;

import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecommendLocationQuery.kt */
/* loaded from: classes9.dex */
public final class ahi extends Lambda implements Function1<String, Set<String>> {
    public static final ahi INSTANCE = new ahi();

    public ahi() {
        super(1);
    }

    public final Set<String> invoke(String str) {
        return new HashSet();
    }
}
