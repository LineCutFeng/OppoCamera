package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.Matrix;
import androidx.graphics.opengl.QuadTextureRenderer;
import com.oplus.aiunit.vision.jg2;
import com.oplus.aiunit.vision.teb;
import com.oplus.tbluniformeditor.common.opengl2.GlUtil;
import com.oplus.tbluniformeditor.common.opengl2.canvas.GlCanvas;
import java.nio.FloatBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WarpRender.kt */
/* loaded from: classes12.dex */
public final class xnn extends hsi {
    public static final Lazy<q69> q = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<q69> r = LazyKt.lazy(a.INSTANCE);
    public final bb1 e;
    public final bb1 f;
    public final d5n g;
    public final d5n h;
    public final d5n i;
    public final y4n j;
    public FloatBuffer k;
    public final s4k[] l;
    public final float[] m;
    public final float[] n;
    public final float[] o;
    public final Lazy p = LazyKt.lazy(c.INSTANCE);

    /* compiled from: WarpRender.kt */
    /* loaded from: classes12.dex */
    public static final class a extends Lambda implements Function0<q69> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final q69 invoke() {
            q69 q69 = new q69();
            p4k p4k = p4k.d;
            q69.e(p4k.m);
            q69.e(p4k.n);
            q69.e(p4k.l);
            q69.d(p4k.Q);
            q69.c(p4k.R);
            return q69;
        }
    }

    /* compiled from: WarpRender.kt */
    /* loaded from: classes12.dex */
    public static final class b extends Lambda implements Function0<q69> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final q69 invoke() {
            q69 q69 = new q69();
            p4k p4k = p4k.d;
            q69.e(p4k.f);
            q69.e(p4k.g);
            q69.e(p4k.h);
            q69.e(p4k.i);
            q69.e(p4k.j);
            q69.e(p4k.k);
            q69.c(p4k.O);
            q69.c(p4k.P);
            return q69;
        }
    }

    /* compiled from: WarpRender.kt */
    /* loaded from: classes12.dex */
    public static final class c extends Lambda implements Function0<b6i> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final b6i invoke() {
            Lazy<q69> lazy = xnn.q;
            return new b6i(xnn.q.getValue(), xnn.r.getValue());
        }
    }

    public xnn() {
        super("WarpRender");
        bb1 bb1 = new bb1(QuadTextureRenderer.aPosition, 2);
        this.e = bb1;
        bb1 bb12 = new bb1(QuadTextureRenderer.aTexCoord, 2);
        this.f = bb12;
        d5n d5n = new d5n("uViewM");
        this.g = d5n;
        d5n d5n2 = new d5n("uModelM");
        this.h = d5n2;
        d5n d5n3 = new d5n("uProjectionM");
        this.i = d5n3;
        y4n y4n = new y4n("uTex");
        this.j = y4n;
        this.l = new s4k[]{bb1, bb12, d5n, d5n2, d5n3, y4n};
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.m = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.n = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.o = fArr3;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final s4k[] d() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final b6i e() {
        return (b6i) this.p.getValue();
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final p69 f(b6i b6i) {
        p69 f = super.f(b6i);
        Intrinsics.checkNotNull(f);
        return f;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final void j(fri fri, p69 p69) {
        int i;
        Intrinsics.checkNotNullParameter(fri, "renderArgs");
        Intrinsics.checkNotNull(p69);
        GLES20.glUseProgram(p69.b);
        GlUtil.a();
        teb.m mVar = teb.d;
        joa joa = (joa) fri.d(teb.m.b());
        if (joa != null) {
            hri.a(joa, fri);
            joa.b(true);
            joa joa2 = (joa) fri.d(teb.m.a());
            if (joa2 != null) {
                hri.a(joa2, fri);
                joa2.b(true);
                FloatBuffer floatBuffer = this.k;
                if (floatBuffer == null) {
                    floatBuffer = vxb.l((float[]) fri.i(teb.h.getValue()));
                }
                this.k = floatBuffer;
                jg2.a aVar = jg2.e;
                Intrinsics.checkNotNull(floatBuffer);
                jg2 a2 = jg2.c.a(floatBuffer);
                a2.a();
                a2.e();
                this.e.b(4, 0);
                this.f.b(4, 2);
                a2.d();
                int width = joa.getWidth();
                int height = joa.getHeight();
                float[] fArr = this.m;
                Matrix.setIdentityM(fArr, 0);
                d5n.b(this.g, fArr);
                float[] fArr2 = this.n;
                Matrix.setIdentityM(fArr2, 0);
                float width2 = (float) joa.getWidth();
                float height2 = (float) joa.getHeight();
                float f = (float) width;
                float f2 = (float) height;
                float min = Math.min(f / width2, f2 / height2);
                float f3 = width2 * min;
                float f4 = height2 * min;
                float f5 = (float) 2;
                float f6 = (f - f3) / f5;
                float f7 = (f2 - f4) / f5;
                RectF rectF = new RectF(f6, f7, f3 + f6, f4 + f7);
                Matrix.translateM(fArr2, 0, rectF.left, rectF.top, 0.0f);
                Matrix.scaleM(fArr2, 0, rectF.width(), rectF.height(), 1.0f);
                d5n.b(this.h, fArr2);
                float[] fArr3 = this.o;
                Matrix.setIdentityM(fArr3, 0);
                Matrix.orthoM(this.o, 0, 0.0f, f, f2, 0.0f, -1.0f, 1.0f);
                d5n.b(this.i, fArr3);
                joa.c();
                GLES20.glUniform1i(this.j.f9759a, 0);
                GlUtil.a();
                GLES30.glBindVertexArray(a2.b);
                GlUtil.a();
                Integer num = (Integer) fri.d(teb.m.getValue());
                if (num != null) {
                    i = num.intValue();
                } else {
                    i = 0;
                }
                es7 es7 = new es7(i, width, height, 4, 8);
                GlCanvas.a aVar2 = GlCanvas.f16204a;
                GlCanvas a3 = GlCanvas.b.a(es7);
                Intrinsics.checkNotNull(a3, "null cannot be cast to non-null type com.oplus.tbluniformeditor.common.opengl2.canvas.ArrayFboGlCanvas");
                ((i61) a3).d(joa2);
                GlUtil.a();
                GLES30.glBindVertexArray(0);
                GlUtil.a();
                GLES20.glUseProgram(0);
                GlUtil.a();
                fri.j(teb.m.b(), joa2);
            }
        }
    }
}
