package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TravelCoverBlurredHelper.kt */
/* loaded from: classes8.dex */
public final class mwm extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, String> $filePathMap;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mwm(Map<String, String> map, long j) {
        super(0);
        this.$filePathMap = map;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("doCoverBackgroundBlurred, file size:");
        q62.b(this.$filePathMap, sb, ", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
