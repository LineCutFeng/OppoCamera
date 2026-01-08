package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes9.dex */
public final class cb1 extends t4k {
    public final int b;
    public final v4k c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cb1(String str, int i) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.b = i;
        this.c = new v4k(0, str);
    }

    @Override // com.oplus.aiunit.vision.t4k
    public final v4k a() {
        return this.c;
    }

    public final void b(int i) {
        GLES20.glEnableVertexAttribArray(this.f10212a);
        GLES20.glVertexAttribPointer(this.f10212a, this.b, 5126, false, 20, i * 4);
        GlUtil.a();
    }
}
