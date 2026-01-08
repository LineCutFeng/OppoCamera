package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import android.opengl.GLES20;
import androidx.annotation.RequiresApi;
import com.meicam.sdk.NvsCustomVideoFx;
import com.oplus.aiunit.vision.gsi;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.hdrtransform.HdrTransformType;
import com.oplus.gallery.foundation.hdrtransform.a;
import com.oplus.gallery.foundation.opengl2.GlUtil;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OliveHdrVideoFx.kt */
@RequiresApi(34)
@SourceDebugExtension({"SMAP\nOliveHdrVideoFx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveHdrVideoFx.kt\ncom/oplus/gallery/abilities/transform/channel/livephoto/OliveHdrVideoFx\n+ 2 GlProgram.kt\ncom/oplus/gallery/foundation/opengl2/program/GlProgramKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,209:1\n520#2:210\n1#3:211\n*S KotlinDebug\n*F\n+ 1 OliveHdrVideoFx.kt\ncom/oplus/gallery/abilities/transform/channel/livephoto/OliveHdrVideoFx\n*L\n116#1:210\n*E\n"})
/* loaded from: classes6.dex */
public final class f0e implements NvsCustomVideoFx.RendererExt {

    /* renamed from: a  reason: collision with root package name */
    public final HdrTransformData f3912a;
    public final upm b;
    public final zp1 c = a.a(HdrTransformType.GPU);
    public final eri d = lri.b();

    public f0e(HdrTransformData hdrTransformData, upm upm) {
        Intrinsics.checkNotNullParameter(hdrTransformData, "data");
        Intrinsics.checkNotNullParameter(upm, "transformConfig");
        this.f3912a = hdrTransformData;
        this.b = upm;
        lri.f6888a.getClass();
    }

    public static hnn a(NvsCustomVideoFx.VideoFrame videoFrame, float f) {
        TexConfig texConfig;
        if (videoFrame.texFormat == 2) {
            texConfig = TexConfig.RGBA_F16;
        } else {
            texConfig = TexConfig.ARGB_8888;
        }
        hnn hnn = new hnn(new ara(videoFrame.texId, videoFrame.width, videoFrame.height, texConfig, yk4.j(), f, 64));
        hnn.load();
        return hnn;
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public final void onCleanup() {
        this.c.destroy();
        lri.f6888a.getClass();
        lri.d(this.d);
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.RendererExt
    public final NvsCustomVideoFx.FxRequirement onCollectionReq() {
        NvsCustomVideoFx.FxRequirement fxRequirement = new NvsCustomVideoFx.FxRequirement();
        upm upm = this.b;
        fxRequirement.needBuddyFrame = upm.c;
        fxRequirement.outputTextureIsSDR = upm.f10933a;
        return fxRequirement;
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public final void onInit() {
        HdrTransformData hdrTransformData = this.f3912a;
        this.c.a(new l1b(0, hdrTransformData.getCameraMode(), hdrTransformData.getGammaEnable(), hdrTransformData.getLutEnable(), hdrTransformData.getSharpenEnable(), false));
        onPreloadResources();
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public final void onPreloadResources() {
        gsi.d.getClass();
        gsi.b.b(s3n.class).e(null);
        gsi.b.b(qu8.class).e(null);
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public final void onRender(NvsCustomVideoFx.RenderContext renderContext) {
        Intrinsics.checkNotNullParameter(renderContext, "renderContext");
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        int i = iArr[0];
        lri.f6888a.getClass();
        eri eri = this.d;
        lri.c(eri);
        NvsCustomVideoFx.VideoFrame videoFrame = renderContext.outputVideoFrame;
        ifi ifi = new ifi(videoFrame.width, videoFrame.height, yk4.c(), (TexConfig) null, 0, 56);
        iri.a(eri, ifi);
        ifi.load();
        NvsCustomVideoFx.VideoFrame videoFrame2 = renderContext.outputVideoFrame;
        si8 si8 = new si8(videoFrame2.width / 2, videoFrame2.height / 2);
        iri.a(eri, si8);
        si8.load();
        NvsCustomVideoFx.VideoFrame videoFrame3 = renderContext.inputVideoFrame;
        Intrinsics.checkNotNullExpressionValue(videoFrame3, "inputVideoFrame");
        hnn a2 = a(videoFrame3, 4.9261084f);
        ColorSpace.Rgb e = yk4.e();
        Intrinsics.checkNotNull(e);
        i89 f = lri.f(lri.g(eri, a2, e, null));
        i89 f2 = lri.f(ifi);
        ri8 e2 = lri.e(si8);
        hqm hqm = new hqm(f, f2, e2);
        HdrTransformData hdrTransformData = this.f3912a;
        this.c.b(new rqm(hqm, hdrTransformData.getCameraMode(), hdrTransformData.getLuxIndex(), hdrTransformData.getFaceLumaRatio(), hdrTransformData.getFaceNum(), hdrTransformData.getZoomFactor(), hdrTransformData.getHlgDstGammaTable(), hdrTransformData.getSrgbDstGammaTable(), Integer.valueOf(hdrTransformData.getSharpenRadius()), Float.valueOf(hdrTransformData.getSharpenSigma()), hdrTransformData.getCcmData(), hdrTransformData.getImageCoeff()));
        IHdrMetadataPack iHdrMetadataPack = e2.f;
        Intrinsics.checkNotNullParameter(iHdrMetadataPack, "<set-?>");
        si8.q = iHdrMetadataPack;
        upm upm = this.b;
        ioa a3 = lri.a(eri, ifi, si8, upm.b.invoke().floatValue());
        NvsCustomVideoFx.VideoFrame videoFrame4 = renderContext.outputVideoFrame;
        Intrinsics.checkNotNullExpressionValue(videoFrame4, "outputVideoFrame");
        lri.g(eri, a3, yk4.j(), a(videoFrame4, upm.b.invoke().floatValue()));
        GLES20.glBindFramebuffer(36160, i);
        GlUtil.a();
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.RendererExt
    public final void onClearCacheResources() {
    }
}
