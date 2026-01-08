package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AnimationControl.kt */
/* loaded from: classes9.dex */
public final class px0 extends Lambda implements Function0<String> {
    final /* synthetic */ float $constraintScale;
    final /* synthetic */ float $deltaScale;
    final /* synthetic */ float $xAngle;
    final /* synthetic */ float $yAngle;
    final /* synthetic */ mx0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public px0(float f, float f2, float f3, mx0 mx0, float f4) {
        super(0);
        this.$xAngle = f;
        this.$yAngle = f2;
        this.$constraintScale = f3;
        this.this$0 = mx0;
        this.$deltaScale = f4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tiltContent] xAngle:" + this.$xAngle + ", yAngle:" + this.$yAngle + ", constraintScale:" + this.$constraintScale + ", finalContentPose.scale:" + this.this$0.b.g.getScale() + ", deltaScale:" + this.$deltaScale;
    }
}
