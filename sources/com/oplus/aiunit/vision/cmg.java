package com.oplus.aiunit.vision;

import android.graphics.Color;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class cmg extends Lambda implements Function0<String> {
    final /* synthetic */ xx0<Color> $transition;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cmg(xx0<Color> xx0) {
        super(0);
        this.$transition = xx0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doEnterBackgroundColorTransition] duration: " + this.$transition.f12306a + " startDelay: " + this.$transition.b;
    }
}
