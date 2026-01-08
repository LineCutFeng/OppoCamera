package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SeniorSelectScanner.kt */
/* loaded from: classes9.dex */
public final class xxj extends Lambda implements Function0<String> {
    final /* synthetic */ List<cq1> $notScannedInfoList;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xxj(List<? extends cq1> list) {
        super(0);
        this.$notScannedInfoList = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$notScannedInfoList, new StringBuilder("scanVideo. start. notScannedSize="));
    }
}
