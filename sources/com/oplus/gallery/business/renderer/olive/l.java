package com.oplus.gallery.business.renderer.olive;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class l extends Lambda implements Function0<String> {
    final /* synthetic */ OLiveStateRequest $request;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l(b bVar, OLiveStateRequest oLiveStateRequest) {
        super(0);
        this.this$0 = bVar;
        this.$request = oLiveStateRequest;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[requestChangeOLivStateWhenPlayerStateChangedIfNeed] shouldKeepCoverState = ");
        b bVar = this.this$0;
        Lazy<Long> lazy = b.k;
        sb.append(bVar.b().f13545a.o);
        sb.append(", request = ");
        sb.append(this.$request);
        sb.append(". return");
        return sb.toString();
    }
}
