package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MapMaskAlphaAnimator.kt */
/* loaded from: classes8.dex */
public final class n7c extends Lambda implements Function0<String> {
    public static final n7c INSTANCE = new n7c();

    public n7c() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startAlphaAnimator: maskView is null, skip start animation";
    }
}
