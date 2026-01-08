package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.scan.manager.CollectorScanType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GalleryScanProgressCollector.kt */
/* loaded from: classes9.dex */
public final class ns8 extends Lambda implements Function0<String> {
    final /* synthetic */ CollectorScanType $collectorScanType;
    final /* synthetic */ int $reason;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ns8(int i, CollectorScanType collectorScanType) {
        super(0);
        this.$reason = i;
        this.$collectorScanType = collectorScanType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "onInterruptScan, reason:" + this.$reason + ", collectorScanType:" + this.$collectorScanType;
    }
}
