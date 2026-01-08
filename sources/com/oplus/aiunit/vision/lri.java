package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Gainmap;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.eri;
import com.oplus.aiunit.vision.fgi;
import com.oplus.aiunit.vision.gsi;
import com.oplus.aiunit.vision.ig2;
import com.oplus.aiunit.vision.o69;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.hdrtransform.HdrTransformType;
import com.oplus.gallery.foundation.opengl2.canvas.GlCanvas;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RenderHelper.kt */
@SourceDebugExtension({"SMAP\nRenderHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderHelper.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/helper/RenderHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,272:1\n1#2:273\n120#3:274\n90#3,6:275\n*S KotlinDebug\n*F\n+ 1 RenderHelper.kt\ncom/oplus/gallery/foundation/opengl2/render/renderer/helper/RenderHelper\n*L\n194#1:274\n195#1:275,6\n*E\n"})
/* loaded from: classes9.dex */
public final class lri {

    /* renamed from: a  reason: collision with root package name */
    public static final lri f6888a = new lri();

    /* compiled from: RenderHelper.kt */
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

    /* compiled from: RenderHelper.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "transformToUhdr: error.";
        }
    }

    @RequiresApi(34)
    public static ioa a(eri eri, wyl wyl, cba cba, float f) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(wyl, "inputTexture");
        Intrinsics.checkNotNullParameter(cba, "inputGainTexture");
        pkd pkd = pkd.f;
        eri.i(pkd);
        gsi.d.getClass();
        seb.a aVar = seb.d;
        eri.n(aVar.a(pkd, "deviceHdrSdrRatio"), Float.valueOf(f));
        eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), wyl);
        eri.n(aVar.a(pkd, "gainmapTexture"), cba);
        ((s3n) gsi.b.b(s3n.class)).f(eri, null);
        Object d = eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
        Intrinsics.checkNotNull(d);
        return (ioa) d;
    }

    public static eri b() {
        wjd<eri> wjd = eri.c;
        eri a2 = eri.b.a();
        a2.n(seb.d.a(pkd.d, "texturePool"), new f7j(a2, SetsKt.emptySet()));
        return a2;
    }

    public static void c(eri eri) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        ((f7j) eri.m(seb.d.a(pkd.d, "texturePool"))).a();
    }

    public static void d(eri eri) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        c(eri);
        gsi.d.getClass();
        gsi.b.a();
        GlCanvas.a aVar = GlCanvas.f13983a;
        kg8.b("GlCanvas", 3, "clean: is called.");
        GlCanvas.a aVar2 = GlCanvas.f13983a;
        neb<hz2, GlCanvas<?>> neb = aVar2.get();
        Intrinsics.checkNotNull(neb);
        neb.a();
        aVar2.remove();
        o69.a aVar3 = o69.e;
        o69.c.b();
        ig2.a aVar4 = ig2.e;
        ig2.c.a();
        fgi.a aVar5 = fgi.m;
        fgi.b.a();
    }

    public static ri8 e(si8 si8) {
        int i;
        Intrinsics.checkNotNullParameter(si8, "<this>");
        int textureId = si8.getTextureId();
        int i2 = si8.k;
        int i3 = si8.j;
        TexConfig texConfig = si8.i;
        Intrinsics.checkNotNullParameter(texConfig, "<this>");
        if (texConfig == TexConfig.ALPHA_8) {
            i = 33321;
        } else if (texConfig == TexConfig.ARGB_8888) {
            i = 6408;
        } else if (texConfig == TexConfig.RGBA_F16) {
            i = 34842;
        } else if (texConfig == TexConfig.RGB_32F) {
            i = 34837;
        } else if (texConfig == TexConfig.RGBA_1010102) {
            i = 32857;
        } else {
            i = -1;
        }
        return new ri8(textureId, i2, i3, i, si8.getBuffer(), new UHdrMetadataPack(com.oplus.gallery.addon.graphics.a.f13293a));
    }

    public static i89 f(ioa ioa) {
        int i;
        Intrinsics.checkNotNullParameter(ioa, "<this>");
        int textureId = ioa.getTextureId();
        int width = ioa.getWidth();
        int height = ioa.getHeight();
        TexConfig texConfig = ioa.getTexConfig();
        Intrinsics.checkNotNullParameter(texConfig, "<this>");
        if (texConfig == TexConfig.ALPHA_8) {
            i = 33321;
        } else if (texConfig == TexConfig.ARGB_8888) {
            i = 6408;
        } else if (texConfig == TexConfig.RGBA_F16) {
            i = 34842;
        } else if (texConfig == TexConfig.RGB_32F) {
            i = 34837;
        } else if (texConfig == TexConfig.RGBA_1010102) {
            i = 32857;
        } else {
            i = -1;
        }
        return new i89(textureId, width, height, i, ioa.getBuffer());
    }

    public static ioa g(eri eri, ioa ioa, ColorSpace colorSpace, ioa ioa2) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(ioa, "inputTexture");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        pkd pkd = pkd.f;
        eri.i(pkd);
        gsi.d.getClass();
        seb.a aVar = seb.d;
        eri.n(aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE), ioa);
        eri.n(aVar.a(pkd, "colorspace"), colorSpace);
        eri.n(aVar.a(pkd, "outputTexture"), ioa2);
        ((qu8) gsi.b.b(qu8.class)).f(eri, null);
        Object d = eri.d(aVar.a(pkd, "outputTexture"), aVar.a(pkd, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE));
        Intrinsics.checkNotNull(d);
        return (ioa) d;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r0v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @RequiresApi(34)
    public static Bitmap h(HdrTransformData hdrTransformData, Bitmap bitmap) {
        Bitmap bitmap2;
        Bitmap bitmap3;
        Intrinsics.checkNotNullParameter(hdrTransformData, "data");
        Intrinsics.checkNotNullParameter(bitmap, "inputBitmap");
        zp1 a2 = com.oplus.gallery.foundation.hdrtransform.a.a(HdrTransformType.CPU);
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888, true, yk4.c());
        createBitmap.setGainmap(new Gainmap(Bitmap.createBitmap(bitmap.getWidth() / 2, bitmap.getHeight() / 2, Bitmap.Config.ARGB_8888)));
        try {
            Result.Companion companion = Result.Companion;
            a2.a(new l1b(hdrTransformData.getTmcMode(), hdrTransformData.getCameraMode(), hdrTransformData.getGammaEnable(), hdrTransformData.getLutEnable(), hdrTransformData.getSharpenEnable(), hdrTransformData.getLightUpEnable()));
            if (!a2.b(new rqm(new wpm(bitmap, createBitmap), hdrTransformData.getCameraMode(), hdrTransformData.getLuxIndex(), hdrTransformData.getFaceLumaRatio(), hdrTransformData.getFaceNum(), hdrTransformData.getZoomFactor(), hdrTransformData.getHlgDstGammaTable(), hdrTransformData.getSrgbDstGammaTable(), Integer.valueOf(hdrTransformData.getSharpenRadius()), Float.valueOf(hdrTransformData.getSharpenSigma()), hdrTransformData.getCcmData(), hdrTransformData.getImageCoeff()))) {
                bitmap3 = null;
                kg8.s("RenderHelper", 3, null, a.INSTANCE, 4);
            } else {
                bitmap3 = createBitmap;
            }
            bitmap2 = Result.m99constructorimpl(bitmap3);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            bitmap2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(bitmap2);
        if (r3 == null) {
            createBitmap = bitmap2;
        } else {
            kg8.m("RenderHelper", 3, r3, b.INSTANCE);
        }
        Bitmap bitmap4 = createBitmap;
        a2.destroy();
        return bitmap4;
    }

    @RequiresApi(34)
    public static Pair i(eri eri, HdrTransformData hdrTransformData, ifi ifi) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(hdrTransformData, "data");
        Intrinsics.checkNotNullParameter(ifi, "inputTexture");
        zp1 a2 = com.oplus.gallery.foundation.hdrtransform.a.a(HdrTransformType.GPU);
        a2.a(new l1b(hdrTransformData.getTmcMode(), hdrTransformData.getCameraMode(), hdrTransformData.getGammaEnable(), hdrTransformData.getLutEnable(), hdrTransformData.getSharpenEnable(), hdrTransformData.getLightUpEnable()));
        ifi ifi2 = new ifi(ifi.k, ifi.j, yk4.c(), (TexConfig) null, 0, 56);
        iri.a(eri, ifi2);
        ifi2.load();
        si8 si8 = new si8(ifi.k / 2, ifi.j / 2);
        iri.a(eri, si8);
        si8.load();
        i89 f = f(ifi);
        i89 f2 = f(ifi2);
        ri8 e = e(si8);
        if (!a2.b(new rqm(new hqm(f, f2, e), hdrTransformData.getCameraMode(), hdrTransformData.getLuxIndex(), hdrTransformData.getFaceLumaRatio(), hdrTransformData.getFaceNum(), hdrTransformData.getZoomFactor(), hdrTransformData.getHlgDstGammaTable(), hdrTransformData.getSrgbDstGammaTable(), Integer.valueOf(hdrTransformData.getSharpenRadius()), Float.valueOf(hdrTransformData.getSharpenSigma()), hdrTransformData.getCcmData(), hdrTransformData.getImageCoeff()))) {
            kg8.s("RenderHelper", 3, null, kri.INSTANCE, 4);
            return null;
        }
        IHdrMetadataPack iHdrMetadataPack = e.f;
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "<set-?>");
        si8.q = iHdrMetadataPack;
        return TuplesKt.to(ifi2, si8);
    }
}
