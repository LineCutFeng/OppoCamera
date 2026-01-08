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

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class je1 implements e3a {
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
        return MapsKt.mapOf(TuplesKt.to(AvEffect.c.f14096a, e3a.a.b(this, BuildConfig.FLAVOR, "adjustment_plugin", InputSourceType.GPU, null, "com.oplus.tbluniformeditor.plugins.adjustment.provider.AdjustmentPluginMetaProvider", false, 80)));
    }
}
