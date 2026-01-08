package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GpuFrameManager.kt */
/* loaded from: classes9.dex */
public final class l89 extends Lambda implements Function0<String> {
    final /* synthetic */ d $gpuFrame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l89(d dVar) {
        super(0);
        this.$gpuFrame = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[releaseGpuFrame] " + this.$gpuFrame;
    }
}
