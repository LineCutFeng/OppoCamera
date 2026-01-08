package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionProxy.kt */
/* loaded from: classes10.dex */
public final class p0k extends Lambda implements Function0<String> {
    final /* synthetic */ yde $record;
    final /* synthetic */ d4a $usage;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p0k(yde yde, d4a d4a) {
        super(0);
        this.$record = yde;
        this.$usage = d4a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "removeEffectDirectly: record = " + this.$record + ", usage = " + this.$usage;
    }
}
