package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Base64;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.heytap.httpdns.env.HttpDnsConfig;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: HttpDnsCore.kt */
/* loaded from: classes6.dex */
public final class p0a implements xja {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s0a f8299a;

    public p0a(s0a s0a) {
        this.f8299a = s0a;
    }

    @Override // com.oplus.aiunit.vision.xja
    public final Map<String, String> a(String str) {
        boolean z;
        String str2;
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        s0a s0a = this.f8299a;
        s0a.getClass();
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        Uri parse = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(parse, "uri");
        String host = parse.getHost();
        if (host == null || host.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        wh5 wh5 = s0a.c;
        if (!wh5.e.getBoolean("gslb_force_local_dns_" + host, false)) {
            linkedHashMap.put("TAP-SET", "");
            Intrinsics.checkNotNullParameter(host, "host");
            cp5 cp5 = s0a.b;
            if (cp5 != null) {
                Intrinsics.checkNotNullParameter(host, "host");
                str2 = cp5.f2935a.b(host);
            } else {
                str2 = null;
            }
            if (str2 != null && (true ^ Intrinsics.areEqual(str2, "special-null-set"))) {
                linkedHashMap.put("TAP-SET", str2);
            }
        }
        eg9 eg9 = (eg9) s0a.e.getValue();
        eg9.getClass();
        Intrinsics.checkNotNullParameter(host, "host");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("TAP-GSLB", "");
        StringBuilder sb = new StringBuilder();
        sb.append(eg9.b(host));
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        SharedPreferences sharedPreferences = eg9.d;
        sb.append(sharedPreferences.getLong("gslb_cmd_ver_global", 0));
        linkedHashMap2.put("TAP-GSLB", sb.toString());
        if (sharedPreferences.getBoolean("gslb_force_local_dns_".concat(host), false)) {
            linkedHashMap2.put("LOCAL-DNS", "1");
        }
        linkedHashMap.putAll(linkedHashMap2);
        StringBuilder sb2 = new StringBuilder("1\u0001");
        l8a l8a = wh5.f;
        sb2.append(l8a.d());
        sb2.append("\u0001");
        HttpDnsConfig httpDnsConfig = s0a.g;
        sb2.append(httpDnsConfig.getAppVersion());
        sb2.append("\u0001");
        sb2.append(l8a.a());
        sb2.append("\u0001");
        sb2.append(l8a.b());
        sb2.append("\u0001");
        sb2.append(httpDnsConfig.getRegion());
        sb2.append("\u0001");
        sb2.append(httpDnsConfig.aug());
        String sb3 = sb2.toString();
        Charset charset = Charsets.UTF_8;
        if (sb3 != null) {
            byte[] bytes = sb3.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            byte[] encode = Base64.encode(bytes, 2);
            Intrinsics.checkNotNullExpressionValue(encode, "Base64.encode(routeData.…EFAULT or Base64.NO_WRAP)");
            linkedHashMap.put("Route-Data", new String(encode, charset));
            return linkedHashMap;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }
}
