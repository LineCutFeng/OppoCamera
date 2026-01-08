package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FramePipelineDriverUtil.kt */
/* loaded from: classes9.dex */
public final class v98 extends Lambda implements Function0<String> {
    final /* synthetic */ d $transformationGpuFrame;
    final /* synthetic */ boolean $transformationSuccess;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v98(boolean z, d dVar) {
        super(0);
        this.$transformationSuccess = z;
        this.$transformationGpuFrame = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareFrame] performDownTransformation fail, transformationSuccess = " + this.$transformationSuccess + ", transformationGpuFrame = " + this.$transformationGpuFrame;
    }
}
