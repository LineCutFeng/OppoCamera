package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PipelineAbilityAccessor.kt */
/* loaded from: classes9.dex */
public final class vah extends Lambda implements Function0<String> {
    final /* synthetic */ sah this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vah(sah sah) {
        super(0);
        this.this$0 = sah;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        StringBuilder sb = new StringBuilder("[detectAccessorResourcesRecycled], UnRecycled GpuFrames: ");
        sah sah = this.this$0;
        sb.append(sah.e.get(sah.c));
        return sb.toString();
    }
}
