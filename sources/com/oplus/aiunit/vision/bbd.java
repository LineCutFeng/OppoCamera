package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.hardware.hdr.g;
import com.oplus.gallery.framework.abilities.hardware.localhdr.LocalHdrDecision;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: MultiBrightenAreaScheduler.kt */
/* loaded from: classes9.dex */
public final class bbd extends Lambda implements Function0<LocalHdrDecision> {
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bbd(g gVar) {
        super(0);
        this.this$0 = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final LocalHdrDecision invoke() {
        return new LocalHdrDecision(this.this$0.c);
    }
}
