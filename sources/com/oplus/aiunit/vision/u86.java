package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.e3a;
import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.tbluniformeditor.plugins.mosaic.Consts;
import com.oplus.tbluniformeditor.plugins.photoframe.Const;
import com.videoeditor.requestconverter.BuildConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditingAlgoBootstrapConfig.kt */
/* loaded from: classes10.dex */
public final class u86 extends vm1 {
    public static final Lazy<Boolean> b = LazyKt.lazy(a.INSTANCE);

    /* compiled from: EditingAlgoBootstrapConfig.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ipu_beauty", false, 4));
        }
    }

    @Override // com.oplus.aiunit.vision.vm1
    public final Map<AvEffect, String> e() {
        String str;
        Pair[] pairArr = new Pair[25];
        AvEffect.o oVar = AvEffect.o.f14117a;
        if (b.getValue().booleanValue()) {
            str = "ipu_beauty_plugin";
        } else {
            str = "beauty_plugin";
        }
        InputSourceType inputSourceType = InputSourceType.GPU;
        pairArr[0] = TuplesKt.to(oVar, e3a.a.b(this, BuildConfig.FLAVOR, str, inputSourceType, null, "com.oplus.tbluniformeditor.plugins.beauty.provider.BeautyPluginMetaProvider", false, 80));
        AvEffect.c0 c0Var = AvEffect.c0.f14097a;
        InputSourceType inputSourceType2 = InputSourceType.CPU;
        pairArr[1] = TuplesKt.to(c0Var, e3a.a.b(this, BuildConfig.FLAVOR, "portrait_blur_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.portraitblur.provider.PortraitBlurPluginMetaProvider", false, 80));
        pairArr[2] = TuplesKt.to(AvEffect.x.f14125a, e3a.a.b(this, BuildConfig.FLAVOR, Consts.PLUGIN_NAME, inputSourceType, null, "com.oplus.tbluniformeditor.plugins.mosaic.provider.MosaicPluginMetaProvider", false, 80));
        pairArr[3] = TuplesKt.to(AvEffect.j.f14110a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_repair_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.airepair.AIRepairPluginMetaProvider", false, 80));
        pairArr[4] = TuplesKt.to(AvEffect.k.f14112a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_edit_picture_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.airepair.AIEditPicturePluginMetaProvider", false, 80));
        pairArr[5] = TuplesKt.to(AvEffect.u.f14122a, e3a.a.b(this, BuildConfig.FLAVOR, "image_quality_enhance_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.imagequalityenhance.ImageQualityEnhancePluginMetaProvider", false, 80));
        pairArr[6] = TuplesKt.to(AvEffect.e.f14100a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_composition_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.aicomposition.AiCompositionPluginMetaProvider", false, 80));
        pairArr[7] = TuplesKt.to(AvEffect.l.f14114a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_watermark_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.aiwatermark.provider.AIWatermarkPluginMetaProvider", false, 80));
        pairArr[8] = TuplesKt.to(AvEffect.g.f14104a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_eliminate_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.aieliminate.provider.AIEliminatePluginMetaProvider", false, 80));
        pairArr[9] = TuplesKt.to(AvEffect.w.f14124a, e3a.a.b(this, BuildConfig.FLAVOR, "magic_eliminate_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.magiceliminate.provider.MagicEliminatePluginMetaProvider", false, 80));
        pairArr[10] = TuplesKt.to(AvEffect.p.f14118a, e3a.a.b(this, "meicam", "blur_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.blur.provider.BlurPluginMetaProvider", false, 80));
        pairArr[11] = TuplesKt.to(AvEffect.f0.f14103a, e3a.a.b(this, BuildConfig.FLAVOR, "texture_blend_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.textureblend.provider.TextureBlendPluginMetaProvider", false, 80));
        pairArr[12] = TuplesKt.to(AvEffect.a.f14092a, e3a.a.b(this, BuildConfig.FLAVOR, "texture_blend_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.textureblend.provider.TextureBlendPluginMetaProvider", false, 80));
        pairArr[13] = TuplesKt.to(AvEffect.i0.f14109a, e3a.a.b(this, BuildConfig.FLAVOR, "transform_cpu_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.transformcpu.TransformCpuPluginMetaProvider", false, 80));
        pairArr[14] = TuplesKt.to(AvEffect.s.f14120a, e3a.a.b(this, BuildConfig.FLAVOR, "texture_blend_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.textureblend.provider.TextureBlendPluginMetaProvider", false, 80));
        pairArr[15] = TuplesKt.to(AvEffect.q.f14119a, e3a.a.b(this, BuildConfig.FLAVOR, Const.PLUGIN_NAME, inputSourceType, null, "com.oplus.tbluniformeditor.plugins.photoframe.provider.PhotoframePluginMetaProvider", false, 80));
        pairArr[16] = TuplesKt.to(AvEffect.h0.f14107a, e3a.a.b(this, BuildConfig.FLAVOR, "texture_blend_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.textureblend.provider.TextureBlendPluginMetaProvider", false, 80));
        pairArr[17] = TuplesKt.to(AvEffect.g0.f14105a, e3a.a.b(this, BuildConfig.FLAVOR, "texture_blend_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.textureblend.provider.TextureBlendPluginMetaProvider", false, 80));
        pairArr[18] = TuplesKt.to(AvEffect.b0.f14095a, e3a.a.b(this, BuildConfig.FLAVOR, "texture_blend_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.textureblend.provider.TextureBlendPluginMetaProvider", false, 80));
        pairArr[19] = TuplesKt.to(AvEffect.m.f14115a, e3a.a.b(this, BuildConfig.FLAVOR, "aihd_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.aihd.provider.AihdPluginMetaProvider", false, 80));
        pairArr[20] = TuplesKt.to(AvEffect.d0.f14099a, e3a.a.b(this, BuildConfig.FLAVOR, "empty_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.empty.provider.EmptyPluginMetaProvider", false, 80));
        pairArr[21] = TuplesKt.to(AvEffect.h.f14106a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_graffiti_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.aigraffiti.provider.AIGraffitiPluginMetaProvider", false, 80));
        pairArr[22] = TuplesKt.to(AvEffect.d.f14098a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_best_take_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.aibesttake.provider.AIBestTakePluginMetaProvider", false, 80));
        pairArr[23] = TuplesKt.to(AvEffect.i.f14108a, e3a.a.b(this, BuildConfig.FLAVOR, "ai_lighting_plugin", inputSourceType2, null, "com.oplus.tbluniformeditor.plugins.ailighting.AiLightingPluginMetaProvider", false, 80));
        pairArr[24] = TuplesKt.to(AvEffect.e0.f14101a, e3a.a.b(this, BuildConfig.FLAVOR, "slowmotion_plugin", inputSourceType2, null, "com.oplus.gallery.plugins.slowmotion.provider.SlowMotionPluginMetaProvider", false, 80));
        return MapsKt.mapOf(pairArr);
    }
}
