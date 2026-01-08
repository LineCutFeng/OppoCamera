package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class v3 extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;
    final /* synthetic */ qlc $item;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v3(long j, qlc qlc) {
        super(0);
        this.$it = j;
        this.$item = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[BestTakeTimeCosting] scanImage, scanImageFeatures cost time:" + this.$it + " mediaId:" + this.$item.F();
    }
}
