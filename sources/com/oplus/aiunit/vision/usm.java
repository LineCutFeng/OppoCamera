package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class usm extends Lambda implements Function0<String> {
    final /* synthetic */ float $velocityX;
    final /* synthetic */ float $velocityY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public usm(float f, float f2) {
        super(0);
        this.$velocityX = f;
        this.$velocityY = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        float f = this.$velocityX;
        float f2 = this.$velocityY;
        return "[onFling] velocity: (" + f + ", " + f2 + ")";
    }
}
