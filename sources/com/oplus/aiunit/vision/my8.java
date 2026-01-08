package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class my8 extends Lambda implements Function0<String> {
    final /* synthetic */ float $correctScale;
    final /* synthetic */ float $currentScale;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public my8(float f, float f2) {
        super(0);
        this.$currentScale = f;
        this.$correctScale = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[snapScaleBack] correct scale ");
        float f = (float) 100;
        sb.append(this.$currentScale * f);
        sb.append("%, to ");
        sb.append(this.$correctScale * f);
        sb.append('%');
        return sb.toString();
    }
}
