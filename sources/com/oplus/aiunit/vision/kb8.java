package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.seb;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FrameRendererGroup.kt */
@SourceDebugExtension({"SMAP\nFrameRendererGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FrameRendererGroup.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/normal/FrameRendererGroup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
/* loaded from: classes9.dex */
public final class kb8 extends ksi {
    public final qu8 k;
    public final gni l;
    public final jb8 m;

    public kb8() {
        super("FrameRendererGroup");
        gsi.d.getClass();
        gsi b = gsi.b.b(qu8.class);
        ksi.m(this, b);
        this.k = (qu8) b;
        gsi b2 = gsi.b.b(gni.class);
        ksi.m(this, b2);
        this.l = (gni) b2;
        gsi b3 = gsi.b.b(jb8.class);
        ksi.m(this, b3);
        this.m = (jb8) b3;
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
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        pkd pkd = pkd.f;
        eri.i(pkd);
        pkd pkd2 = pkd.e;
        eri.q(pkd2, pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        qu8 qu8 = this.k;
        if (qu8 != null) {
            eri.q(pkd2, pkd, "colorspace");
            seb.a aVar = seb.d;
            eri.f(aVar.a(pkd, "outputTexture"));
            qu8.f(eri, o69);
            eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
        }
        gni gni = this.l;
        if (gni != null) {
            eri.q(pkd2, pkd, "regionClipPoint");
            seb.a aVar2 = seb.d;
            eri.f(aVar2.a(pkd, "outputTexture"));
            gni.f(eri, o69);
            eri.n(aVar2.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar2.a(pkd, "outputTexture"), aVar2.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
        }
        jb8 jb8 = this.m;
        if (jb8 != null) {
            eri.q(pkd2, pkd, "bufferInfo");
            eri.q(pkd2, pkd, "matrixMaxZ");
            eri.q(pkd2, pkd, "contentMatrix");
            eri.q(pkd2, pkd, "fullVisibleRect");
            eri.q(pkd2, pkd, "transform");
            eri.q(pkd2, pkd, "mixRatio");
            jb8.f(eri, o69);
        }
    }
}
