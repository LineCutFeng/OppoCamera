package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OcrEmbeddingScanner.kt */
/* loaded from: classes9.dex */
public final class ztd extends Lambda implements Function0<String> {
    final /* synthetic */ int $batchTotalCount;
    final /* synthetic */ long $batchTotalTime;
    final /* synthetic */ eud this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ztd(long j, int i, eud eud) {
        super(0);
        this.$batchTotalTime = j;
        this.$batchTotalCount = i;
        this.this$0 = eud;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "doScan ocrEmbeddingScan costTime batchTotalTime:" + this.$batchTotalTime + ", batchTotalCount:" + this.$batchTotalCount + ", scannedTotalCount:" + this.this$0.c + ", perItemTime:" + (((float) this.$batchTotalTime) / ((float) this.$batchTotalCount)) + "ms,perItemGetThumbTime:" + (((float) this.this$0.g) / ((float) this.$batchTotalCount)) + "ms";
    }
}
