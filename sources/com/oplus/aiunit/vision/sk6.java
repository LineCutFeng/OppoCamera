package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorImageTransitionManager.kt */
/* loaded from: classes10.dex */
public final class sk6 extends Lambda implements Function0<String> {
    final /* synthetic */ float $constraintScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sk6(float f) {
        super(0);
        this.$constraintScale = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tue.b(new StringBuilder("[getFinalDisplayRect] trigger minHeight, constraintScale="), this.$constraintScale, ' ');
    }
}
