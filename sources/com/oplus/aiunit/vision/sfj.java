package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScissorStatusStore.kt */
/* loaded from: classes8.dex */
public final class sfj extends zm {
    public sfj() {
        super("ViewportStatusStore", "gl.status.scissor", 5);
    }

    @Override // com.oplus.aiunit.vision.zm
    public final void a(xj9 xj9, int[] iArr) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(iArr, "data");
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        GLES20.glScissor(i, i2, i3, i4);
        if (i5 != 0) {
            GLES20.glEnable(3089);
        } else {
            GLES20.glDisable(3089);
        }
    }

    @Override // com.oplus.aiunit.vision.zm
    public final void b(xj9 xj9, int[] iArr) {
        Intrinsics.checkNotNullParameter(xj9, "gxRuntime");
        Intrinsics.checkNotNullParameter(iArr, "data");
        GLES20.glGetIntegerv(3088, iArr, 0);
        iArr[4] = GLES20.glIsEnabled(3089) ? 1 : 0;
    }
}
