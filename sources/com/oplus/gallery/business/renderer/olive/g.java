package com.oplus.gallery.business.renderer.olive;

import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class g extends Lambda implements Function0<String> {
    final /* synthetic */ OLiveState $state;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(OLiveState oLiveState, b bVar) {
        super(0);
        this.$state = oLiveState;
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[notifyWhenOLiveStateChanged] state = ");
        sb.append(this.$state);
        sb.append(", oliveInfo = ");
        b bVar = this.this$0;
        Lazy<Long> lazy = b.k;
        sb.append(bVar.b());
        return sb.toString();
    }
}
