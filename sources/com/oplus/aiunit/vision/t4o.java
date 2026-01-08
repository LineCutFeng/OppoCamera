package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.r4o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final class t4o extends Lambda implements Function1<q4o, Boolean> {
    final /* synthetic */ r4o.e $exceptState;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t4o(r4o.e eVar) {
        super(1);
        this.$exceptState = eVar;
    }

    public final Boolean invoke(q4o q4o) {
        boolean z;
        Intrinsics.checkNotNullParameter(q4o, "it");
        if (q4o.e.compareTo(q4o.f) > 0) {
            if (q4o.e.compareTo(this.$exceptState.f9279a) <= 0) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
