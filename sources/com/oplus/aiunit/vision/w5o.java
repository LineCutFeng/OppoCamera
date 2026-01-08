package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WorkerSession.kt */
/* loaded from: classes10.dex */
public final class w5o extends Lambda implements Function0<String> {
    final /* synthetic */ o5o<Object> $this_apply;
    final /* synthetic */ t5o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w5o(t5o t5o, o5o<Object> o5o) {
        super(0);
        this.this$0 = t5o;
        this.$this_apply = o5o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "submit: name=" + this.this$0.f7848a + ",hash=" + this.$this_apply.hashCode() + ",before queue=" + this.this$0.j.size();
    }
}
