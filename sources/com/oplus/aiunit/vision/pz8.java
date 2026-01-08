package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Typography;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class pz8 extends Lambda implements Function0<String> {
    final /* synthetic */ float $correctAngle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pz8(float f) {
        super(0);
        this.$correctAngle = f;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tue.b(new StringBuilder("[snapRotateBack] correct angle: "), this.$correctAngle, Typography.degree);
    }
}
