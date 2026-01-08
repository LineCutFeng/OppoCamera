package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class rz8 extends Lambda implements Function0<String> {
    final /* synthetic */ float $pivotX;
    final /* synthetic */ float $pivotY;
    final /* synthetic */ float $scale;
    final /* synthetic */ ky8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rz8(float f, float f2, float f3, ky8 ky8) {
        super(0);
        this.$scale = f;
        this.$pivotX = f2;
        this.$pivotY = f3;
        this.this$0 = ky8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[zoomIn] zoom to " + (this.$scale * ((float) 100)) + "% around pivot(" + this.$pivotX + ", " + this.$pivotY + "), content size: " + this.this$0.f + ", display size: " + this.this$0.g;
    }
}
