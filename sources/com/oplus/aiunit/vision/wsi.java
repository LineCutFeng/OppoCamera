package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RenderingSystem.kt */
/* loaded from: classes8.dex */
public final class wsi extends Lambda implements Function0<String> {
    final /* synthetic */ long $timestampMs;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wsi(long j) {
        super(0);
        this.$timestampMs = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return lp6.a("[7][Rendering][onUpdateEntities] timestamp: ", this.$timestampMs, " ms, renderTarget not found, cleanup all rendering resources");
    }
}
