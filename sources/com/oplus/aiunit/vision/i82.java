package com.oplus.aiunit.vision;

import android.graphics.PointF;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlurVM.kt */
/* loaded from: classes10.dex */
public final class i82 extends Lambda implements Function0<String> {
    final /* synthetic */ float $bottom;
    final /* synthetic */ PointF $center;
    final /* synthetic */ float $left;
    final /* synthetic */ float $right;
    final /* synthetic */ float $top;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i82(float f, float f2, float f3, float f4, PointF pointF) {
        super(0);
        this.$left = f;
        this.$top = f2;
        this.$right = f3;
        this.$bottom = f4;
        this.$center = pointF;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[calculateRecordPoints] rectF: [" + this.$left + ", " + this.$top + ", " + this.$right + ", " + this.$bottom + "], center: " + this.$center;
    }
}
