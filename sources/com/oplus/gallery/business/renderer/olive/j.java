package com.oplus.gallery.business.renderer.olive;

import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveStateOperator.kt */
/* loaded from: classes8.dex */
public final class j extends Lambda implements Function0<String> {
    final /* synthetic */ OLiveRenderer.RendererState $rendererState;
    final /* synthetic */ b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(OLiveRenderer.RendererState rendererState, b bVar) {
        super(0);
        this.$rendererState = rendererState;
        this.this$0 = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[onOLiveRendererStateChanged] rendererState = ");
        sb.append(this.$rendererState);
        sb.append(", oliveInfo = ");
        b bVar = this.this$0;
        Lazy<Long> lazy = b.k;
        sb.append(bVar.b());
        return sb.toString();
    }
}
