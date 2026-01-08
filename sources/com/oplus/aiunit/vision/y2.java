package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeProcessor.kt */
/* loaded from: classes10.dex */
public final class y2 extends Lambda implements Function0<String> {
    final /* synthetic */ List<w15> $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y2(List<w15> list) {
        super(0);
        this.$result = list;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return dic.a(this.$result, new StringBuilder("filterClustersByGroupId: result = "));
    }
}
