package com.oplus.aiunit.vision;

import android.view.Surface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxImageWriterFboRenderer.kt */
/* loaded from: classes8.dex */
public final class cj9 extends Lambda implements Function0<String> {
    final /* synthetic */ Surface $detachingTarget;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cj9(Surface surface) {
        super(0);
        this.$detachingTarget = surface;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        Surface surface = this.$detachingTarget;
        return "[doDetachTarget] detachingTarget=" + surface;
    }
}
