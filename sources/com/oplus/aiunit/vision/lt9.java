package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.hdrtransform.HdrTransformType;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrTransformRenderer.kt */
@SourceDebugExtension({"SMAP\nHdrTransformRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrTransformRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/video/HdrTransformRenderer\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n26#2:135\n46#3,3:136\n46#3,3:139\n1#4:142\n*S KotlinDebug\n*F\n+ 1 HdrTransformRenderer.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/video/HdrTransformRenderer\n*L\n71#1:135\n75#1:136,3\n78#1:139,3\n*E\n"})
/* loaded from: classes9.dex */
public final class lt9 extends gsi {
    public boolean i;
    public final Lazy h = LazyKt.lazy(b.INSTANCE);
    public final c6i j = new c6i(0);
    public final t4k[] k = new t4k[0];

    /* compiled from: HdrTransformRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "render: process fail.";
        }
    }

    /* compiled from: HdrTransformRenderer.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<wba> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final wba invoke() {
            return com.oplus.gallery.foundation.hdrtransform.a.a(HdrTransformType.GPU);
        }
    }

    public lt9() {
        super("HdrTransformRenderer");
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final t4k[] b() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final c6i d() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.gsi
    public final void i(eri eri, o69 o69) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        seb.a aVar = seb.d;
        pkd pkd = pkd.f;
        ioa ioa = (ioa) eri.b(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
        if (ioa != null) {
            iri.a(eri, ioa);
        } else {
            ioa = null;
        }
        if (ioa == null) {
            kg8.K("HdrTransformRenderer", "getOrLog: [render] texture is null.", null);
            ioa = null;
        }
        if (ioa != null) {
            ioa.load();
            Object b2 = eri.b(aVar.a(pkd, "hdrTransformData"));
            if (b2 == null) {
                kg8.K("HdrTransformRenderer", "getOrLog: [render] data is null.", null);
                b2 = null;
            }
            HdrTransformData hdrTransformData = (HdrTransformData) b2;
            if (hdrTransformData != null) {
                boolean z = this.i;
                Lazy lazy = this.h;
                if (!z) {
                    ((wba) lazy.getValue()).a(new l1b(hdrTransformData.getTmcMode(), hdrTransformData.getCameraMode(), hdrTransformData.getGammaEnable(), hdrTransformData.getLutEnable(), hdrTransformData.getSharpenEnable(), hdrTransformData.getLightUpEnable()));
                    this.i = true;
                }
                ifi ifi = new ifi(ioa.getWidth(), ioa.getHeight(), yk4.c(), (TexConfig) null, 0, 56);
                iri.a(eri, ifi);
                ifi.load();
                si8 si8 = new si8(ioa.getWidth() / 2, ioa.getHeight() / 2);
                iri.a(eri, si8);
                si8.load();
                lri.f6888a.getClass();
                i89 f = lri.f(ioa);
                i89 f2 = lri.f(ifi);
                ri8 e = lri.e(si8);
                if (!((wba) lazy.getValue()).b(new rqm(new hqm(f, f2, e), hdrTransformData.getCameraMode(), hdrTransformData.getLuxIndex(), hdrTransformData.getFaceLumaRatio(), hdrTransformData.getFaceNum(), hdrTransformData.getZoomFactor(), hdrTransformData.getHlgDstGammaTable(), hdrTransformData.getSrgbDstGammaTable(), Integer.valueOf(hdrTransformData.getSharpenRadius()), Float.valueOf(hdrTransformData.getSharpenSigma()), hdrTransformData.getCcmData(), hdrTransformData.getImageCoeff()))) {
                    kg8.s("HdrTransformRenderer", 3, null, a.INSTANCE, 4);
                    return;
                }
                IHdrMetadataPack iHdrMetadataPack = e.f;
                Intrinsics.checkNotNullParameter(iHdrMetadataPack, "<set-?>");
                si8.q = iHdrMetadataPack;
                iri.c(eri, ioa);
                eri.n(aVar.a(pkd, "outputTexture"), ifi);
                eri.n(aVar.a(pkd, "outputGainTexture"), si8);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gsi, com.oplus.aiunit.vision.oja
    public final void recycle() {
        this.i = false;
        ((wba) this.h.getValue()).destroy();
    }
}
