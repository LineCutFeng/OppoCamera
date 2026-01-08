package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.tbluniformeditor.common.opengl2.GlUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes12.dex */
public final class d5n extends f5n {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d5n(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    public static void b(d5n d5n, float[] fArr) {
        d5n.getClass();
        Intrinsics.checkNotNullParameter(fArr, "value");
        GLES20.glUniformMatrix4fv(d5n.f9759a, fArr.length / 16, false, fArr, 0);
        GlUtil.a();
    }
}
