package com.oplus.aiunit.vision;

import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OLiveRenderer.kt */
/* loaded from: classes8.dex */
public final class wpd extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $hasFocused;
    final /* synthetic */ OLiveRenderer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wpd(OLiveRenderer oLiveRenderer, boolean z) {
        super(0);
        this.this$0 = oLiveRenderer;
        this.$hasFocused = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyFocusChanged] slot = " + this.this$0.l + ", newHasFocusState = " + this.$hasFocused;
    }
}
