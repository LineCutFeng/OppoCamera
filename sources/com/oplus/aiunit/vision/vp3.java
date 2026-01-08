package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudPortraitGenerator.kt */
/* loaded from: classes10.dex */
public final class vp3 extends Lambda implements Function0<String> {
    final /* synthetic */ Map<String, String> $portraitMap;
    final /* synthetic */ long $requestPortraitCost;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vp3(Map<String, String> map, long j) {
        super(0);
        this.$portraitMap = map;
        this.$requestPortraitCost = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[requestCloud] requestPortrait success! serverVersion=" + this.$portraitMap.get("serverVersion") + ", requestPortraitCost=" + this.$requestPortraitCost;
    }
}
