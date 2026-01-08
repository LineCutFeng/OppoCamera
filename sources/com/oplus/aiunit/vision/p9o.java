package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: YuvBitmapRequester.kt */
/* loaded from: classes9.dex */
public final class p9o extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;
    final /* synthetic */ o9o this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p9o(o9o o9o, long j) {
        super(0);
        this.this$0 = o9o;
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("request. mediaId=$");
        sb.append(this.this$0.b.d());
        sb.append(" consume=");
        return gg8.a(System.currentTimeMillis(), this.$start, sb);
    }
}
