package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: TimeNodeFragment.kt */
/* loaded from: classes8.dex */
public final class jam extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $count;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jam(Ref.IntRef intRef) {
        super(0);
        this.$count = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[needBackPressed] count: " + this.$count.element;
    }
}
