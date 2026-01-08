package com.oplus.aiunit.vision;

import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanProviderHelper.kt */
/* loaded from: classes9.dex */
public final class e33 extends Lambda implements Function0<String> {
    final /* synthetic */ HashMap<Integer, String> $map;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e33(HashMap<Integer, String> hashMap, long j) {
        super(0);
        this.$map = hashMap;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getPoiNames, size:");
        sb.append(this.$map.size());
        sb.append(", cost time:");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
