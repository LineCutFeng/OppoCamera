package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CaptionScanner.kt */
/* loaded from: classes9.dex */
public final class f43 extends Lambda implements Function0<String> {
    final /* synthetic */ long $totalScanCostTime;
    final /* synthetic */ z33 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f43(long j, z33 z33) {
        super(0);
        this.$totalScanCostTime = j;
        this.this$0 = z33;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scanData, captionCaption cost time total: ");
        sb.append(this.$totalScanCostTime);
        sb.append("ms, scannedTotalCount:");
        sb.append(this.this$0.c);
        sb.append(", perItemScanTime:");
        sb.append(((float) this.$totalScanCostTime) / ((float) this.this$0.c));
        sb.append("ms, processCaptionsTotalTime:");
        sb.append(this.this$0.e);
        sb.append(", perItemProcessCaptionsTime:");
        z33 z33 = this.this$0;
        sb.append(((float) z33.e) / ((float) z33.c));
        sb.append("ms");
        return sb.toString();
    }
}
