package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WindowStateMachine.kt */
/* loaded from: classes10.dex */
public final class s4o extends Lambda implements Function0<String> {
    final /* synthetic */ q4o $event;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s4o(q4o q4o) {
        super(0);
        this.$event = q4o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cancelExpiredEvents] removing, " + this.$event.e + " -> " + this.$event.f;
    }
}
