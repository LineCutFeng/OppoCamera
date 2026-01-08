package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class h23 extends Lambda implements Function0<String> {
    final /* synthetic */ List<Long> $list;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h23(List<Long> list, long j) {
        super(0);
        this.$list = list;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("deleteCaptionScanData, size:");
        nd5.a(this.$list, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
