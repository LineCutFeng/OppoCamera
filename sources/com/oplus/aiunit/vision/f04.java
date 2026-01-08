package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxExportWorker.kt */
/* loaded from: classes8.dex */
public final class f04 extends Lambda implements Function0<String> {
    final /* synthetic */ y64 $codecSpecification;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f04(y64 y64) {
        super(0);
        this.$codecSpecification = y64;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        y64 y64 = this.$codecSpecification;
        return "[createVideoEncoderInternal][exporting] try codecSpecification:" + y64 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
    }
}
