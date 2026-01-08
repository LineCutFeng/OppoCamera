package com.oplus.aiunit.vision;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MeicamVideoEditSpecEngine.kt */
/* loaded from: classes8.dex */
public final class erc extends Lambda implements Function0<String> {
    final /* synthetic */ int $gopSize;
    final /* synthetic */ long $timeStart;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public erc(int i, long j) {
        super(0);
        this.$gopSize = i;
        this.$timeStart = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getGopSize] get gopSize: ");
        sb.append(this.$gopSize);
        sb.append(", time used: ");
        return gg8.a(SystemClock.elapsedRealtime(), this.$timeStart, sb);
    }
}
