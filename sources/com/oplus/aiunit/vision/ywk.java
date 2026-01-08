package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SlotGesture.kt */
/* loaded from: classes10.dex */
public final class ywk extends Lambda implements Function0<String> {
    final /* synthetic */ float $prePositionX;
    final /* synthetic */ gwk this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ywk(float f, gwk gwk) {
        super(0);
        this.$prePositionX = f;
        this.this$0 = gwk;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[setContentSize] currentPose pre positionX:" + this.$prePositionX + ",after positionX:" + this.this$0.m.i.c;
    }
}
