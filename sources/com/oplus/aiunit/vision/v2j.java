package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkMetadataRequest.kt */
/* loaded from: classes9.dex */
public final class v2j extends Lambda implements Function0<String> {
    final /* synthetic */ long $lastTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v2j(long j) {
        super(0);
        this.$lastTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[convert] parse time: ");
        long j = this.$lastTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
