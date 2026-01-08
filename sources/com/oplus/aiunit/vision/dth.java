package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PreviewAnimControllerImpl.kt */
/* loaded from: classes11.dex */
public final class dth extends Lambda implements Function0<String> {
    final /* synthetic */ float $pivotX;
    final /* synthetic */ float $pivotY;
    final /* synthetic */ float $scale;
    final /* synthetic */ boolean $withAnimation;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dth(float f, float f2, float f3, boolean z) {
        super(0);
        this.$scale = f;
        this.$pivotX = f2;
        this.$pivotY = f3;
        this.$withAnimation = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[scale] scale=" + this.$scale + " pivotX=" + this.$pivotX + " pivotY=" + this.$pivotY + " withAnimation=" + this.$withAnimation;
    }
}
