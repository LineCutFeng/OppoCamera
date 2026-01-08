package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: AIBestTakeOptimizer.kt */
/* loaded from: classes10.dex */
public final class h2 extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.BooleanRef $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h2(Ref.BooleanRef booleanRef) {
        super(0);
        this.$result = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "findAndInsertJobQueue, offerInsertOptimizeQueue result: " + this.$result.element;
    }
}
