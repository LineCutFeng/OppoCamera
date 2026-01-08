package com.oplus.aiunit.vision;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OneTouchShareViewModel.kt */
/* loaded from: classes10.dex */
public final class ece extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ jce this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ece(jce jce) {
        super(1);
        this.this$0 = jce;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<fue> set) {
        Intrinsics.checkNotNullParameter(set, "it");
        this.this$0.f5837a.g0(set);
    }
}
