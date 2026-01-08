package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class g3 extends Lambda implements Function0<String> {
    final /* synthetic */ w15 $cvFaceInfo;
    final /* synthetic */ long $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g3(long j, w15 w15) {
        super(0);
        this.$it = j;
        this.$cvFaceInfo = w15;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[BestTakeTimeCosting] getRefFaceInfoList, queryFaceInfoListByGroupId cost time:" + this.$it + " groupId:" + this.$cvFaceInfo.d;
    }
}
