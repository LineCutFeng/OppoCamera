package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ReleaseCShotHelper.kt */
/* loaded from: classes8.dex */
public final class nh7 extends Lambda implements Function0<String> {
    final /* synthetic */ long $startCurrentTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nh7(long j) {
        super(0);
        this.$startCurrentTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<copySelectFiles> current file cost time=");
        long j = this.$startCurrentTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
