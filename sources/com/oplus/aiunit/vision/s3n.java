package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.Matrix;
import androidx.annotation.RequiresApi;
import androidx.graphics.opengl.QuadTextureRenderer;
import com.oplus.aiunit.vision.ig2;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.canvas.GlCanvas;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.FloatBuffer;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: UhdrRenderer.kt */
@RequiresApi(34)
@SourceDebugExtension({"SMAP\nUhdrRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UhdrRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/image/UhdrRenderer\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,439:1\n46#2,3:440\n46#2,3:443\n46#2,3:446\n*S KotlinDebug\n*F\n+ 1 UhdrRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/image/UhdrRenderer\n*L\n226#1:440,3\n229#1:443,3\n233#1:446,3\n*E\n"})
/* loaded from: classes9.dex */
public final class s3n extends gsi {
    public static final Lazy<r69> E = LazyKt.lazy(b.INSTANCE);
    public static final Lazy<r69> F = LazyKt.lazy(a.INSTANCE);
    public static final FloatBuffer G = t61.c(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.0f});
    public final float[] A;
    public final float[] B;
    public final float[] C;
    public final c6i D = new c6i(E.getValue(), F.getValue());
    public final cb1 h;
    public final cb1 i;
    public final e5n j;
    public final e5n k;
    public final e5n l;
    public final z4n m;
    public final z4n n;
    public final a5n o;
    public final a5n p;
    public final a5n q;
    public final a5n r;
    public final a5n s;
    public final x4n t;
    public final x4n u;
    public final x4n v;
    public final z4n w;
    public final z4n x;
    public final z4n y;
    public final t4k[] z;

    /* compiled from: UhdrRenderer.kt */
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
            r69.e(q4k.t);
            r69.e(q4k.u);
            r69.e(q4k.v);
            r69.e(q4k.w);
            r69.e(q4k.x);
            r69.e(q4k.y);
            r69.e(q4k.z);
            r69.e(q4k.A);
            r69.e(q4k.B);
            r69.e(q4k.C);
            r69.e(q4k.D);
            r69.e(q4k.E);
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
            r69.f(q4k.z0);
            r69.d(q4k.M0);
            r69.b(q4k.N0);
            r69.c(q4k.O0);
            return r69;
        }
    }

    /* compiled from: UhdrRenderer.kt */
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

    public s3n() {
        super("UhdrRenderer");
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
        z4n z4n2 = new z4n("uGainmap");
        this.n = z4n2;
        a5n a5n = new a5n("uLogRatioMin");
        this.o = a5n;
        a5n a5n2 = new a5n("uLogRatioMax");
        this.p = a5n2;
        a5n a5n3 = new a5n("uGainmapGamma");
        this.q = a5n3;
        a5n a5n4 = new a5n("uEpsilonSdr");
        this.r = a5n4;
        a5n a5n5 = new a5n("uEpsilonHdr");
        this.s = a5n5;
        x4n x4n = new x4n("uLogDeviceHdrSdrRatio");
        this.t = x4n;
        x4n x4n2 = new x4n("uLogDisplaySdrRatio");
        this.u = x4n2;
        x4n x4n3 = new x4n("uLogDisplayHdrRatio");
        this.v = x4n3;
        z4n z4n3 = new z4n("uSingleChannel");
        this.w = z4n3;
        z4n z4n4 = new z4n("uUseCombineUhdr");
        this.x = z4n4;
        z4n z4n5 = new z4n("uUhdrSrcMode");
        this.y = z4n5;
        this.z = new t4k[]{cb1, cb12, e5n, e5n2, e5n3, z4n, z4n2, a5n, a5n2, a5n3, a5n4, a5n5, x4n, x4n2, x4n3, z4n3, z4n4, z4n5};
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        this.A = fArr;
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        this.B = fArr2;
        float[] fArr3 = new float[16];
        Matrix.setIdentityM(fArr3, 0);
        this.C = fArr3;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.z;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return this.D;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        o69 e = super.e(c6i);
        Intrinsics.checkNotNull(e);
        if (c6i == null) {
            e.b();
            ig2.a aVar = ig2.e;
            ig2 b2 = ig2.c.b(G);
            b2.b();
            b2.f();
            this.h.b(0);
            this.i.b(3);
            b2.d();
            float[] fArr = this.A;
            Matrix.setIdentityM(fArr, 0);
            e5n.b(this.j, fArr);
            e.a();
        }
        return e;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v27, resolved type: com.oplus.aiunit.vision.ifi */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        UHdrMetadataPack uHdrMetadataPack;
        UltraHdrInfo ultraHdrInfo;
        ColorSpace.Rgb rgb;
        float f;
        int i;
        ColorSpace colorSpace;
        ColorSpace colorSpace2;
        fad fad;
        boolean z;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNull(o69);
        o69.b();
        z4n z4n = this.x;
        z4n.b(0);
        o69.a();
        seb.a aVar = seb.d;
        pkd pkd = pkd.f;
        if (!Intrinsics.areEqual(eri.b(aVar.a(pkd, "unUseCombineUhdr")), Boolean.TRUE)) {
            cba cba = (cba) eri.b(aVar.a(pkd, "gainmapTexture"));
            if (cba != null) {
                iri.a(eri, cba);
            } else {
                cba = null;
            }
            if (cba == null) {
                kg8.K("UhdrRenderer", "getOrLog: [render] gainmapTexture is null.", null);
                cba = null;
            }
            if (cba != null) {
                cba.load();
                IHdrMetadataPack x = cba.x();
                if (x instanceof UHdrMetadataPack) {
                    uHdrMetadataPack = (UHdrMetadataPack) x;
                } else {
                    uHdrMetadataPack = null;
                }
                if (uHdrMetadataPack != null) {
                    ultraHdrInfo = uHdrMetadataPack.getMetadata();
                } else {
                    ultraHdrInfo = null;
                }
                if (ultraHdrInfo == null) {
                    kg8.K("UhdrRenderer", "getOrLog: [render] uhdrInfo is null.", null);
                    ultraHdrInfo = null;
                }
                if (ultraHdrInfo != null && ultraHdrInfo.checkIsValid()) {
                    ioa ioa = (ioa) eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
                    if (ioa != null) {
                        iri.a(eri, ioa);
                    } else {
                        ioa = null;
                    }
                    if (ioa == null) {
                        kg8.K("UhdrRenderer", "getOrLog: [render] baseTexture is null.", null);
                        ioa = null;
                    }
                    if (ioa != null) {
                        ioa.load();
                        seb a2 = aVar.a(pkd, "colorspace");
                        ColorSpace colorSpace3 = (ColorSpace) eri.b(aVar.a(pkd, "colorspace"));
                        if (colorSpace3 != null) {
                            Lazy lazy = yk4.f12585a;
                            Intrinsics.checkNotNullParameter(colorSpace3, "<this>");
                            if (Intrinsics.areEqual(colorSpace3, yk4.c())) {
                                rgb = yk4.f();
                            } else if (Intrinsics.areEqual(colorSpace3, yk4.j())) {
                                rgb = yk4.h();
                            } else if (Intrinsics.areEqual(colorSpace3, yk4.d())) {
                                rgb = yk4.g();
                            } else {
                                boolean areEqual = Intrinsics.areEqual(colorSpace3, yk4.k());
                                rgb = colorSpace3;
                                if (areEqual) {
                                    rgb = yk4.i();
                                }
                            }
                        } else {
                            rgb = null;
                        }
                        eri.n(a2, rgb);
                        Float f2 = (Float) eri.b(aVar.a(pkd, "deviceHdrSdrRatio"));
                        if (f2 != null) {
                            f = f2.floatValue();
                        } else {
                            f = 1.0f;
                        }
                        float log = (float) Math.log((double) f);
                        if (log > 0.0f) {
                            o69.b();
                            z4n.b(1);
                            int width = ioa.getWidth();
                            int height = ioa.getHeight();
                            float[] fArr = this.B;
                            Matrix.setIdentityM(fArr, 0);
                            float width2 = (float) ioa.getWidth();
                            float height2 = (float) ioa.getHeight();
                            float f3 = (float) width;
                            float f4 = (float) height;
                            float min = Math.min(f3 / width2, f4 / height2);
                            float f5 = width2 * min;
                            float f6 = height2 * min;
                            float f7 = (float) 2;
                            float f8 = (f3 - f5) / f7;
                            float f9 = (f4 - f6) / f7;
                            RectF rectF = new RectF(f8, f9, f5 + f8, f6 + f9);
                            Matrix.translateM(fArr, 0, rectF.left, rectF.top, 0.0f);
                            Matrix.scaleM(fArr, 0, rectF.width(), rectF.height(), 1.0f);
                            e5n.b(this.k, fArr);
                            float[] fArr2 = this.C;
                            Matrix.setIdentityM(fArr2, 0);
                            Matrix.orthoM(this.C, 0, 0.0f, f3, f4, 0.0f, -1.0f, 1.0f);
                            e5n.b(this.l, fArr2);
                            if (cba.c() == 1) {
                                i = 1;
                            } else {
                                i = 0;
                            }
                            this.w.b(i);
                            this.y.b(iri.b(ioa.g()));
                            float[] gamma = ultraHdrInfo.getGamma();
                            GLES20.glUniform3f(this.q.f10212a, gamma[0], gamma[1], gamma[2]);
                            GlUtil.a();
                            GLES20.glUniform3f(this.o.f10212a, (float) Math.log((double) ultraHdrInfo.getRatioMin()[0]), (float) Math.log((double) ultraHdrInfo.getRatioMin()[1]), (float) Math.log((double) ultraHdrInfo.getRatioMin()[2]));
                            GlUtil.a();
                            GLES20.glUniform3f(this.p.f10212a, (float) Math.log((double) ultraHdrInfo.getRatioMax()[0]), (float) Math.log((double) ultraHdrInfo.getRatioMax()[1]), (float) Math.log((double) ultraHdrInfo.getRatioMax()[2]));
                            GlUtil.a();
                            GLES20.glUniform3f(this.r.f10212a, ultraHdrInfo.getEpsilonSdr()[0], ultraHdrInfo.getEpsilonSdr()[1], ultraHdrInfo.getEpsilonSdr()[2]);
                            GlUtil.a();
                            GLES20.glUniform3f(this.s.f10212a, ultraHdrInfo.getEpsilonHdr()[0], ultraHdrInfo.getEpsilonHdr()[1], ultraHdrInfo.getEpsilonHdr()[2]);
                            GlUtil.a();
                            this.t.b(log);
                            this.u.b((float) Math.log((double) ultraHdrInfo.getDisplayRatioSdr()));
                            this.v.b((float) Math.log((double) ultraHdrInfo.getDisplayRatioHdr()));
                            ioa.V(0);
                            this.m.b(0);
                            boolean z2 = true;
                            cba.V(1);
                            this.n.b(1);
                            Lazy lazy2 = yk4.f12585a;
                            ColorSpace g = ioa.g();
                            Intrinsics.checkNotNullParameter(g, "<this>");
                            Intrinsics.checkNotNullParameter(g, "<this>");
                            ColorSpace[] colorSpaceArr = (ColorSpace[]) yk4.x.getValue();
                            int length = colorSpaceArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    colorSpace = null;
                                    break;
                                }
                                ColorSpace colorSpace4 = colorSpaceArr[i2];
                                if (colorSpace4 == g) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    colorSpace = colorSpace4;
                                    break;
                                }
                                i2++;
                            }
                            if (colorSpace == null) {
                                z2 = false;
                            }
                            if (z2) {
                                colorSpace2 = (ColorSpace.Rgb) yk4.l.getValue();
                            } else if (yk4.m(g)) {
                                colorSpace2 = (ColorSpace) yk4.d.getValue();
                                Intrinsics.checkNotNull(colorSpace2);
                            } else {
                                colorSpace2 = g;
                            }
                            if (Intrinsics.areEqual(o69.f7902a, this.D)) {
                                ig2.a aVar2 = ig2.e;
                                FloatBuffer floatBuffer = G;
                                ig2.c.b(floatBuffer).a();
                                ifi ifi = new ifi(width, height, colorSpace2, TexConfig.RGBA_F16, 0, 48);
                                GLES20.glActiveTexture(34015);
                                ifi.load();
                                fs7 fs7 = new fs7(floatBuffer.capacity() / 5, width, height);
                                GlCanvas.a aVar3 = GlCanvas.f13983a;
                                GlCanvas a3 = GlCanvas.b.a(fs7);
                                Intrinsics.checkNotNull(a3, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.canvas.FboGlCanvas");
                                cs7 cs7 = (cs7) a3;
                                cs7.d(ifi);
                                cs7.a();
                                ig2.e();
                                fad = ifi;
                            } else {
                                fad = new fad(width, height, colorSpace2, TexConfig.RGBA_F16);
                            }
                            o69.a();
                            iri.c(eri, ioa);
                            iri.c(eri, cba);
                            eri.n(seb.d.a(pkd.f, "outputTexture"), fad == 1 ? 1 : 0);
                        }
                    }
                }
            }
        }
    }
}
