package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollagePopoutViewModel.kt */
/* loaded from: classes8.dex */
public final class of4 extends Lambda implements Function0<String> {
    final /* synthetic */ int $layoutSlot;
    final /* synthetic */ vhh $popoutArtifact;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public of4(int i, vhh vhh) {
        super(0);
        this.$layoutSlot = i;
        this.$popoutArtifact = vhh;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePopoutState] cancel popout, layoutSlot = " + this.$layoutSlot + ", popoutArtifact = " + this.$popoutArtifact;
    }
}
