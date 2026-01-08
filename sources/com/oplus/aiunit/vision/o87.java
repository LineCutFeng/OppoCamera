package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EnginePlayingTimeManager.kt */
/* loaded from: classes11.dex */
public final class o87 extends Lambda implements Function0<String> {
    final /* synthetic */ d6a $clip;
    final /* synthetic */ long $endTimeMillis;
    final /* synthetic */ long $startTimeMillis;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o87(long j, long j2, d6a d6a) {
        super(0);
        this.$startTimeMillis = j;
        this.$endTimeMillis = j2;
        this.$clip = d6a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "startTimeMillis:" + this.$startTimeMillis + ",endTimeMillis:" + this.$endTimeMillis + ",inPoint:" + this.$clip.getInPoint() + ",duration:" + this.$clip.getDuration() + ' ';
    }
}
