package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: BaseConditionManager.kt */
/* loaded from: classes9.dex */
public final class ho1 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $externalAppForegroundLimitSpeed;
    final /* synthetic */ Ref.BooleanRef $externalAppForegroundStopSync;
    final /* synthetic */ boolean $isForeground;
    final /* synthetic */ boolean $isInteractive;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ho1(boolean z, boolean z2, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, long j) {
        super(0);
        this.$isForeground = z;
        this.$isInteractive = z2;
        this.$externalAppForegroundLimitSpeed = booleanRef;
        this.$externalAppForegroundStopSync = booleanRef2;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[refreshAppState] isForeground:");
        sb.append(this.$isForeground);
        sb.append(", isInteractive:");
        sb.append(this.$isInteractive);
        sb.append(", externalAppForegroundLimitSpeed:");
        sb.append(this.$externalAppForegroundLimitSpeed.element);
        sb.append(", externalAppForegroundStopSync:");
        sb.append(this.$externalAppForegroundStopSync.element);
        sb.append(", costTime:");
        return lh0.a(System.currentTimeMillis(), this.$startTime, sb, "ms");
    }
}
