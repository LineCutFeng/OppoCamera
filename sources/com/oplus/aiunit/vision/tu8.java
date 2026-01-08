package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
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

/* compiled from: GamutRenderer.kt */
/* loaded from: classes12.dex */
public final class tu8 extends hsi {
    public static final Lazy<q69> u = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<q69> v = LazyKt.lazy(a.INSTANCE);
    public static final FloatBuffer w = vxb.l(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f});
    public final bb1 e;
    public final bb1 f;
    public final d5n g;
    public final d5n h;
    public final d5n i;
    public final y4n j;
    public final b5n k;
    public final y4n l;
    public final y4n m;
    public final w4n n;
    public final w4n o;
    public final s4k[] p;
    public final float[] q;
    public final float[] r;
    public final float[] s;
    public final b6i t = new b6i(u.getValue(), v.getValue());

    /* compiled from: GamutRenderer.kt */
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
            q69.g(p4k.t);
            q69.g(p4k.u);
            q69.g(p4k.v);
            q69.a(p4k.w);
            q69.a(p4k.x);
            p4k p4k2 = p4k.y;
            q69.a(p4k2);
            q69.a(p4k2);
            q69.a(p4k.z);
            q69.a(p4k.A);
            q69.e(p4k.m);
            q69.e(p4k.n);
            q69.e(p4k.l);
            q69.e(p4k.o);
            q69.e(p4k.p);
            q69.e(p4k.q);
            q69.e(p4k.r);
            q69.e(p4k.s);
            q69.f(p4k.B);
            q69.f(p4k.C);
            q69.f(p4k.H);
            q69.f(p4k.I);
            q69.f(p4k.J);
            q69.f(p4k.K);
            q69.f(p4k.D);
            q69.f(p4k.E);
            q69.f(p4k.F);
            q69.f(p4k.G);
            q69.d(p4k.Q);
            q69.b(p4k.S);
            q69.b(p4k.T);
            q69.b(p4k.U);
            q69.b(p4k.V);
            q69.b(p4k.W);
            q69.b(p4k.X);
            q69.c(p4k.R);
            return q69;
        }
    }

    /* compiled from: GamutRenderer.kt */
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
            q69.e(p4k.e);
            q69.e(p4k.g);
            q69.e(p4k.h);
            q69.e(p4k.i);
            q69.e(p4k.j);
            q69.e(p4k.k);
            q69.c(p4k.N);
            q69.c(p4k.P);
            return q69;
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes12.dex */
    public static final class c {
        public static int a(ColorSpace colorSpace) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
            boolean z9 = true;
            if (Intrinsics.areEqual(colorSpace, zk4.b())) {
                z = true;
            } else {
                z = Intrinsics.areEqual(colorSpace, (ColorSpace) zk4.l.getValue());
            }
            if (z) {
                return 1;
            }
            if (Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) zk4.o.getValue())) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(colorSpace, (ColorSpace) zk4.n.getValue());
            }
            if (z2) {
                return 2;
            }
            if (Intrinsics.areEqual(colorSpace, zk4.c())) {
                z3 = true;
            } else {
                z3 = Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) zk4.c.getValue());
            }
            if (z3) {
                z4 = true;
            } else {
                z4 = Intrinsics.areEqual(colorSpace, zk4.a());
            }
            if (z4) {
                z5 = true;
            } else {
                z5 = Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) zk4.i.getValue());
            }
            if (z5) {
                return 3;
            }
            if (Intrinsics.areEqual(colorSpace, (ColorSpace) zk4.f.getValue())) {
                return 4;
            }
            if (Intrinsics.areEqual(colorSpace, (ColorSpace) zk4.f13031a.getValue())) {
                z6 = true;
            } else {
                z6 = Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) zk4.j.getValue());
            }
            if (z6) {
                z7 = true;
            } else {
                z7 = Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) zk4.d.getValue());
            }
            if (z7) {
                z8 = true;
            } else {
                z8 = Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) zk4.k.getValue());
            }
            if (!z8) {
                z9 = Intrinsics.areEqual(colorSpace, (ColorSpace.Rgb) zk4.e.getValue());
            }
            if (z9) {
                return 5;
            }
            return 0;
        }
    }

    public tu8() {
        super("GamutRenderer");
        bb1 bb1 = new bb1(QuadTextureRenderer.aPosition, 3);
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
        b5n b5n = new b5n();
        this.k = b5n;
        y4n y4n2 = new y4n("uSrcMode");
        this.l = y4n2;
        y4n y4n3 = new y4n("uDestMode");
        this.m = y4n3;
        w4n w4n = new w4n("uClamp");
        this.n = w4n;
        w4n w4n2 = new w4n("uDestClamp");
        this.o = w4n2;
        this.p = new s4k[]{bb1, bb12, d5n, d5n2, d5n3, y4n, b5n, y4n2, y4n3, w4n, w4n2};
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.q = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.r = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.s = fArr3;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final s4k[] d() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final b6i e() {
        return this.t;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final p69 f(b6i b6i) {
        p69 f = super.f(b6i);
        Intrinsics.checkNotNull(f);
        if (b6i == null) {
            GLES20.glUseProgram(f.b);
            GlUtil.a();
            jg2.a aVar = jg2.e;
            jg2 a2 = jg2.c.a(w);
            a2.a();
            a2.e();
            this.e.b(5, 0);
            this.f.b(5, 3);
            a2.d();
            float[] fArr = this.q;
            Matrix.setIdentityM(fArr, 0);
            d5n.b(this.g, fArr);
            GLES20.glUseProgram(0);
            GlUtil.a();
        }
        return f;
    }

    @Override // com.oplus.aiunit.vision.hsi
    public final void j(fri fri, p69 p69) {
        joa joa;
        Intrinsics.checkNotNullParameter(fri, "renderArgs");
        Intrinsics.checkNotNull(p69);
        teb.m mVar = teb.d;
        joa joa2 = (joa) fri.d(teb.m.b());
        if (joa2 != null) {
            hri.a(joa2, fri);
            joa2.b(true);
            GLES20.glUseProgram(p69.b);
            GlUtil.a();
            int width = joa2.getWidth();
            int height = joa2.getHeight();
            ColorSpace g = joa2.g();
            ColorSpace colorSpace = (ColorSpace) fri.d(teb.p.getValue());
            if (colorSpace == null) {
                colorSpace = zk4.c();
                Intrinsics.checkNotNullExpressionValue(colorSpace, "SRGB");
            }
            ColorSpace adapt = ColorSpace.adapt(g, ColorSpace.ILLUMINANT_D65);
            Intrinsics.checkNotNull(adapt, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace adapt2 = ColorSpace.adapt(colorSpace, ColorSpace.ILLUMINANT_D65);
            Intrinsics.checkNotNull(adapt2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            float[] inverseTransform = ((ColorSpace.Rgb) adapt2).getInverseTransform();
            Intrinsics.checkNotNullExpressionValue(inverseTransform, "destD65.inverseTransform");
            float[] transform = ((ColorSpace.Rgb) adapt).getTransform();
            Intrinsics.checkNotNullExpressionValue(transform, "srcD65.transform");
            Intrinsics.checkNotNullParameter(inverseTransform, "<this>");
            Intrinsics.checkNotNullParameter(transform, "rhs");
            float f = inverseTransform[3];
            float f2 = transform[1];
            float f3 = f * f2;
            float f4 = inverseTransform[6];
            float f5 = transform[2];
            float f6 = f4 * f5;
            float f7 = inverseTransform[1];
            float f8 = transform[0];
            float f9 = inverseTransform[4];
            float f10 = f2 * f9;
            float f11 = inverseTransform[7];
            float f12 = f11 * f5;
            float f13 = inverseTransform[5];
            float f14 = transform[1] * f13;
            float f15 = inverseTransform[8];
            float f16 = f5 * f15;
            float f17 = inverseTransform[0];
            float f18 = transform[4];
            float f19 = (f * f18) + (transform[3] * f17);
            float f20 = transform[5];
            float f21 = inverseTransform[1];
            float f22 = transform[3];
            float f23 = f9 * f18;
            float f24 = inverseTransform[2];
            float f25 = f13 * transform[4];
            float f26 = f17 * transform[6];
            float f27 = inverseTransform[3];
            float f28 = transform[7];
            float f29 = (f27 * f28) + f26;
            float f30 = transform[8];
            float f31 = transform[6];
            float[] fArr = {f6 + f3 + (inverseTransform[0] * transform[0]), f12 + f10 + (f7 * f8), f16 + f14 + (inverseTransform[2] * f8), (f4 * f20) + f19, (f11 * f20) + f23 + (f21 * f22), (f20 * f15) + f25 + (f22 * f24), (f4 * f30) + f29, (f11 * f30) + (inverseTransform[4] * f28) + (f21 * f31), (f15 * f30) + (inverseTransform[5] * transform[7]) + (f24 * f31)};
            b5n b5n = this.k;
            b5n.getClass();
            Intrinsics.checkNotNullParameter(fArr, "value");
            GLES20.glUniformMatrix3fv(b5n.f9759a, 1, false, fArr, 0);
            GlUtil.a();
            GLES20.glUniform1i(this.l.f9759a, c.a(g));
            GlUtil.a();
            GLES20.glUniform1i(this.m.f9759a, c.a(colorSpace));
            GlUtil.a();
            float[] fArr2 = this.q;
            Matrix.setIdentityM(fArr2, 0);
            d5n.b(this.g, fArr2);
            float[] fArr3 = this.r;
            Matrix.setIdentityM(fArr3, 0);
            float width2 = (float) joa2.getWidth();
            float height2 = (float) joa2.getHeight();
            float f32 = (float) width;
            float f33 = (float) height;
            float min = Math.min(f32 / width2, f33 / height2);
            float f34 = width2 * min;
            float f35 = height2 * min;
            float f36 = (float) 2;
            float f37 = (f32 - f34) / f36;
            float f38 = (f33 - f35) / f36;
            RectF rectF = new RectF(f37, f38, f34 + f37, f35 + f38);
            Matrix.translateM(fArr3, 0, rectF.left, rectF.top, 0.0f);
            Matrix.scaleM(fArr3, 0, rectF.width(), rectF.height(), 1.0f);
            d5n.b(this.h, fArr3);
            float[] fArr4 = this.s;
            Matrix.setIdentityM(fArr4, 0);
            Matrix.orthoM(this.s, 0, 0.0f, f32, f33, 0.0f, -1.0f, 1.0f);
            d5n.b(this.i, fArr4);
            joa2.c();
            GLES20.glUniform1i(this.j.f9759a, 0);
            GlUtil.a();
            GLES20.glUniform1f(this.n.f9759a, joa2.h());
            GlUtil.a();
            boolean areEqual = Intrinsics.areEqual(p69.f8355a, this.t);
            w4n w4n = this.o;
            if (areEqual) {
                jg2.a aVar = jg2.e;
                FloatBuffer floatBuffer = w;
                GLES30.glBindVertexArray(jg2.c.a(floatBuffer).b);
                GlUtil.a();
                joa joa3 = (joa) fri.d(teb.m.a());
                joa joa4 = joa3;
                if (joa3 == null) {
                    joa4 = new hfi(width, height, colorSpace, joa2.getTexConfig());
                }
                hri.a(joa4, fri);
                GLES20.glActiveTexture(34015);
                joa4.b(true);
                GLES20.glUniform1f(w4n.f9759a, joa4.h());
                GlUtil.a();
                es7 es7 = new es7(floatBuffer.capacity() / 5, width, height, 0, 24);
                GlCanvas.a aVar2 = GlCanvas.f16204a;
                GlCanvas a2 = GlCanvas.b.a(es7);
                Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type com.oplus.tbluniformeditor.common.opengl2.canvas.FboGlCanvas");
                ds7 ds7 = (ds7) a2;
                ds7.d(joa4);
                GlUtil.a();
                GLES30.glBindVertexArray(0);
                GlUtil.a();
                ds7.a();
                joa = joa4;
            } else {
                ead ead = new ead(width, height, colorSpace, joa2.getTexConfig());
                GLES20.glUniform1f(w4n.f9759a, ead.d);
                GlUtil.a();
                joa = ead;
            }
            GLES20.glUseProgram(0);
            GlUtil.a();
            fri.j(teb.m.b(), joa == 1 ? 1 : 0);
        }
    }
}
