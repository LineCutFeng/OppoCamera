package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TransformSystem.kt */
/* loaded from: classes8.dex */
public final class xsm extends Lambda implements Function0<String> {
    final /* synthetic */ float $angle;
    final /* synthetic */ ldj $detector;
    final /* synthetic */ float $rotatePivotX;
    final /* synthetic */ float $rotatePivotY;
    final /* synthetic */ float $scale;
    final /* synthetic */ float $scalePivotX;
    final /* synthetic */ float $scalePivotY;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xsm(float f, float f2, float f3, ldj ldj, float f4, float f5, float f6) {
        super(0);
        this.$scale = f;
        this.$scalePivotX = f2;
        this.$scalePivotY = f3;
        this.$detector = ldj;
        this.$angle = f4;
        this.$rotatePivotX = f5;
        this.$rotatePivotY = f6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        float f = this.$scale;
        float f2 = this.$scalePivotX;
        float f3 = this.$scalePivotY;
        ldj ldj = this.$detector;
        float f4 = ldj.h / ldj.g;
        if (f4 < 0.01f) {
            f4 = 0.01f;
        }
        float f5 = this.$angle;
        float f6 = this.$rotatePivotX;
        float f7 = this.$rotatePivotY;
        StringBuilder a2 = d0f.a("[onScaleRotateBegin] scale: ", f, "@(", f2, ", ");
        zl2.a(a2, f3, ")->Δ:", f4, ", rotate: ");
        zl2.a(a2, f5, "°@(", f6, ", ");
        a2.append(f7);
        a2.append(")->Δ:");
        a2.append((float) ((((double) (ldj.k - ldj.j)) * 180.0d) / 3.141592653589793d));
        a2.append("°");
        return a2.toString();
    }
}
