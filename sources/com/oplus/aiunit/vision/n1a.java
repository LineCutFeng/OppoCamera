package com.oplus.aiunit.vision;

import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;

/* compiled from: HttpUrlParse.kt */
/* loaded from: classes6.dex */
public final class n1a implements cpa {
    @Override // com.oplus.aiunit.vision.cpa
    public final i8n a(String str) {
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        try {
            HttpUrl build = new HttpUrl.Builder().parse$okhttp4_extension_release(null, str).build();
            return new i8n(build.scheme(), build.username(), build.password(), build.host(), build.port(), build.pathSegments(), build.query(), build.fragment(), build.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.cpa
    public final boolean b(String str) {
        Intrinsics.checkNotNullParameter(str, "host");
        return Util.canParseAsIpAddress(str);
    }
}
