package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class zwk extends Lambda implements Function0<String> {
    final /* synthetic */ float $prePositionY;
    final /* synthetic */ gwk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zwk(float f, gwk gwk) {
        super(0);
        this.$prePositionY = f;
        this.this$0 = gwk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setContentSize] currentPose pre positionY:" + this.$prePositionY + ",after positionY:" + this.this$0.m.i.d;
    }
}
