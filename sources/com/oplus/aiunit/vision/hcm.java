package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineModule.kt */
/* loaded from: classes10.dex */
public final class hcm extends Lambda implements Function0<String> {
    final /* synthetic */ String $from;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hcm(String str) {
        super(0);
        this.$from = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[enqueueIncrementSync] from:" + this.$from;
    }
}
