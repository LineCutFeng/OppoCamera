package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RestrictWatermarkDBHelper.kt */
/* loaded from: classes9.dex */
public final class m1j extends Lambda implements Function0<String> {
    final /* synthetic */ l3j $it;
    final /* synthetic */ int $status;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m1j(l3j l3j, int i) {
        super(0);
        this.$it = l3j;
        this.$status = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateSeriesResDownloadStatus, seriesId:" + this.$it.f6604a + ", resAllDownload:" + this.$status;
    }
}
