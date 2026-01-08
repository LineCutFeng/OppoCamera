package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.opengl.Matrix;
import androidx.graphics.lowlatency.BufferInfo;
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

/* compiled from: FrameRenderer.kt */
@SourceDebugExtension({"SMAP\nFrameRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/FrameRenderer\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,295:1\n46#2,3:296\n46#2,3:299\n46#2,3:303\n1#3:302\n*S KotlinDebug\n*F\n+ 1 FrameRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/FrameRenderer\n*L\n143#1:296,3\n156#1:299,3\n158#1:303,3\n*E\n"})
/* loaded from: classes9.dex */
public final class jb8 extends gsi {
    public static final Lazy<r69> t = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<r69> u = LazyKt.lazy(a.INSTANCE);
    public static final FloatBuffer v = t61.c(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f});
    public final cb1 h;
    public final cb1 i;
    public final e5n j;
    public final e5n k;
    public final e5n l;
    public final z4n m;
    public final x4n n;
    public final t4k[] o;
    public final float[] p;
    public final float[] q;
    public final float[] r;
    public final c6i s = new c6i(t.getValue(), u.getValue());

    /* compiled from: FrameRenderer.kt */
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
            r69.a(q4k.Y);
            r69.e(q4k.r);
            r69.e(q4k.s);
            r69.e(q4k.p);
            r69.e(q4k.m);
            r69.d(q4k.M0);
            r69.b(q4k.L0);
            r69.c(q4k.O0);
            return r69;
        }
    }

    /* compiled from: FrameRenderer.kt */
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

    public jb8() {
        super("FrameRenderer");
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
        x4n x4n = new x4n("uMixRatio");
        this.n = x4n;
        this.o = new t4k[]{cb1, cb12, e5n, e5n2, e5n3, z4n, x4n};
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.p = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.q = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.r = fArr3;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.o;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return this.s;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        o69 e = super.e(c6i);
        Intrinsics.checkNotNull(e);
        e.b();
        ig2.a aVar = ig2.e;
        ig2 b2 = ig2.c.b(v);
        b2.b();
        b2.f();
        this.h.b(0);
        this.i.b(3);
        b2.d();
        float[] fArr = this.p;
        Matrix.setIdentityM(fArr, 0);
        e5n.b(this.j, fArr);
        e.a();
        return e;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNull(o69);
        seb.a aVar = seb.d;
        pkd pkd = pkd.f;
        ioa ioa = (ioa) eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
        if (ioa != null) {
            iri.a(eri, ioa);
        } else {
            ioa = null;
        }
        if (ioa == null) {
            kg8.K("FrameRenderer", "getOrLog: [render] texture is null.", null);
            ioa = null;
        }
        if (ioa != null) {
            ioa.load();
            o69.b();
            BufferInfo bufferInfo = (BufferInfo) eri.m(aVar.a(pkd, "bufferInfo"));
            int width = bufferInfo.getWidth();
            int height = bufferInfo.getHeight();
            Float f3 = (Float) eri.b(aVar.a(pkd, "matrixMaxZ"));
            if (f3 != null) {
                f = f3.floatValue();
            } else {
                f = 1.0f;
            }
            float f4 = (float) width;
            float f5 = (float) height;
            if (f <= 0.0f) {
                f = 1.0f;
            }
            float[] fArr = this.r;
            Matrix.setIdentityM(fArr, 0);
            Matrix.orthoM(this.r, 0, 0.0f, f4, 0.0f, f5, -f, f);
            e5n.b(this.l, fArr);
            Object b2 = eri.b(aVar.a(pkd, "contentMatrix"));
            if (b2 == null) {
                kg8.K("FrameRenderer", "getOrLog: [render] contentTransform is null is null.", null);
                b2 = null;
            }
            float[] fArr2 = (float[]) b2;
            if (fArr2 == null) {
                fArr2 = new float[16];
                Matrix.setIdentityM(fArr2, 0);
            }
            Object b3 = eri.b(aVar.a(pkd, "fullVisibleRect"));
            if (b3 == null) {
                kg8.K("FrameRenderer", "getOrLog: [render] fullVisibleRect is null is null.", null);
                b3 = null;
            }
            RectF rectF = (RectF) b3;
            if (rectF == null) {
                rectF = new RectF(0.0f, 0.0f, f4, f5);
            }
            float width2 = (float) ioa.getWidth();
            float height2 = (float) ioa.getHeight();
            float j = oya.j(width2, height2, rectF.width(), rectF.height(), 2);
            float[] fArr3 = this.q;
            Matrix.setIdentityM(fArr3, 0);
            Matrix.scaleM(fArr3, 0, width2 * j, height2 * j, 1.0f);
            float[] fArr4 = this.q;
            Matrix.multiplyMM(fArr4, 0, fArr2, 0, fArr4, 0);
            e5n.b(this.k, fArr3);
            float[] fArr5 = (float[]) eri.m(aVar.a(pkd, "transform"));
            float[] fArr6 = this.p;
            Matrix.setIdentityM(fArr6, 0);
            float[] fArr7 = this.p;
            Matrix.multiplyMM(fArr7, 0, fArr5, 0, fArr7, 0);
            e5n.b(this.j, fArr6);
            Float f6 = (Float) eri.b(aVar.a(pkd, "mixRatio"));
            if (f6 != null) {
                f2 = f6.floatValue();
            } else {
                f2 = 1.0f;
            }
            this.n.b(f2);
            ioa.V(0);
            this.m.b(0);
            ig2.a aVar2 = ig2.e;
            FloatBuffer floatBuffer = v;
            ig2.c.b(floatBuffer).a();
            p8j p8j = new p8j(floatBuffer.capacity() / 5, width, height);
            GlCanvas.a aVar3 = GlCanvas.f13983a;
            GlCanvas a2 = GlCanvas.b.a(p8j);
            Intrinsics.checkNotNull(a2, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.canvas.ScreenGlCanvas");
            dgj dgj = (dgj) a2;
            int frameBufferId = bufferInfo.getFrameBufferId();
            dgj.getClass();
            qi8.b("ScreenGlCanvas.draw", new bgj(frameBufferId, dgj));
            dgj.a();
            ig2.e();
            o69.a();
        }
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final String toString() {
        return this.f4728a;
    }
}
