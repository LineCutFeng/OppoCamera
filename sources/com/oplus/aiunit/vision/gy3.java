package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentTransformManager.kt */
/* loaded from: classes8.dex */
public final class gy3 extends Lambda implements Function0<String> {
    final /* synthetic */ fs4 $animating;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gy3(fs4 fs4) {
        super(0);
        this.$animating = fs4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        fs4 fs4 = this.$animating;
        float f = fs4.b;
        float f2 = fs4.c;
        float f3 = fs4.f;
        StringBuilder a2 = d0f.a("[fallbackAnimationEulerValues][animating] T: (", f, ", ", f2, ", ");
        zl2.a(a2, fs4.d, "), S: ", fs4.e * ((float) 100), "%, R: ");
        return j61.a(a2, f3, "°");
    }
}
