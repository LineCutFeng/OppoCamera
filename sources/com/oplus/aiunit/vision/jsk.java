package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SingleScheduler.kt */
/* loaded from: classes8.dex */
public final class jsk extends Lambda implements Function0<String> {
    final /* synthetic */ Object $key;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jsk(Object obj) {
        super(0);
        this.$key = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[execute] key is executed, cancelBlock key:" + this.$key;
    }
}
