package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Work.kt */
/* loaded from: classes8.dex */
public final class p5o extends Lambda implements Function0<String> {
    final /* synthetic */ s5o<Object> this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p5o(s5o<Object> s5o) {
        super(0);
        this.this$0 = s5o;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        s5o<Object> s5o = this.this$0;
        String str = s5o.f9770a;
        dcb<Object> dcb = s5o.b;
        return "dead work:" + str + ", " + dcb;
    }
}
