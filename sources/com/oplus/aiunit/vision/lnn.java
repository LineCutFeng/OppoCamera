package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: VisibleAreaCalculator.kt */
/* loaded from: classes10.dex */
public final class lnn extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $childHeight;
    final /* synthetic */ Matrix $childMatrix;
    final /* synthetic */ float $childWidth;
    final /* synthetic */ Rect $visibleRect;
    final /* synthetic */ mnn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lnn(Matrix matrix, mnn mnn, float f, float f2, Rect rect) {
        super(0);
        this.$childMatrix = matrix;
        this.this$0 = mnn;
        this.$childWidth = f;
        this.$childHeight = f2;
        this.$visibleRect = rect;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Matrix matrix = this.$childMatrix;
        mnn mnn = this.this$0;
        Rect rect = this.$visibleRect;
        if (matrix.invert(mnn.f7253a)) {
            mnn.f7253a.mapRect(mnn.b, new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom));
        } else {
            n85.c("VisibleAreaCalculator", "[visibleAreaCalc] transform invert failed, source matrix is " + matrix, null);
        }
        RectF rectF = this.this$0.b;
        rectF.set(RangesKt.coerceAtMost(RangesKt.coerceAtLeast(rectF.left, 0.0f), this.$childWidth), RangesKt.coerceAtMost(RangesKt.coerceAtLeast(this.this$0.b.top, 0.0f), this.$childHeight), RangesKt.coerceAtMost(RangesKt.coerceAtLeast(this.this$0.b.right, 0.0f), this.$childWidth), RangesKt.coerceAtMost(RangesKt.coerceAtLeast(this.this$0.b.bottom, 0.0f), this.$childHeight));
        RectF rectF2 = this.this$0.b;
        float f = rectF2.left;
        float f2 = this.$childWidth;
        float f3 = rectF2.top;
        float f4 = this.$childHeight;
        rectF2.set(f / f2, f3 / f4, rectF2.right / f2, rectF2.bottom / f4);
    }
}
