package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public final class zee extends Lambda implements Function0<String> {
    final /* synthetic */ yh7 $parametricData;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zee(yh7 yh7) {
        super(0);
        this.$parametricData = yh7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getExportData] exportData=" + this.$parametricData;
    }
}
