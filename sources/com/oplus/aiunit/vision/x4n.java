package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes9.dex */
public final class x4n extends g5n {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x4n(String str) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
    }

    public final void b(float f) {
        GLES20.glUniform1f(this.f10212a, f);
        GlUtil.a();
    }
}
