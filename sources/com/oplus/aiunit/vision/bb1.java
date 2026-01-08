package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.tbluniformeditor.common.opengl2.GlUtil;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes12.dex */
public final class bb1 extends s4k {
    public final int b;
    public final u4k c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bb1(String str, int i) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "name");
        this.b = i;
        this.c = new u4k(0, str);
    }

    @Override // com.oplus.aiunit.vision.s4k
    public final u4k a() {
        return this.c;
    }

    public final void b(int i, int i2) {
        GLES20.glEnableVertexAttribArray(this.f9759a);
        GLES20.glVertexAttribPointer(this.f9759a, this.b, 5126, false, i * 4, i2 * 4);
        GlUtil.a();
    }
}
