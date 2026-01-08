package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseLayouter.kt */
/* loaded from: classes8.dex */
public final class vq1 extends Lambda implements Function0<String> {
    final /* synthetic */ List<gam> $timeNodes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vq1(List<gam> list) {
        super(0);
        this.$timeNodes = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$timeNodes, new StringBuilder("setTimeNodes, size="));
    }
}
