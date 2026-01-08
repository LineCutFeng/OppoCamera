package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public final class hh5 extends Lambda implements Function0<String> {
    final /* synthetic */ ng5 $detectingResult;
    final /* synthetic */ d4a $effectUsage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hh5(d4a d4a, ng5 ng5) {
        super(0);
        this.$effectUsage = d4a;
        this.$detectingResult = ng5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[resetDetectByScanningResultIfNeed] effectUsage：");
        d4a d4a = this.$effectUsage;
        sb.append(d4a != null ? d4a.c() : null);
        sb.append(", detectingResult:");
        sb.append(this.$detectingResult);
        return sb.toString();
    }
}
