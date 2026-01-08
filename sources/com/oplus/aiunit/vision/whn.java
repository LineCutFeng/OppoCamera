package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.foundation.hdrtransform.a;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VideoRendererGroup.kt */
@SourceDebugExtension({"SMAP\nVideoRendererGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoRendererGroup.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/video/VideoRendererGroup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,152:1\n1#2:153\n*E\n"})
/* loaded from: classes9.dex */
public final class whn extends ksi {
    public final kvd k;
    public final mt9 l;
    public final kb8 m;

    public whn() {
        super("VideoRendererGroup");
        mt9 mt9;
        gsi.d.getClass();
        gsi b = gsi.b.b(kvd.class);
        ksi.m(this, b);
        this.k = (kvd) b;
        if (!h01.c() || !a.b()) {
            mt9 = null;
        } else {
            gsi b2 = gsi.b.b(mt9.class);
            ksi.m(this, b2);
            mt9 = (mt9) b2;
        }
        this.l = mt9;
        gsi b3 = gsi.b.b(kb8.class);
        ksi.m(this, b3);
        this.m = (kb8) b3;
    }

    @Override // com.oplus.aiunit.vision.ksi, com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        return super.e(null);
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        ColorSpace colorSpace;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        pkd pkd = pkd.f;
        eri.i(pkd);
        seb.a aVar = seb.d;
        pkd pkd2 = pkd.e;
        if (1.0f - ((Number) eri.m(aVar.a(pkd2, "mixRatio"))).floatValue() > 0.0f) {
            ioa ioa = (ioa) eri.b(aVar.a(pkd2, "videoTexture"));
            eri.n(aVar.a(pkd2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), ioa);
            eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), ioa);
            seb a2 = aVar.a(pkd2, "colorspace");
            if (ioa != null) {
                colorSpace = ioa.g();
            } else {
                colorSpace = null;
            }
            eri.n(a2, colorSpace);
            eri.f(aVar.a(pkd, "outputTexture"));
            this.k.f(eri, o69);
            eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
            mt9 mt9 = this.l;
            if (mt9 != null) {
                eri.n(aVar.a(pkd2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
                eri.f(aVar.a(pkd, "outputTexture"));
                mt9.f(eri, o69);
                eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
                eri.n(aVar.a(pkd2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), (ioa) eri.b(aVar.a(pkd2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
                eri.n(aVar.a(pkd2, "colorspace"), (ColorSpace) eri.b(aVar.a(pkd2, "colorspace")));
            }
            float floatValue = ((Number) eri.m(aVar.a(pkd2, "mixRatio"))).floatValue();
            eri.n(aVar.a(pkd2, "mixRatio"), Float.valueOf(1.0f - floatValue));
            eri.q(pkd, pkd2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
            eri.f(aVar.a(pkd, "outputTexture"));
            this.m.f(eri, o69);
            eri.n(aVar.a(pkd2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), (ioa) eri.b(aVar.a(pkd2, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
            eri.n(aVar.a(pkd2, "mixRatio"), Float.valueOf(floatValue));
        }
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final String toString() {
        return this.f4728a;
    }
}
