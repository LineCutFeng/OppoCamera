package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiBrightenAreaScheduler.kt */
/* loaded from: classes9.dex */
public final class wad extends Lambda implements Function0<String> {
    final /* synthetic */ xe2 $requestSession;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wad(xe2 xe2) {
        super(0);
        this.$requestSession = xe2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[canNotifyEdrParametersToSystem], return false for scene:" + this.$requestSession.f12072a + " not supported.";
    }
}
