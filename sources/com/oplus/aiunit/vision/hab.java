package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: IpuFaceDetectTask.kt */
/* loaded from: classes10.dex */
public final class hab extends Lambda implements Function0<String> {
    final /* synthetic */ long $time;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hab(long j) {
        super(0);
        this.$time = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("onRun, time: ");
        long j = this.$time;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
