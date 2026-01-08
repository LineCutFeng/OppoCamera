package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.seb;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrTransformRendererGroup.kt */
@RequiresApi(34)
@SourceDebugExtension({"SMAP\nHdrTransformRendererGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrTransformRendererGroup.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/video/HdrTransformRendererGroup\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,137:1\n1#2:138\n*E\n"})
/* loaded from: classes9.dex */
public final class mt9 extends ksi {
    public final qu8 k;
    public final lt9 l;
    public final s3n m;

    public mt9() {
        super("HdrTransformRendererGroup");
        gsi.d.getClass();
        gsi b = gsi.b.b(qu8.class);
        ksi.m(this, b);
        this.k = (qu8) b;
        gsi b2 = gsi.b.b(lt9.class);
        ksi.m(this, b2);
        this.l = (lt9) b2;
        gsi b3 = gsi.b.b(s3n.class);
        ksi.m(this, b3);
        this.m = (s3n) b3;
    }

    @Override // com.oplus.aiunit.vision.ksi, com.oplus.aiunit.vision.gsi
    public final o69 e(c6i c6i) {
        return super.e(null);
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        boolean z;
        ioa ioa;
        ColorSpace colorSpace;
        boolean z2;
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        boolean z3 = false;
        if (bi8.f2380a) {
            z = ((Boolean) ci8.H1.getValue()).booleanValue();
        } else {
            z = false;
        }
        if (!z && (ioa = (ioa) eri.b(seb.d.a(pkd.e, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE))) != null) {
            Lazy lazy = yk4.f12585a;
            ColorSpace g = ioa.g();
            Intrinsics.checkNotNullParameter(g, "<this>");
            ColorSpace[] colorSpaceArr = (ColorSpace[]) yk4.u.getValue();
            int length = colorSpaceArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    colorSpace = null;
                    break;
                }
                colorSpace = colorSpaceArr[i];
                if (colorSpace == g) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    break;
                }
                i++;
            }
            if (colorSpace != null) {
                z3 = true;
            }
            if (z3) {
                seb.a aVar = seb.d;
                pkd pkd = pkd.f;
                eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), ioa);
                qu8 qu8 = this.k;
                if (qu8 != null) {
                    eri.n(aVar.a(pkd, "colorspace"), yk4.e());
                    eri.f(aVar.a(pkd, "outputTexture"));
                    qu8.f(eri, o69);
                    eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
                }
                lt9 lt9 = this.l;
                if (lt9 != null) {
                    eri.q(pkd.e, pkd, "hdrTransformData");
                    eri.f(aVar.a(pkd, "outputTexture"));
                    lt9.f(eri, o69);
                    eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
                    eri.n(aVar.a(pkd, "gainmapTexture"), eri.d(aVar.a(pkd, "outputGainTexture"), aVar.a(pkd, "gainmapTexture")));
                }
                s3n s3n = this.m;
                if (s3n != null) {
                    pkd pkd2 = pkd.e;
                    eri.q(pkd2, pkd, "colorspace");
                    eri.q(pkd2, pkd, "deviceHdrSdrRatio");
                    eri.n(aVar.a(pkd, "unUseCombineUhdr"), Boolean.FALSE);
                    eri.f(aVar.a(pkd, "outputTexture"));
                    s3n.f(eri, o69);
                    eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE)));
                    eri.q(pkd, pkd2, "colorspace");
                }
            }
        }
    }
}
