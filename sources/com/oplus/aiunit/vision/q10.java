package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiFilterManager.kt */
/* loaded from: classes10.dex */
public final class q10 extends Lambda implements Function0<String> {
    final /* synthetic */ z1b $config;
    final /* synthetic */ Throwable $it;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q10(Throwable th, z1b z1b) {
        super(0);
        this.$it = th;
        this.$config = z1b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[copyInnerStyle],copy failed,err->" + this.$it.getMessage() + ", " + this.$config.a();
    }
}
