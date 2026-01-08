package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxSurfaceCtrlFboRenderer.kt */
/* loaded from: classes8.dex */
public final class hk9 extends Lambda implements Function0<String> {
    public static final hk9 INSTANCE = new hk9();

    public hk9() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[render] no surfaceControl, is target SurfaceView not assign?";
    }
}
