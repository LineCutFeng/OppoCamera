package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.hdr.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiBrightenAreaScheduler.kt */
/* loaded from: classes9.dex */
public final class abd extends Lambda implements Function0<String> {
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public abd(g gVar) {
        super(0);
        this.this$0 = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "stateMachineMap size: " + this.this$0.d.size();
    }
}
