package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.editingability.pipeline.frame.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GpuFrameManager.kt */
/* loaded from: classes9.dex */
public final class m89 extends Lambda implements Function1<d, Boolean> {
    final /* synthetic */ d $gpuFrame;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m89(d dVar) {
        super(1);
        this.$gpuFrame = dVar;
    }

    public final Boolean invoke(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        return Boolean.valueOf(this.$gpuFrame.b == dVar.b);
    }
}
