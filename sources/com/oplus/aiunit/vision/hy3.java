package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentTransformManager.kt */
/* loaded from: classes8.dex */
public final class hy3 extends Lambda implements Function0<String> {
    final /* synthetic */ pt4 $transform;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hy3(pt4 pt4) {
        super(0);
        this.$transform = pt4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        pt4 pt4 = this.$transform;
        float f = pt4.b;
        float f2 = pt4.c;
        float f3 = pt4.f;
        StringBuilder a2 = d0f.a("[fallbackAnimationEulerValues][transform] T: (", f, ", ", f2, ", ");
        zl2.a(a2, pt4.d, "), S: ", pt4.e * ((float) 100), "%, R: ");
        return j61.a(a2, f3, "°");
    }
}
