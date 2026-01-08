package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WorkSession.kt */
/* loaded from: classes8.dex */
public final class l5o extends Lambda implements Function0<String> {
    final /* synthetic */ s5o<?> $this_apply;
    final /* synthetic */ k5o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l5o(k5o k5o, s5o<?> s5o) {
        super(0);
        this.this$0 = k5o;
        this.$this_apply = s5o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        int size = this.this$0.f.size();
        k5o k5o = this.this$0;
        AtomicInteger atomicInteger = k5o.g;
        s5o<?> s5o = this.$this_apply;
        return "poll:remaining size=" + size + ",runningSize=" + atomicInteger + ",limitSize=" + k5o.b + ", pollWork=" + s5o;
    }
}
