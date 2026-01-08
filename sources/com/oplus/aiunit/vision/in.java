package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AbsLabelParser.kt */
/* loaded from: classes8.dex */
public final class in extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $hitCount;
    final /* synthetic */ Ref.IntRef $skipCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public in(Ref.IntRef intRef, Ref.IntRef intRef2) {
        super(0);
        this.$hitCount = intRef;
        this.$skipCount = intRef2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "parseLabelWordIntoDictionaryAndGenericTrie end hitCount=" + this.$hitCount.element + " skipCount=" + this.$skipCount.element;
    }
}
