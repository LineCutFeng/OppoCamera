package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewportStatusStore.kt */
/* loaded from: classes8.dex */
public final class enn extends zm {
    public enn() {
        super("ViewportStatusStore", "gl.status.viewport", 4);
    }

    @Override // com.oplus.aiunit.vision.zm
    public final void a(xj9 xj9, int[] iArr) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(iArr, "data");
        GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
    }

    @Override // com.oplus.aiunit.vision.zm
    public final void b(xj9 xj9, int[] iArr) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(iArr, "data");
        GLES20.glGetIntegerv(2978, iArr, 0);
    }
}
