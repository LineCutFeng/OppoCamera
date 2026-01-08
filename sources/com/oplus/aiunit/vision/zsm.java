package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class zsm extends Lambda implements Function0<String> {
    final /* synthetic */ float $distanceX;
    final /* synthetic */ float $distanceY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zsm(float f, float f2) {
        super(0);
        this.$distanceX = f;
        this.$distanceY = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        float f = this.$distanceX;
        float f2 = this.$distanceY;
        return "[onScroll] scroll: (" + f + ", " + f2 + "), forbidden by multi-pointers";
    }
}
