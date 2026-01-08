package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriver.kt */
/* loaded from: classes9.dex */
public final class a98 extends Lambda implements Function0<String> {
    final /* synthetic */ d $gpuFrame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a98(d dVar) {
        super(0);
        this.$gpuFrame = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[putGpuFrameTemporaryCache] outGpuFrameCache.put textureId=" + this.$gpuFrame.b;
    }
}
