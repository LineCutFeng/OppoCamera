package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final class w4o extends Lambda implements Function1<r4o.e, Boolean> {
    final /* synthetic */ r4o.e $first;
    final /* synthetic */ r4o.e $last;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w4o(r4o.e eVar, r4o.e eVar2) {
        super(1);
        this.$first = eVar;
        this.$last = eVar2;
    }

    public final Boolean invoke(r4o.e eVar) {
        return Boolean.valueOf(!Intrinsics.areEqual(eVar, this.$first) && !Intrinsics.areEqual(eVar, this.$last));
    }
}
