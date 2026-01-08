package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.e3a;
import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.videoeditor.requestconverter.BuildConfig;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;

/* compiled from: BaseAlgoBootstrapConfig.kt */
/* loaded from: classes10.dex */
public class vm1 implements e3a {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f11322a = bq4.e("feature_is_support_ipu_filter", false, 4);

    @Override // com.oplus.aiunit.vision.e3a
    public final Set<AvEffect> a() {
        return SetsKt.emptySet();
    }

    @Override // com.oplus.aiunit.vision.e3a
    public final String b(String str, String str2, InputSourceType inputSourceType, String str3, String str4, boolean z) {
        return e3a.a.a(str, str2, inputSourceType, str3, str4, z);
    }

    @Override // com.oplus.aiunit.vision.e3a
    public final Map<AvEffect, String> c() {
        return MapsKt.emptyMap();
    }

    @Override // com.oplus.aiunit.vision.e3a
    public final Map<AvEffect, String> d() {
        String str;
        String str2;
        String str3;
        Pair[] pairArr = new Pair[6];
        AvEffect.j0 j0Var = AvEffect.j0.f14111a;
        InputSourceType inputSourceType = InputSourceType.GPU;
        pairArr[0] = TuplesKt.to(j0Var, e3a.a.b(this, BuildConfig.FLAVOR, "transform_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.transform.provider.TransformPluginMetaProvider", false, 80));
        pairArr[1] = TuplesKt.to(AvEffect.c.f14096a, e3a.a.b(this, BuildConfig.FLAVOR, "adjustment_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.adjustment.provider.AdjustmentPluginMetaProvider", true, 16));
        AvEffect.t tVar = AvEffect.t.f14121a;
        boolean z = f11322a;
        if (z) {
            str = "ipu_filter_plugin";
        } else {
            str = "filter_plugin";
        }
        if (z) {
            str2 = "ipu";
        } else {
            str2 = "";
        }
        if (z) {
            str3 = "com.oplus.tbluniformeditor.plugins.ipufilter.provider.IpuFilterPluginMetaProvider";
        } else {
            str3 = "com.oplus.tbluniformeditor.plugins.filter.provider.FilterPluginMetaProvider";
        }
        pairArr[2] = TuplesKt.to(tVar, e3a.a.a("meicam", str, inputSourceType, str2, str3, true));
        pairArr[3] = TuplesKt.to(AvEffect.k0.f14113a, e3a.a.b(this, BuildConfig.FLAVOR, "watermark_plugin", InputSourceType.CPU, null, "com.oplus.tbluniformeditor.plugins.watermark.provider.WatermarkPluginMetaProvider", false, 80));
        pairArr[4] = TuplesKt.to(AvEffect.z.f14127a, e3a.a.b(this, BuildConfig.FLAVOR, "image_replace_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.textureblend.provider.TextureBlendPluginMetaProvider", false, 80));
        pairArr[5] = TuplesKt.to(AvEffect.v.f14123a, e3a.a.b(this, BuildConfig.FLAVOR, "image_replace_plugin", inputSourceType, null, "com.oplus.tbluniformeditor.plugins.imagereplace.provider.ImageReplacePluginMetaProvider", false, 80));
        return MapsKt.plus(MapsKt.mapOf(pairArr), e());
    }

    public Map<AvEffect, String> e() {
        return MapsKt.emptyMap();
    }
}
