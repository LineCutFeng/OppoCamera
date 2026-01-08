package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class ve4 extends Lambda implements Function0<String> {
    final /* synthetic */ long $bannedTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ve4(long j) {
        super(0);
        this.$bannedTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[isFunctionBaned] bannedTime = " + this.$bannedTime + " , current time = " + System.currentTimeMillis();
    }
}
