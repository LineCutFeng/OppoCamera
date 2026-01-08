package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import androidx.graphics.opengl.QuadTextureRenderer;
import java.nio.Buffer;
import java.nio.FloatBuffer;

/* compiled from: IBasicToneRenderer.kt */
/* loaded from: classes.dex */
public abstract class in1 implements l4a {
    public static final float[] f = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final float[] g = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: a  reason: collision with root package name */
    public int f5558a = -1;
    public int b = -1;
    public int c = -1;
    public FloatBuffer d;
    public FloatBuffer e;

    public final void b() {
        int i = this.b;
        if (i != -1) {
            GLES20.glEnableVertexAttribArray(i);
            GLES20.glVertexAttribPointer(this.b, 2, 5126, false, 0, (Buffer) this.d);
        }
        int i2 = this.c;
        if (i2 != -1) {
            GLES20.glEnableVertexAttribArray(i2);
            GLES20.glVertexAttribPointer(this.c, 2, 5126, false, 0, (Buffer) this.e);
        }
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.b);
        GLES20.glDisableVertexAttribArray(this.c);
    }

    public abstract int c();

    public abstract void d();

    @Override // com.oplus.aiunit.vision.l4a
    public final void init() {
        this.d = jxc.g(f);
        this.e = jxc.g(g);
        int c = c();
        this.f5558a = c;
        if (c == -1) {
            cj0.f("BaseBasicToneRenderer", "init basicToneProgram is -1, cannot render.", null);
            return;
        }
        this.b = GLES20.glGetAttribLocation(c, QuadTextureRenderer.aPosition);
        this.c = GLES20.glGetAttribLocation(this.f5558a, "aTextureCoord");
        cj0.c("BaseBasicToneRenderer", "init program=" + this.f5558a + " aPositionHandle=" + this.b + " aTextureCoordHandle=" + this.c);
        d();
    }
}
