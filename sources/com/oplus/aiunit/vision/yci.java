package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: QuickImageMapManager.kt */
/* loaded from: classes8.dex */
public final class yci extends Lambda implements Function0<String> {
    final /* synthetic */ Map<Long, yp7> $imagePathMap;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yci(Map<Long, yp7> map, long j) {
        super(0);
        this.$imagePathMap = map;
        this.$startTime = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("<loadImageInfoMapFromMediaIdList> result map size=");
        q62.b(this.$imagePathMap, sb, ", cost time=");
        long j = this.$startTime;
        kg8 kg8 = kg8.f6299a;
        return wr3.a(j, sb);
    }
}
