package com.oplus.aiunit.vision;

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

/* compiled from: RegionClipRenderer.kt */
@SourceDebugExtension({"SMAP\nRegionClipRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionClipRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/RegionClipRenderer\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,275:1\n46#2,3:276\n*S KotlinDebug\n*F\n+ 1 RegionClipRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/RegionClipRenderer\n*L\n145#1:276,3\n*E\n"})
/* loaded from: classes9.dex */
public final class gni extends gsi {
    public static final Lazy<r69> u = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<r69> v = LazyKt.lazy(a.INSTANCE);
    public static final FloatBuffer w = t61.c(new float[]{-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f});
    public final cb1 h;
    public final cb1 i;
    public final e5n j;
    public final e5n k;
    public final e5n l;
    public final e5n m;
    public final z4n n;
    public final z4n o;
    public final t4k[] p;
    public final float[] q;
    public final float[] r;
    public final float[] s;
    public final Lazy t = LazyKt.lazy(c.INSTANCE);

    /* compiled from: RegionClipRenderer.kt */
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
            r69.e(q4k.s);
            r69.e(q4k.p);
            r69.e(q4k.Q);
            r69.e(q4k.R);
            r69.f(q4k.A0);
            r69.f(q4k.B0);
            r69.f(q4k.C0);
            r69.d(q4k.M0);
            r69.b(q4k.V0);
            r69.c(q4k.O0);
            return r69;
        }
    }

    /* compiled from: RegionClipRenderer.kt */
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

    /* compiled from: RegionClipRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<c6i> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final c6i invoke() {
            Lazy<r69> lazy = gni.u;
            return new c6i(gni.u.getValue(), gni.v.getValue());
        }
    }

    public gni() {
        super("RegionClipRenderer");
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
        e5n e5n4 = new e5n("uPoint");
        this.m = e5n4;
        z4n z4n = new z4n("uTex");
        this.n = z4n;
        z4n z4n2 = new z4n("uUseReginClip");
        this.o = z4n2;
        this.p = new t4k[]{cb1, cb12, e5n, e5n2, e5n3, z4n, e5n4, z4n2};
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

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return (c6i) this.t.getValue();
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        o69 e = super.e(c6i);
        Intrinsics.checkNotNull(e);
        if (c6i == null) {
            e.b();
            ig2.a aVar = ig2.e;
            ig2 b2 = ig2.c.b(w);
            b2.b();
            b2.f();
            this.h.b(0);
            this.i.b(3);
            b2.d();
            float[] fArr = this.q;
            Matrix.setIdentityM(fArr, 0);
            e5n.b(this.j, fArr);
            e.a();
        }
        return e;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        ioa ioa;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNull(o69);
        o69.b();
        z4n z4n = this.o;
        z4n.b(0);
        o69.a();
        seb.a aVar = seb.d;
        pkd pkd = pkd.f;
        float[] fArr = (float[]) eri.b(aVar.a(pkd, "regionClipPoint"));
        if (fArr != null) {
            ioa ioa2 = (ioa) eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
            ioa ioa3 = null;
            if (ioa2 != null) {
                iri.a(eri, ioa2);
            } else {
                ioa2 = null;
            }
            if (ioa2 == null) {
                kg8.K("RegionClipRenderer", "getOrLog: [render] texture is null.", null);
            } else {
                ioa3 = ioa2;
            }
            if (ioa3 != null) {
                ioa3.load();
                o69.b();
                z4n.b(1);
                int width = ioa3.getWidth();
                int height = ioa3.getHeight();
                float[] fArr2 = this.q;
                Matrix.setIdentityM(fArr2, 0);
                e5n.b(this.j, fArr2);
                float[] fArr3 = this.r;
                Matrix.setIdentityM(fArr3, 0);
                e5n.b(this.k, fArr3);
                float[] fArr4 = this.s;
                Matrix.setIdentityM(fArr4, 0);
                e5n.b(this.l, fArr4);
                e5n.b(this.m, fArr);
                ioa3.V(0);
                this.n.b(0);
                if (Intrinsics.areEqual(o69.f7902a, d())) {
                    ig2.a aVar2 = ig2.e;
                    FloatBuffer floatBuffer = w;
                    ig2.c.b(floatBuffer).a();
                    ioa = (ioa) eri.b(aVar.a(pkd, "outputTexture"));
                    if (ioa == null) {
                        ioa = new ifi(width, height, ioa3.g(), ioa3.getTexConfig(), 0, 48);
                    }
                    iri.a(eri, ioa);
                    GLES20.glActiveTexture(34015);
                    ioa.load();
                    fs7 fs7 = new fs7(floatBuffer.capacity() / 5, width, height);
                    GlCanvas.a aVar3 = GlCanvas.f13983a;
                    GlCanvas a2 = GlCanvas.b.a(fs7);
                    Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.canvas.FboGlCanvas");
                    cs7 cs7 = (cs7) a2;
                    cs7.d(ioa);
                    cs7.a();
                    ig2.e();
                } else {
                    ioa = new fad(width, height, ioa3.g(), ioa3.getTexConfig());
                }
                o69.a();
                iri.c(eri, ioa3);
                eri.n(aVar.a(pkd, "outputTexture"), ioa);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final String toString() {
        return this.f4728a;
    }
}
