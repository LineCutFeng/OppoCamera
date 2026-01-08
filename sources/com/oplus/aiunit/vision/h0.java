package com.oplus.aiunit.vision;

import com.oplus.support.dmp.aiask.AIAskContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIAskContainer.kt */
/* loaded from: classes8.dex */
public final class h0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $follow;
    final /* synthetic */ String $query;
    final /* synthetic */ long $timestamp;
    final /* synthetic */ AIAskContainer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0(AIAskContainer aIAskContainer, String str, long j, boolean z) {
        super(0);
        this.this$0 = aIAskContainer;
        this.$query = str;
        this.$timestamp = j;
        this.$follow = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        AIAskContainer.i(this.this$0, this.$query, this.$timestamp, this.$follow);
    }
}
