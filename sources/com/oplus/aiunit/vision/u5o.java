package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: WorkerSession.kt */
/* loaded from: classes10.dex */
public final class u5o extends Lambda implements Function0<String> {
    final /* synthetic */ Ref.IntRef $size;
    final /* synthetic */ t5o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u5o(t5o t5o, Ref.IntRef intRef) {
        super(0);
        this.this$0 = t5o;
        this.$size = intRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "removeTasks: name=" + this.this$0.f7848a + " remove job,size=" + this.$size.element;
    }
}
