package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeVM.kt */
/* loaded from: classes10.dex */
public final class h7 extends Lambda implements Function0<String> {
    final /* synthetic */ List<sb> $unoptimized;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h7(List<sb> list) {
        super(0);
        this.$unoptimized = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$unoptimized, new StringBuilder("executeOptimizing: before optimizing, unoptimized size = "));
    }
}
