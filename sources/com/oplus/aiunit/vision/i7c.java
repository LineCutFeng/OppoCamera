package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapMaskAlphaAnimator.kt */
/* loaded from: classes8.dex */
public final class i7c extends Lambda implements Function0<String> {
    public static final i7c INSTANCE = new i7c();

    public i7c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "Animator scale not preloaded, fallback to sync get";
    }
}
