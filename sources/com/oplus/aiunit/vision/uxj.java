package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorSelectScanner.kt */
/* loaded from: classes9.dex */
public final class uxj extends Lambda implements Function0<String> {
    final /* synthetic */ List<cq1> $notScannedInfoList;
    final /* synthetic */ List<cq1> $scannedInfoList;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uxj(List<? extends cq1> list, List<? extends cq1> list2) {
        super(0);
        this.$notScannedInfoList = list;
        this.$scannedInfoList = list2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("scanImage. start. notScannedSize=");
        nd5.a(this.$notScannedInfoList, sb, ", scannedSize=");
        return dic.a(this.$scannedInfoList, sb);
    }
}
