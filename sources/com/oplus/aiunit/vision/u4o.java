package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final class u4o extends Lambda implements Function1<q4o, Boolean> {
    final /* synthetic */ r4o.e $exceptState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u4o(r4o.e eVar) {
        super(1);
        this.$exceptState = eVar;
    }

    public final Boolean invoke(q4o q4o) {
        Intrinsics.checkNotNullParameter(q4o, "it");
        sxk sxk = q4o.e;
        sxk sxk2 = q4o.f;
        return Boolean.valueOf(sxk.compareTo(sxk2) < 0 && sxk2.compareTo(this.$exceptState.f9279a) > 0);
    }
}
