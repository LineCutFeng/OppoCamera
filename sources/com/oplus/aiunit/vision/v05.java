package com.oplus.aiunit.vision;

import android.opengl.GLES20;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.SLRectF;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.HashMap;

/* compiled from: CustomEffectRenderer.java */
/* loaded from: classes11.dex */
public final class v05 extends np1 {
    public final float[] m;
    public final float[] n;
    public final FloatBuffer o;
    public final FloatBuffer p;
    public String q;
    public String r;
    public String s;
    public SLRectF w;
    public HashMap<String, Float> x;
    public int t = 0;
    public int u = 0;
    public int v = -1;
    public boolean y = false;
    public boolean z = false;

    public v05() {
        float[] fArr = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.m = fArr;
        float[] fArr2 = {-1.0f, 1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f};
        this.n = fArr2;
        this.o = s58.A(fArr);
        this.p = s58.A(fArr2);
        if (this.r == null) {
            this.r = gq1.y(zt4.f13129a, "shaders/vs/cutRawFx.glsl");
        }
        if (this.q == null) {
            this.q = gq1.y(zt4.f13129a, "shaders/fs/fCutRawFx.glsl");
        }
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void b() {
        super.b();
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void c() {
        float[] fArr = this.n;
        fArr[0] = -1.0f;
        fArr[1] = 1.0f;
        fArr[2] = 1.0f;
        fArr[3] = 1.0f;
        fArr[4] = -1.0f;
        fArr[5] = -1.0f;
        fArr[6] = 1.0f;
        fArr[7] = -1.0f;
        float[] fArr2 = this.m;
        fArr2[0] = 0.0f;
        fArr2[1] = 1.0f;
        fArr2[2] = 1.0f;
        fArr2[3] = 1.0f;
        fArr2[4] = 0.0f;
        fArr2[5] = 0.0f;
        fArr2[6] = 1.0f;
        fArr2[7] = 0.0f;
        SLRectF sLRectF = this.w;
        if (sLRectF != null) {
            float f = sLRectF.mLeft;
            fArr[0] = f;
            float f2 = sLRectF.mTop;
            fArr[1] = f2;
            float f3 = sLRectF.mRight;
            fArr[2] = f3;
            fArr[3] = f2;
            fArr[4] = f;
            float f4 = sLRectF.mBottom;
            fArr[5] = f4;
            fArr[6] = f3;
            fArr[7] = f4;
            float f5 = (f + 1.0f) / 2.0f;
            fArr2[0] = f5;
            float f6 = (f2 + 1.0f) / 2.0f;
            fArr2[1] = f6;
            float f7 = (f3 + 1.0f) / 2.0f;
            fArr2[2] = f7;
            fArr2[3] = f6;
            fArr2[4] = f5;
            float f8 = (f4 + 1.0f) / 2.0f;
            fArr2[5] = f8;
            fArr2[6] = f7;
            fArr2[7] = f8;
            float abs = Math.abs(((f3 - f) * 1.0f) / 2.0f);
            float abs2 = Math.abs(((sLRectF.mTop - sLRectF.mBottom) * 1.0f) / 2.0f);
            if (this.y) {
                float max = 1.0f / Math.max(abs, abs2);
                abs *= max;
                abs2 *= max;
            }
            float f9 = -abs;
            fArr[0] = f9;
            fArr[1] = abs2;
            fArr[2] = abs;
            fArr[3] = abs2;
            fArr[4] = f9;
            float f10 = -abs2;
            fArr[5] = f10;
            fArr[6] = abs;
            fArr[7] = f10;
        }
        FloatBuffer floatBuffer = this.p;
        floatBuffer.clear();
        floatBuffer.put(fArr).position(0);
        this.b = floatBuffer;
        FloatBuffer floatBuffer2 = this.o;
        floatBuffer2.clear();
        floatBuffer2.put(fArr2).position(0);
        this.c = floatBuffer2;
        GLES20.glVertexAttribPointer(this.e, 2, 5126, false, 8, (Buffer) this.b);
        GLES20.glVertexAttribPointer(this.f, 2, 5126, false, 8, (Buffer) this.c);
    }

    @Override // com.oplus.aiunit.vision.np1
    public final void e() {
        float f;
        Float f2;
        kg8.n("CustomEffectRenderer", "createTextures mInputTextureId error0");
        HashMap<String, Float> hashMap = this.x;
        if (hashMap == null || (f2 = hashMap.get("Scale X")) == null) {
            f = 1.0f;
        } else {
            f = f2.floatValue();
        }
        GLES20.glUniform1f(this.t, f);
        GLES20.glUniform1i(this.u, this.z ? 1 : 0);
        if (this.k) {
            GLES20.glUniform1i(this.l, 1);
        } else {
            GLES20.glUniform1i(this.l, 0);
        }
    }

    public final void f() {
        if (this.v == 9) {
            if (this.s == null) {
                this.s = gq1.y(zt4.f13129a, "shaders/vs/cutScale.glsl");
            }
            this.r = this.s;
        }
        int c = gq1.c(this.r, this.q);
        this.f7691a = c;
        this.d = GLES20.glGetUniformLocation(c, "videoTexture");
        GLES20.glGetUniformLocation(this.f7691a, "inputTexture");
        this.t = GLES20.glGetUniformLocation(this.f7691a, "texureScale");
        this.u = GLES20.glGetUniformLocation(this.f7691a, "texureInverse");
        this.l = GLES20.glGetUniformLocation(this.f7691a, "isUpsideDownTexture");
        this.e = GLES20.glGetAttribLocation(this.f7691a, "posAttr");
        this.f = GLES20.glGetAttribLocation(this.f7691a, "texCoordAttr");
    }
}
