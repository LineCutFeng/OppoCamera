package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class cth extends Lambda implements Function0<String> {
    final /* synthetic */ float $constraintScale;
    final /* synthetic */ float $degree;
    final /* synthetic */ boolean $withAnimation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cth(float f, float f2, boolean z) {
        super(0);
        this.$degree = f;
        this.$constraintScale = f2;
        this.$withAnimation = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[rotateByWithConstraint] degree=" + this.$degree + " constraintScale=" + this.$constraintScale + " withAnimation=" + this.$withAnimation;
    }
}
