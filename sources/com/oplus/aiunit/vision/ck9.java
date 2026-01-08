package com.oplus.aiunit.vision;

import android.view.SurfaceView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxSurfaceCtrlFboRenderer.kt */
/* loaded from: classes8.dex */
public final class ck9 extends Lambda implements Function0<String> {
    final /* synthetic */ SurfaceView $attachingTarget;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ck9(SurfaceView surfaceView) {
        super(0);
        this.$attachingTarget = surfaceView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        SurfaceView surfaceView = this.$attachingTarget;
        return "[doAttachTarget] attachingTarget=" + surfaceView;
    }
}
