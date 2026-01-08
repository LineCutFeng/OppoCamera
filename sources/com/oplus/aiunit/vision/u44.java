package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoEcs.kt */
/* loaded from: classes8.dex */
public final class u44 extends Lambda implements Function0<String> {
    final /* synthetic */ v44 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u44(v44 v44) {
        super(0);
        this.this$0 = v44;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return if3.a("[schedule] CoEcs 1.0.0, (", this.this$0.d.getName(), ") scheduler launched");
    }
}
