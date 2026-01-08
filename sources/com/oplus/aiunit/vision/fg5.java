package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetectDownloadStateConfig.kt */
/* loaded from: classes9.dex */
public final class fg5 extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;
    final /* synthetic */ Integer $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fg5(Integer num, long j) {
        super(0);
        this.$state = num;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[getDownloadState] state:");
        sb.append(this.$state);
        sb.append(", cost time:");
        long j = this.$start;
        kg8 kg8 = kg8.f6299a;
        return i3c.a(j, sb, " ms");
    }
}
