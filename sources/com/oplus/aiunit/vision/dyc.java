package com.oplus.aiunit.vision;

import android.content.Context;
import android.opengl.GLES20;
import java.nio.Buffer;

/* compiled from: MergeFilter.java */
/* loaded from: classes11.dex */
public final class dyc extends np1 {
    public int[] m;
    public int n;
    public final Context o;

    public dyc(Context context) {
        this.o = context;
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void c() {
        GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 8, (Buffer) this.b);
        GLES20.glVertexAttribPointer(this.f, 2, 5126, false, 8, (Buffer) this.c);
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void e() {
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, this.m[0]);
        GLES20.glUniform1i(this.n, 1);
    }
}
