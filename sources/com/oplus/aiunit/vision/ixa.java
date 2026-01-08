package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.seb;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ImageRendererGroup.kt */
@SourceDebugExtension({"SMAP\nImageRendererGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageRendererGroup.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/image/ImageRendererGroup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,239:1\n1#2:240\n*E\n"})
/* loaded from: classes9.dex */
public final class ixa extends ksi {
    public final goe k;
    public final s3n l;
    public final qu8 m;
    public final gni n;
    public final jb8 o;

    public ixa() {
        super("ImageRendererGroup");
        s3n s3n;
        gsi.d.getClass();
        gsi b = gsi.b.b(goe.class);
        ksi.m(this, b);
        this.k = (goe) b;
        if (h01.c()) {
            gsi b2 = gsi.b.b(s3n.class);
            ksi.m(this, b2);
            s3n = (s3n) b2;
        } else {
            s3n = null;
        }
        this.l = s3n;
        gsi b3 = gsi.b.b(qu8.class);
        ksi.m(this, b3);
        this.m = (qu8) b3;
        gsi b4 = gsi.b.b(gni.class);
        ksi.m(this, b4);
        this.n = (gni) b4;
        gsi b5 = gsi.b.b(jb8.class);
        ksi.m(this, b5);
        this.o = (jb8) b5;
    }

    @Override // com.oplus.aiunit.vision.ksi, com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        boolean z;
        c6i c6i2;
        if (bi8.f2380a) {
            z = ((Boolean) ci8.L1.getValue()).booleanValue();
        } else {
            z = false;
        }
        if (z) {
            c6i2 = null;
        } else {
            c6i2 = this.i;
            c6i2.f2660a.i();
            c6i2.b.i();
        }
        return super.e(c6i2);
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        float f;
        boolean z;
        ColorSpace colorSpace;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        pkd pkd = pkd.f;
        eri.i(pkd);
        seb.a aVar = seb.d;
        pkd pkd2 = pkd.e;
        float floatValue = ((Number) eri.m(aVar.a(pkd2, "mixRatio"))).floatValue();
        if (floatValue > 0.0f) {
            eri.n(aVar.a(pkd2, "mixRatio"), Float.valueOf(floatValue));
            eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd2, "compareImageTexture"), aVar.a(pkd2, "imageTexture"), aVar.a(pkd2, "thumbnail")));
            eri.n(aVar.a(pkd, "gainmapTexture"), eri.b(aVar.a(pkd2, "imageGainmapTexture")));
            eri.q(pkd, pkd2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            eri.q(pkd, pkd2, "gainmapTexture");
            eri.q(pkd2, pkd, "overlapTexture");
            eri.q(pkd2, pkd, "overlapPosition");
            eri.q(pkd2, pkd, "overlapTextureAlpha");
            eri.f(aVar.a(pkd, "outputTexture"));
            this.k.f(eri, o69);
            eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
            s3n s3n = this.l;
            if (s3n != null) {
                Float f2 = (Float) eri.b(aVar.a(pkd2, "deviceHdrSdrRatio"));
                if (f2 != null) {
                    f = f2.floatValue();
                } else {
                    f = 1.0f;
                }
                eri.n(aVar.a(pkd, "deviceHdrSdrRatio"), Float.valueOf(f));
                ColorSpace colorSpace2 = (ColorSpace) eri.b(aVar.a(pkd2, "colorspace"));
                if (colorSpace2 == null) {
                    colorSpace2 = yk4.j();
                }
                seb a2 = aVar.a(pkd, "colorspace");
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                boolean z2 = false;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                ColorSpace colorSpace3 = null;
                if (!z) {
                    colorSpace = colorSpace2;
                } else {
                    colorSpace = null;
                }
                if (colorSpace == null) {
                    colorSpace = yk4.n(colorSpace2);
                }
                eri.n(a2, colorSpace);
                ioa ioa = (ioa) eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
                if (ioa != null) {
                    ColorSpace j = ioa.j();
                    if (yk4.m(colorSpace2)) {
                        j = null;
                    }
                    if (j == null) {
                        j = yk4.j();
                    }
                    if (i > 0) {
                        z2 = true;
                    }
                    if (!z2) {
                        colorSpace3 = j;
                    }
                    if (colorSpace3 == null) {
                        colorSpace3 = yk4.n(j);
                    }
                    ioa.s(colorSpace3);
                }
                eri.q(pkd2, pkd, "unUseCombineUhdr");
                eri.f(aVar.a(pkd, "outputTexture"));
                s3n.f(eri, o69);
                eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
                eri.q(pkd, pkd2, "colorspace");
            }
            eri.q(pkd2, pkd, "colorspace");
            this.m.f(eri, o69);
            eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
            eri.q(pkd2, pkd, "regionClipPoint");
            eri.f(aVar.a(pkd, "outputTexture"));
            this.n.f(eri, o69);
            eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
            eri.q(pkd2, pkd, "bufferInfo");
            eri.q(pkd2, pkd, "matrixMaxZ");
            eri.q(pkd2, pkd, "contentMatrix");
            eri.q(pkd2, pkd, "fullVisibleRect");
            eri.q(pkd2, pkd, "transform");
            eri.q(pkd2, pkd, "mixRatio");
            this.o.f(eri, o69);
        }
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final String toString() {
        return this.f4728a;
    }
}
