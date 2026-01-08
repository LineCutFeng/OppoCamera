package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FboStatusStore.kt */
/* loaded from: classes8.dex */
public final class hs7 extends zm {
    public hs7() {
        super("FboStatusStore", "gl.status.frameBuffer", 1);
    }

    @Override // com.oplus.aiunit.vision.zm
    public final void a(xj9 xj9, int[] iArr) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(iArr, "data");
        GLES20.glBindFramebuffer(36160, iArr[0]);
    }

    @Override // com.oplus.aiunit.vision.zm
    public final void b(xj9 xj9, int[] iArr) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(iArr, "data");
        GLES20.glGetIntegerv(36006, iArr, 0);
    }
}
