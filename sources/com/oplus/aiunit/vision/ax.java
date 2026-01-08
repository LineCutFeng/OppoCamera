package com.oplus.aiunit.vision;

import java.util.Arrays;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionDataConvertUtil.kt */
/* loaded from: classes10.dex */
public final class ax extends Lambda implements Function0<String> {
    final /* synthetic */ Set<Integer> $invalidRuleValues;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ax(Set<Integer> set) {
        super(0);
        this.$invalidRuleValues = set;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("getRecommendRule. invalid rules=");
        String arrays = Arrays.toString(CollectionsKt.toIntArray(this.$invalidRuleValues));
        Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
        sb.append(arrays);
        return sb.toString();
    }
}
