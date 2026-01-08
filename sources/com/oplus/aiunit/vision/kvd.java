package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.graphics.opengl.QuadTextureRenderer;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.ig2;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.foundation.opengl2.canvas.GlCanvas;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.FloatBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OesToRgbRenderer.kt */
@SourceDebugExtension({"SMAP\nOesToRgbRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OesToRgbRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/video/OesToRgbRenderer\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,273:1\n46#2,3:274\n*S KotlinDebug\n*F\n+ 1 OesToRgbRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/video/OesToRgbRenderer\n*L\n137#1:274,3\n*E\n"})
/* loaded from: classes9.dex */
public final class kvd extends gsi {
    public static final Lazy<r69> s = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<r69> t = LazyKt.lazy(a.INSTANCE);
    public static final FloatBuffer u = t61.c(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f});
    public final cb1 h;
    public final cb1 i;
    public final e5n j;
    public final e5n k;
    public final e5n l;
    public final z4n m;
    public final t4k[] n;
    public final float[] o;
    public final float[] p;
    public final float[] q;
    public final Lazy r = LazyKt.lazy(c.INSTANCE);

    /* compiled from: OesToRgbRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<r69> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final r69 invoke() {
            r69 r69 = new r69();
            q4k q4k = q4k.f;
            Intrinsics.checkNotNullParameter(q4k, Downloads.Impl.RequestHeaders.COLUMN_HEADER);
            if (q4k.b > r69.f9298a.b) {
                r69.f9298a = q4k;
            }
            r69.e(q4k.r);
            r69.e(q4k.s);
            r69.e(q4k.q);
            r69.d(q4k.M0);
            r69.c(q4k.O0);
            return r69;
        }
    }

    /* compiled from: OesToRgbRenderer.kt */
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

    /* compiled from: OesToRgbRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<c6i> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final c6i invoke() {
            Lazy<r69> lazy = kvd.s;
            return new c6i(kvd.s.getValue(), kvd.t.getValue());
        }
    }

    public kvd() {
        super("OesToRgbRenderer");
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
        this.n = new t4k[]{cb1, cb12, e5n, e5n2, e5n3, z4n};
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.o = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.p = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.q = fArr3;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.n;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return (c6i) this.r.getValue();
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        o69 e = super.e(c6i);
        Intrinsics.checkNotNull(e);
        if (c6i == null) {
            e.b();
            ig2.a aVar = ig2.e;
            ig2 b2 = ig2.c.b(u);
            b2.b();
            b2.f();
            this.h.b(0);
            this.i.b(3);
            b2.d();
            float[] fArr = this.o;
            Matrix.setIdentityM(fArr, 0);
            e5n.b(this.j, fArr);
            e.a();
        }
        return e;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r15v5, resolved type: com.oplus.aiunit.vision.ifi */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        fad fad;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNull(o69);
        seb.a aVar = seb.d;
        pkd pkd = pkd.f;
        ioa ioa = (ioa) eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
        ioa ioa2 = null;
        if (ioa != null) {
            iri.a(eri, ioa);
        } else {
            ioa = null;
        }
        if (ioa == null) {
            kg8.K("OesToRgbRenderer", "getOrLog: [render] texture is null.", null);
        } else {
            ioa2 = ioa;
        }
        if (ioa2 != null) {
            ioa2.load();
            o69.b();
            int width = ioa2.getWidth();
            int height = ioa2.getHeight();
            float[] fArr = this.o;
            Matrix.setIdentityM(fArr, 0);
            e5n.b(this.j, fArr);
            float[] fArr2 = this.p;
            Matrix.setIdentityM(fArr2, 0);
            float width2 = (float) ioa2.getWidth();
            float height2 = (float) ioa2.getHeight();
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
            float[] fArr3 = this.q;
            Matrix.setIdentityM(fArr3, 0);
            Matrix.orthoM(this.q, 0, 0.0f, f, f2, 0.0f, -1.0f, 1.0f);
            e5n.b(this.l, fArr3);
            ioa2.V(0);
            this.m.b(0);
            if (Intrinsics.areEqual(o69.f7902a, d())) {
                ig2.a aVar2 = ig2.e;
                FloatBuffer floatBuffer = u;
                ig2.c.b(floatBuffer).a();
                ifi ifi = new ifi(width, height, ioa2.g(), TexConfig.RGBA_F16, 0, 48);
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
                fad fad2 = new fad(width, height, ioa2.g(), TexConfig.RGBA_F16);
                iri.a(eri, fad2);
                fad = fad2;
            }
            o69.a();
            iri.c(eri, ioa2);
            eri.n(aVar.a(pkd, "outputTexture"), fad == 1 ? 1 : 0);
        }
    }
}
