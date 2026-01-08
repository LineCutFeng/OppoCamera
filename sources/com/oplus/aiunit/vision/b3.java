package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class b3 extends Lambda implements Function0<String> {
    final /* synthetic */ long $it;
    final /* synthetic */ qlc $mediaItem;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b3(long j, qlc qlc) {
        super(0);
        this.$it = j;
        this.$mediaItem = qlc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[BestTakeTimeCosting] getFaceInfoList, queryFaceInfoList cost time:" + this.$it + " mediaId:" + this.$mediaItem.F();
    }
}
