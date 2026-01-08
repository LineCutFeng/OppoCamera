package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;

/* compiled from: HeyCenterHelper.kt */
/* loaded from: classes6.dex */
public final class ux9 implements xja {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudConfigCtrl f11014a;

    public ux9(CloudConfigCtrl cloudConfigCtrl) {
        this.f11014a = cloudConfigCtrl;
    }

    @Override // com.oplus.aiunit.vision.xja
    public final Map<String, String> a(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        Pair<String, Integer> productVersion = this.f11014a.productVersion();
        String str2 = productVersion.getFirst() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + productVersion.getSecond().intValue();
        Pair[] pairArr = new Pair[2];
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to("TAP-APP-CONF-VER", str2);
        pairArr[1] = TuplesKt.to("GSLB-OKHTTP", Util.userAgent);
        return MapsKt.mapOf(pairArr);
    }
}
