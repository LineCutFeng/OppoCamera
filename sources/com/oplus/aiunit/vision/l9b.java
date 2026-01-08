package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.e3a;
import com.oplus.gallery.framework.abilities.editing.bootstrap.InputSourceType;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.videoeditor.requestconverter.BuildConfig;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;

/* compiled from: IpuBeautyAlgoBootstrapConfig.kt */
/* loaded from: classes10.dex */
public final class l9b implements e3a {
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
        boolean e = bq4.e("feature_is_support_ipu_beauty", false, 4);
        AvEffect.o oVar = AvEffect.o.f14117a;
        if (e) {
            str = "ipu_beauty_plugin";
        } else {
            str = "beauty_plugin";
        }
        InputSourceType inputSourceType = InputSourceType.GPU;
        if (e) {
            str2 = "ipu";
        } else {
            str2 = "";
        }
        if (e) {
            str3 = "com.oplus.tbluniformeditor.plugins.ipubeauty.provider.IpuBeautyPluginMetaProvider";
        } else {
            str3 = "com.oplus.tbluniformeditor.plugins.beauty.provider.BeautyPluginMetaProvider";
        }
        return MapsKt.mapOf(TuplesKt.to(oVar, e3a.a.b(this, BuildConfig.FLAVOR, str, inputSourceType, str2, str3, false, 64)));
    }
}
