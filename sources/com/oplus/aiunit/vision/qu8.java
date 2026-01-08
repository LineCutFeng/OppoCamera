package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.graphics.opengl.QuadTextureRenderer;
import com.oplus.aiunit.vision.ig2;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.foundation.opengl2.canvas.GlCanvas;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.FloatBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GamutRenderer.kt */
@SourceDebugExtension({"SMAP\nGamutRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GamutRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/GamutRenderer\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,386:1\n46#2,3:387\n46#2,3:390\n*S KotlinDebug\n*F\n+ 1 GamutRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/GamutRenderer\n*L\n185#1:387,3\n194#1:390,3\n*E\n"})
/* loaded from: classes9.dex */
public final class qu8 extends gsi {
    public static final Lazy<r69> x = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<r69> y = LazyKt.lazy(a.INSTANCE);
    public static final FloatBuffer z = t61.c(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f});
    public final cb1 h;
    public final cb1 i;
    public final e5n j;
    public final e5n k;
    public final e5n l;
    public final z4n m;
    public final c5n n;
    public final z4n o;
    public final z4n p;
    public final x4n q;
    public final x4n r;
    public final t4k[] s;
    public final float[] t;
    public final float[] u;
    public final float[] v;
    public final c6i w = new c6i(x.getValue(), y.getValue());

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<r69> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final r69 invoke() {
            r69 r69 = new r69();
            q4k q4k = q4k.d;
            r69.g(q4k.U);
            r69.g(q4k.V);
            r69.g(q4k.W);
            r69.a(q4k.Y);
            r69.a(q4k.Z);
            q4k q4k2 = q4k.b0;
            r69.a(q4k2);
            r69.a(q4k2);
            r69.a(q4k.c0);
            r69.a(q4k.d0);
            r69.a(q4k.a0);
            r69.e(q4k.r);
            r69.e(q4k.s);
            r69.e(q4k.p);
            r69.e(q4k.L);
            r69.e(q4k.M);
            r69.e(q4k.N);
            r69.e(q4k.O);
            r69.e(q4k.P);
            r69.f(q4k.l0);
            r69.f(q4k.m0);
            r69.f(q4k.t0);
            r69.f(q4k.u0);
            r69.f(q4k.v0);
            r69.f(q4k.w0);
            r69.f(q4k.n0);
            r69.f(q4k.o0);
            r69.f(q4k.p0);
            r69.f(q4k.q0);
            r69.f(q4k.r0);
            r69.f(q4k.s0);
            r69.f(q4k.x0);
            r69.f(q4k.y0);
            r69.d(q4k.M0);
            r69.b(q4k.Q0);
            r69.b(q4k.R0);
            r69.b(q4k.T0);
            r69.b(q4k.S0);
            r69.b(q4k.U0);
            r69.c(q4k.O0);
            return r69;
        }
    }

    /* compiled from: GamutRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<r69> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final r69 invoke() {
            r69 r69 = new r69();
            q4k q4k = q4k.d;
            r69.e(q4k.g);
            r69.e(q4k.h);
            r69.e(q4k.i);
            r69.e(q4k.j);
            r69.e(q4k.k);
            r69.e(q4k.l);
            r69.c(q4k.J0);
            r69.c(q4k.K0);
            return r69;
        }
    }

    public qu8() {
        super("GamutRenderer");
        cb1 cb1 = new cb1(QuadTextureRenderer.aPosition, 3);
        this.h = cb1;
        cb1 cb12 = new cb1(QuadTextureRenderer.aTexCoord, 2);
        this.i = cb12;
        e5n e5n = new e5n("uViewM");
        this.j = e5n;
        e5n e5n2 = new e5n("uModelM");
        this.k = e5n2;
        e5n e5n3 = new e5n("uProjectionM");
        this.l = e5n3;
        z4n z4n = new z4n("uTex");
        this.m = z4n;
        c5n c5n = new c5n("uGamutTransform");
        this.n = c5n;
        z4n z4n2 = new z4n("uSrcMode");
        this.o = z4n2;
        z4n z4n3 = new z4n("uDestMode");
        this.p = z4n3;
        x4n x4n = new x4n("uClamp");
        this.q = x4n;
        x4n x4n2 = new x4n("uDestClamp");
        this.r = x4n2;
        this.s = new t4k[]{cb1, cb12, e5n, e5n2, e5n3, z4n, c5n, z4n2, z4n3, x4n, x4n2};
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.t = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.u = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.v = fArr3;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return this.w;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        o69 e = super.e(c6i);
        Intrinsics.checkNotNull(e);
        if (c6i == null) {
            e.b();
            ig2.a aVar = ig2.e;
            ig2 b2 = ig2.c.b(z);
            b2.b();
            b2.f();
            this.h.b(0);
            this.i.b(3);
            b2.d();
            float[] fArr = this.t;
            Matrix.setIdentityM(fArr, 0);
            e5n.b(this.j, fArr);
            e.a();
        }
        return e;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        ioa ioa;
        String str;
        ioa ioa2;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNull(o69);
        seb.a aVar = seb.d;
        pkd pkd = pkd.f;
        ioa ioa3 = (ioa) eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
        Object obj = null;
        if (ioa3 != null) {
            iri.a(eri, ioa3);
        } else {
            ioa3 = null;
        }
        if (ioa3 == null) {
            kg8.K("GamutRenderer", "getOrLog: texture is null.", null);
            ioa3 = null;
        }
        if (ioa3 != null) {
            ioa3.load();
            o69.b();
            int width = ioa3.getWidth();
            int height = ioa3.getHeight();
            ColorSpace g = ioa3.g();
            Object b2 = eri.b(aVar.a(pkd, "colorspace"));
            if (b2 == null) {
                kg8.K("GamutRenderer", "getOrLog: destColorSpace is null.", null);
            } else {
                obj = b2;
            }
            ColorSpace colorSpace = (ColorSpace) obj;
            if (colorSpace == null) {
                colorSpace = yk4.j();
            }
            ColorSpace adapt = ColorSpace.adapt(g, ColorSpace.ILLUMINANT_D65);
            Intrinsics.checkNotNull(adapt, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            ColorSpace adapt2 = ColorSpace.adapt(colorSpace, ColorSpace.ILLUMINANT_D65);
            Intrinsics.checkNotNull(adapt2, "null cannot be cast to non-null type android.graphics.ColorSpace.Rgb");
            float[] inverseTransform = ((ColorSpace.Rgb) adapt2).getInverseTransform();
            Intrinsics.checkNotNullExpressionValue(inverseTransform, "getInverseTransform(...)");
            float[] transform = ((ColorSpace.Rgb) adapt).getTransform();
            Intrinsics.checkNotNullExpressionValue(transform, "getTransform(...)");
            c5n.b(this.n, t61.a(inverseTransform, transform));
            this.o.b(iri.b(g));
            this.p.b(iri.b(colorSpace));
            float[] fArr = this.t;
            Matrix.setIdentityM(fArr, 0);
            e5n.b(this.j, fArr);
            float[] fArr2 = this.u;
            Matrix.setIdentityM(fArr2, 0);
            float width2 = (float) ioa3.getWidth();
            float height2 = (float) ioa3.getHeight();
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
            e5n.b(this.k, fArr2);
            float[] fArr3 = this.v;
            Matrix.setIdentityM(fArr3, 0);
            Matrix.orthoM(this.v, 0, 0.0f, f, f2, 0.0f, -1.0f, 1.0f);
            e5n.b(this.l, fArr3);
            ioa3.V(0);
            this.m.b(0);
            this.q.b(ioa3.h());
            boolean areEqual = Intrinsics.areEqual(o69.f7902a, this.w);
            x4n x4n = this.r;
            if (areEqual) {
                ig2.a aVar2 = ig2.e;
                FloatBuffer floatBuffer = z;
                ig2.c.b(floatBuffer).a();
                ioa ioa4 = (ioa) eri.b(aVar.a(pkd, "outputTexture"));
                if (ioa4 == null) {
                    str = "outputTexture";
                    ioa2 = new ifi(width, height, colorSpace, ioa3.getTexConfig(), 0, 48);
                } else {
                    str = "outputTexture";
                    ioa2 = ioa4;
                }
                iri.a(eri, ioa2);
                GLES20.glActiveTexture(34015);
                ioa2.load();
                x4n.b(ioa2.h());
                fs7 fs7 = new fs7(floatBuffer.capacity() / 5, width, height);
                GlCanvas.a aVar3 = GlCanvas.f13983a;
                GlCanvas a2 = GlCanvas.b.a(fs7);
                Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.canvas.FboGlCanvas");
                cs7 cs7 = (cs7) a2;
                cs7.d(ioa2);
                cs7.a();
                ig2.e();
                ioa = ioa2;
            } else {
                str = "outputTexture";
                fad fad = new fad(width, height, colorSpace, ioa3.getTexConfig());
                x4n.b(fad.e);
                ioa = fad;
            }
            o69.a();
            iri.c(eri, ioa3);
            eri.n(aVar.a(pkd, str), ioa == 1 ? 1 : 0);
        }
    }
}
