package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapMaskAlphaAnimator.kt */
/* loaded from: classes8.dex */
public final class k7c extends Lambda implements Function0<String> {
    public static final k7c INSTANCE = new k7c();

    public k7c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "initAlphaAnimator: maskView is null, skip creating animator";
    }
}
