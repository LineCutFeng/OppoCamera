package com.oplus.aiunit.vision;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OCloudSyncApi.kt */
/* loaded from: classes9.dex */
public final class und extends Lambda implements Function0<String> {
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public und(long j) {
        super(0);
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(SystemClock.elapsedRealtime(), this.$startTime, new StringBuilder("[initSwitchCompatUtil] init switch compat util cost:"));
    }
}
