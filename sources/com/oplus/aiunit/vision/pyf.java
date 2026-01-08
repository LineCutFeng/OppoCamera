package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLnSSection.kt */
/* loaded from: classes9.dex */
public final class pyf extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isOlivePlayCompleted;
    final /* synthetic */ boolean $isOlivePlayedEnoughTime;
    final /* synthetic */ long $olivePlayedTime;
    final /* synthetic */ boolean $shouldHideResult;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pyf(boolean z, long j, boolean z2, boolean z3) {
        super(0);
        this.$isOlivePlayCompleted = z;
        this.$olivePlayedTime = j;
        this.$isOlivePlayedEnoughTime = z2;
        this.$shouldHideResult = z3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<onLongPressHandUp> isOlivePlayCompleted=" + this.$isOlivePlayCompleted + ", olivePlayedTime=" + this.$olivePlayedTime + ", isOlivePlayedEnoughTime=" + this.$isOlivePlayedEnoughTime + ", shouldHideResult=" + this.$shouldHideResult;
    }
}
