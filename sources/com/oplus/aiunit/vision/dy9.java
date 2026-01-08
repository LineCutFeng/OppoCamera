package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeyHttpDnskitHelper.kt */
/* loaded from: classes6.dex */
public final class dy9 implements xja {
    @Override // com.oplus.aiunit.vision.xja
    public final Map<String, String> a(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        return MapsKt.mapOf(TuplesKt.to("GSLB-OKHTTP", "dns/4.9.3.8.1"));
    }
}
