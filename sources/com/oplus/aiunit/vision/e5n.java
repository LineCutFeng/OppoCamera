package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes9.dex */
public final class e5n extends g5n {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e5n(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    public static void b(e5n e5n, float[] fArr) {
        e5n.getClass();
        Intrinsics.checkNotNullParameter(fArr, "value");
        GLES20.glUniformMatrix4fv(e5n.f10212a, fArr.length / 16, false, fArr, 0);
        GlUtil.a();
    }
}
