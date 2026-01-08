package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkImagePack.kt */
/* loaded from: classes10.dex */
public final class hsn extends Lambda implements Function0<String> {
    final /* synthetic */ nwn $newParams;
    final /* synthetic */ long $startTime;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hsn(long j, nwn nwn) {
        super(0);
        this.$startTime = j;
        this.$newParams = nwn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[createByUri] read watermark cost time = ");
        mu7.b(System.currentTimeMillis(), this.$startTime, sb, "ms, isParamsNull=");
        sb.append(this.$newParams == null);
        return sb.toString();
    }
}
