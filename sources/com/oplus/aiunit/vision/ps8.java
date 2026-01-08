package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.scan.manager.CollectorScanType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanProgressCollector.kt */
/* loaded from: classes9.dex */
public final class ps8 extends Lambda implements Function0<String> {
    final /* synthetic */ CollectorScanType $collectorScanType;
    final /* synthetic */ int $completed;
    final /* synthetic */ int $total;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ps8(int i, int i2, CollectorScanType collectorScanType) {
        super(0);
        this.$total = i;
        this.$completed = i2;
        this.$collectorScanType = collectorScanType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "updateProgress, totalTasks:" + this.$total + ", completedTasks:" + this.$completed + ", collectorScanType:" + this.$collectorScanType;
    }
}
