package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class jmg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldCleanPageTransition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jmg(boolean z) {
        super(0);
        this.$shouldCleanPageTransition = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doExitPositionTransition] no animations shouldCleanPageTransition: " + this.$shouldCleanPageTransition;
    }
}
