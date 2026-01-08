package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TraversalStaggerExt.kt */
/* loaded from: classes10.dex */
public final class l1n extends Lambda implements Function0<String> {
    public static final l1n INSTANCE = new l1n();

    public l1n() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setTraversalStagger] cannot replace traversalStagger! traversalStagger only can be set to it's target view.";
    }
}
