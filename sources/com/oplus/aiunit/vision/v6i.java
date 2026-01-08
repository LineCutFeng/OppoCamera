package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.presentation.ProgressManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: ProgressManager.kt */
/* loaded from: classes8.dex */
public final class v6i extends Lambda implements Function0<String> {
    final /* synthetic */ float $durationDx;
    final /* synthetic */ int $dx;
    final /* synthetic */ float $finalDuration;
    final /* synthetic */ String $finalFlag;
    final /* synthetic */ int $flingPosition;
    final /* synthetic */ String $recommendFlag;
    final /* synthetic */ int $recommendPosition;
    final /* synthetic */ Ref.IntRef $startVelocity;
    final /* synthetic */ float $velocity;
    final /* synthetic */ ProgressManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v6i(float f, Ref.IntRef intRef, ProgressManager progressManager, int i, String str, String str2, int i2, int i3, float f2, float f3) {
        super(0);
        this.$velocity = f;
        this.$startVelocity = intRef;
        this.this$0 = progressManager;
        this.$recommendPosition = i;
        this.$recommendFlag = str;
        this.$finalFlag = str2;
        this.$flingPosition = i2;
        this.$dx = i3;
        this.$durationDx = f2;
        this.$finalDuration = f3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "fling velocity:" + this.$velocity + " startVelocity:" + this.$startVelocity.element + " currentPosition:" + this.this$0.c + " flingFriction:" + this.this$0.b.c + " recommendPosition:" + this.$recommendPosition + " recommendFlag:" + this.$recommendFlag + " finalFlag:" + this.$finalFlag + " currentFlag:" + this.this$0.e + " flingPosition:" + this.$flingPosition + " dx:" + this.$dx + " durationDx:" + this.$durationDx + " finalDuration:" + this.$finalDuration;
    }
}
