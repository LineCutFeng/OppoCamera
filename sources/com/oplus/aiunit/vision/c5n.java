package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes9.dex */
public final class c5n extends g5n {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c5n(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    public static void b(c5n c5n, float[] fArr) {
        c5n.getClass();
        Intrinsics.checkNotNullParameter(fArr, "value");
        GLES20.glUniformMatrix3fv(c5n.f10212a, fArr.length / 9, false, fArr, 0);
        GlUtil.a();
    }
}
