package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveRenderer.kt */
/* loaded from: classes8.dex */
public final class vpd extends Lambda implements Function0<String> {
    final /* synthetic */ int $value;
    final /* synthetic */ OLiveRenderer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vpd(int i, OLiveRenderer oLiveRenderer) {
        super(0);
        this.$value = i;
        this.this$0 = oLiveRenderer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[bindRender] logIndex = " + this.$value + ", renderer = " + this.this$0.hashCode();
    }
}
