package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.olive.OLiveSlowMotionState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class k5e extends Lambda implements Function0<String> {
    final /* synthetic */ OLiveSlowMotionState $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k5e(OLiveSlowMotionState oLiveSlowMotionState) {
        super(0);
        this.$state = oLiveSlowMotionState;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyOliveSlowMotion], state = " + this.$state;
    }
}
