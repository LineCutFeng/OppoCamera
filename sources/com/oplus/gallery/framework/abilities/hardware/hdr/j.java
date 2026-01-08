package com.oplus.gallery.framework.abilities.hardware.hdr;

import com.oplus.gallery.framework.abilities.hardware.IScreen;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiBrightenAreaStateMachine.kt */
/* loaded from: classes9.dex */
public final class j extends Lambda implements Function0<String> {
    final /* synthetic */ IScreen.BrightenScene $scene;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(IScreen.BrightenScene brightenScene) {
        super(0);
        this.$scene = brightenScene;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[assignIndexForSessions] " + this.$scene + " finished.";
    }
}
