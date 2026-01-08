package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vvg;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoSlotLoadingProxy.kt */
/* loaded from: classes9.dex */
public final class yvg extends Lambda implements Function0<String> {
    final /* synthetic */ int $focusSlot;
    final /* synthetic */ vvg.g $this_apply;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yvg(vvg.g gVar, int i) {
        super(0);
        this.$this_apply = gVar;
        this.$focusSlot = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[diffedFocusViewDataDistinctSlotId] pendingSlot=");
        sb.append(this.$this_apply.f11435a);
        sb.append(", focusSlot=");
        return cic.a(sb, this.$focusSlot, ", force exec now!");
    }
}
