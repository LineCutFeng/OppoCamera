package com.oplus.aiunit.vision;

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

/* compiled from: OverlayRenderer.kt */
@SourceDebugExtension({"SMAP\nOverlayRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverlayRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/OverlayRenderer\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,340:1\n46#2,3:341\n*S KotlinDebug\n*F\n+ 1 OverlayRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/OverlayRenderer\n*L\n161#1:341,3\n*E\n"})
/* loaded from: classes9.dex */
public final class goe extends gsi {
    public static final Lazy<r69> x = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<r69> y = LazyKt.lazy(a.INSTANCE);
    public static final FloatBuffer z = t61.c(new float[]{-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f});
    public final cb1 h;
    public final cb1 i;
    public final e5n j;
    public final e5n k;
    public final e5n l;
    public final e5n m;
    public final z4n n;
    public final z4n o;
    public final x4n p;
    public final z4n q;
    public final t4k[] r;
    public final float[] s;
    public final float[] t;
    public final float[] u;
    public final float[] v;
    public final Lazy w = LazyKt.lazy(c.INSTANCE);

    /* compiled from: OverlayRenderer.kt */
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
            r69.e(q4k.r);
            r69.e(q4k.H);
            r69.e(q4k.s);
            r69.e(q4k.p);
            r69.e(q4k.I);
            r69.e(q4k.J);
            r69.e(q4k.K);
            r69.f(q4k.D0);
            r69.d(q4k.M0);
            r69.b(q4k.W0);
            r69.c(q4k.O0);
            return r69;
        }
    }

    /* compiled from: OverlayRenderer.kt */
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
            r69.e(q4k.n);
            r69.e(q4k.o);
            r69.c(q4k.J0);
            r69.c(q4k.K0);
            r69.c(q4k.P0);
            return r69;
        }
    }

    /* compiled from: OverlayRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<c6i> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final c6i invoke() {
            Lazy<r69> lazy = goe.x;
            return new c6i(goe.x.getValue(), goe.y.getValue());
        }
    }

    public goe() {
        super("OverlayRenderer");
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
        e5n e5n4 = new e5n("uOverlayTexMat");
        this.m = e5n4;
        z4n z4n = new z4n("uTex");
        this.n = z4n;
        z4n z4n2 = new z4n("uOverlayTex");
        this.o = z4n2;
        x4n x4n = new x4n("uOverlayAlpha");
        this.p = x4n;
        z4n z4n3 = new z4n("uUseOverlay");
        this.q = z4n3;
        this.r = new t4k[]{cb1, cb12, e5n, e5n2, e5n3, z4n, z4n2, x4n, e5n4, z4n3};
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.s = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.t = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.u = fArr3;
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        this.v = fArr4;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return (c6i) this.w.getValue();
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
            float[] fArr = this.s;
            Matrix.setIdentityM(fArr, 0);
            e5n.b(this.j, fArr);
            e.a();
        }
        return e;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: com.oplus.aiunit.vision.ifi */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        fad fad;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNull(o69);
        o69.b();
        z4n z4n = this.q;
        z4n.b(0);
        o69.a();
        seb.a aVar = seb.d;
        pkd pkd = pkd.f;
        ioa ioa = (ioa) eri.b(aVar.a(pkd, "overlapTexture"));
        if (ioa != null) {
            iri.a(eri, ioa);
            ioa.load();
            ioa ioa2 = (ioa) eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
            ioa ioa3 = null;
            if (ioa2 != null) {
                iri.a(eri, ioa2);
            } else {
                ioa2 = null;
            }
            if (ioa2 == null) {
                kg8.K("OverlayRenderer", "getOrLog: [render] texture is null.", null);
            } else {
                ioa3 = ioa2;
            }
            if (ioa3 != null) {
                ioa3.load();
                o69.b();
                z4n.b(1);
                int width = ioa3.getWidth();
                int height = ioa3.getHeight();
                float[] fArr = this.s;
                Matrix.setIdentityM(fArr, 0);
                e5n.b(this.j, fArr);
                float[] fArr2 = this.t;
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
                float f8 = 1.0f;
                Matrix.scaleM(fArr2, 0, rectF.width(), rectF.height(), 1.0f);
                e5n.b(this.k, fArr2);
                float[] fArr3 = this.u;
                Matrix.setIdentityM(fArr3, 0);
                Matrix.orthoM(this.u, 0, 0.0f, f, f2, 0.0f, -1.0f, 1.0f);
                e5n.b(this.l, fArr3);
                ioa3.V(0);
                this.n.b(0);
                ioa.V(1);
                this.o.b(1);
                RectF rectF2 = (RectF) eri.b(aVar.a(pkd, "overlapPosition"));
                if (rectF2 == null) {
                    rectF2 = new RectF(0.0f, 0.0f, (float) ioa.getWidth(), (float) ioa.getHeight());
                }
                float width3 = rectF2.width() / ((float) ioa3.getWidth());
                float height3 = rectF2.height() / ((float) ioa3.getHeight());
                float width4 = rectF2.left / ((float) ioa3.getWidth());
                float height4 = rectF2.top / ((float) ioa3.getHeight());
                float[] fArr4 = this.v;
                Matrix.setIdentityM(fArr4, 0);
                Matrix.translateM(fArr4, 0, width4, height4, 0.0f);
                Matrix.scaleM(fArr4, 0, width3, height3, 1.0f);
                Matrix.invertM(fArr4, 0, fArr4, 0);
                e5n.b(this.m, fArr4);
                Float f9 = (Float) eri.b(aVar.a(pkd, "overlapTextureAlpha"));
                if (f9 != null) {
                    f8 = f9.floatValue();
                }
                this.p.b(f8);
                if (Intrinsics.areEqual(o69.f7902a, d())) {
                    ig2.a aVar2 = ig2.e;
                    FloatBuffer floatBuffer = z;
                    ig2.c.b(floatBuffer).a();
                    ifi ifi = new ifi(width, height, ioa3.g(), ioa3.getTexConfig(), 0, 48);
                    iri.a(eri, ifi);
                    GLES20.glActiveTexture(34015);
                    ifi.load();
                    fs7 fs7 = new fs7(floatBuffer.capacity() / 5, width, height);
                    GlCanvas.a aVar3 = GlCanvas.f13983a;
                    GlCanvas a2 = GlCanvas.b.a(fs7);
                    Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.canvas.FboGlCanvas");
                    cs7 cs7 = (cs7) a2;
                    cs7.d(ifi);
                    cs7.a();
                    ig2.e();
                    fad = ifi;
                } else {
                    fad fad2 = new fad(width, height, ioa3.g(), ioa3.getTexConfig());
                    iri.a(eri, fad2);
                    fad = fad2;
                }
                o69.a();
                iri.c(eri, ioa3);
                eri.n(aVar.a(pkd, "outputTexture"), fad == 1 ? 1 : 0);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final String toString() {
        return this.f4728a;
    }
}
