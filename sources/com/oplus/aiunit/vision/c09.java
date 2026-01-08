package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;

/* compiled from: GestureStateMachine.kt */
/* loaded from: classes10.dex */
public final class c09 extends Lambda implements Function0<String> {
    final /* synthetic */ float $distanceX;
    final /* synthetic */ float $distanceY;
    final /* synthetic */ gy8 $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c09(float f, float f2, gy8 gy8) {
        super(0);
        this.$distanceX = f;
        this.$distanceY = f2;
        this.$it = gy8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calcOperationForScroll] distance: (" + this.$distanceX + ", " + this.$distanceY + ") -> " + Reflection.getOrCreateKotlinClass(this.$it.getClass()).getSimpleName();
    }
}
