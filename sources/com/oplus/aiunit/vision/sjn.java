package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTransformChannel.kt */
/* loaded from: classes6.dex */
public final class sjn extends Lambda implements Function0<Unit> {
    final /* synthetic */ z9a $exportVideoEngine;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sjn(z9a z9a) {
        super(0);
        this.$exportVideoEngine = z9a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$exportVideoEngine.reset();
    }
}
