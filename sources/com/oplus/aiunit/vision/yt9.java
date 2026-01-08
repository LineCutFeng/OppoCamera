package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.hdrtransform.HdrTransformType;
import com.oplus.gallery.foundation.hdrtransform.a;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: HdrVideoOliveSdkTransformGLProcessor.kt */
@SourceDebugExtension({"SMAP\nHdrVideoOliveSdkTransformGLProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HdrVideoOliveSdkTransformGLProcessor.kt\ncom/oplus/gallery/business/contentloading/loader/effect/HdrVideoOliveSdkTransformGLProcessor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,131:1\n1#2:132\n*E\n"})
/* loaded from: classes8.dex */
public final class yt9 extends aq1 {
    public final tpm f;
    public final String g = "HdrVideoOliveSdkTransformGLProcessor";
    public final zp1 h = a.a(HdrTransformType.GPU);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yt9(boolean z, HdrTransformData hdrTransformData, tpm tpm) {
        super(z, hdrTransformData, tpm);
        Intrinsics.checkNotNullParameter(tpm, "transformConfig");
        this.f = tpm;
    }

    @Override // com.oplus.aiunit.vision.aq1
    @RequiresApi(34)
    public final void b(eri eri, hnn hnn, hnn hnn2, ColorSpace colorSpace, HdrTransformData hdrTransformData) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(hnn, "inputTexture");
        Intrinsics.checkNotNullParameter(hnn2, "outputTexture");
        Intrinsics.checkNotNullParameter(colorSpace, "outputColorSpace");
        Intrinsics.checkNotNullParameter(hdrTransformData, "data");
        wyl wyl = hnn.f5151a;
        int i = wyl.k;
        int i2 = wyl.j;
        ColorSpace.Rgb e = yk4.e();
        Intrinsics.checkNotNull(e);
        ifi ifi = new ifi(i, i2, (ColorSpace) e, TexConfig.RGBA_F16, 0, 48);
        iri.a(eri, ifi);
        ifi.load();
        lri lri = lri.f6888a;
        ColorSpace.Rgb e2 = yk4.e();
        Intrinsics.checkNotNull(e2);
        lri.getClass();
        lri.g(eri, hnn, e2, ifi);
        wyl wyl2 = hnn2.f5151a;
        ifi ifi2 = new ifi(wyl2.k, wyl2.j, yk4.c(), (TexConfig) null, 0, 56);
        iri.a(eri, ifi2);
        ifi2.load();
        si8 si8 = new si8(wyl2.k / 2, wyl2.j / 2);
        iri.a(eri, si8);
        si8.load();
        i89 f = lri.f(ifi);
        i89 f2 = lri.f(ifi2);
        ri8 e3 = lri.e(si8);
        this.h.b(new rqm(new hqm(f, f2, e3), hdrTransformData.getCameraMode(), hdrTransformData.getLuxIndex(), hdrTransformData.getFaceLumaRatio(), hdrTransformData.getFaceNum(), hdrTransformData.getZoomFactor(), hdrTransformData.getHlgDstGammaTable(), hdrTransformData.getSrgbDstGammaTable(), Integer.valueOf(hdrTransformData.getSharpenRadius()), Float.valueOf(hdrTransformData.getSharpenSigma()), hdrTransformData.getCcmData(), hdrTransformData.getImageCoeff()));
        IHdrMetadataPack iHdrMetadataPack = e3.f;
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "<set-?>");
        si8.q = iHdrMetadataPack;
        lri.g(eri, lri.a(eri, ifi2, si8, this.f.f10465a.invoke().floatValue()), colorSpace, hnn2);
        GlUtil.a();
    }

    @Override // com.oplus.aiunit.vision.aq1
    public final String c() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.aq1
    public final void d(HdrTransformData hdrTransformData) {
        Intrinsics.checkNotNullParameter(hdrTransformData, "data");
        Intrinsics.checkNotNullParameter(hdrTransformData, "data");
        this.h.a(new l1b(0, hdrTransformData.getCameraMode(), hdrTransformData.getGammaEnable(), hdrTransformData.getLutEnable(), hdrTransformData.getSharpenEnable(), false));
    }

    @Override // com.oplus.aiunit.vision.aq1, com.oplus.tblplayer.processor.GlProcessorEffect.Processor
    public final void release() {
        this.h.destroy();
        super.release();
    }
}
