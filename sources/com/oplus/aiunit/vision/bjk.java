package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.android.providers.downloads.Downloads;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.v8l;
import com.oplus.aiunit.vision.y11;
import com.oplus.gallery.framework.abilities.ocloudsync.account.AccountManager;
import com.platform.usercenter.network.header.HeaderConstant;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedTabHttpHeaderUtils.kt */
/* loaded from: classes11.dex */
public final class bjk {
    @JvmStatic
    public static final void a(HashMap<String, String> hashMap) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(hashMap, Downloads.Impl.RequestHeaders.URI_SEGMENT);
        try {
            Result.Companion companion = Result.Companion;
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            String valueOf = String.valueOf(System.currentTimeMillis());
            String str2 = Locale.getDefault().getLanguage() + '_' + Locale.getDefault().getCountry();
            hashMap.put(HttpHeaders.CONTENT_TYPE, HeaderConstant.HEAD_V_APPLICATION_JSON);
            hashMap.put("OCLOUD-TOKEN", AccountManager.f14172a.c().a());
            hashMap.put("OCLOUD-TIMESTAMP", valueOf);
            hashMap.put("OCLOUD-LOCATION", str2);
            hashMap.put("OCLOUD-LANG", str2);
            hashMap.put("OCLOUD-VERSION", String.valueOf(m51.b(context)));
            String b = b();
            String str3 = "";
            if (b == null) {
                b = str3;
            }
            hashMap.put("OCLOUD-MODEL", b);
            String str4 = Build.BRAND;
            Intrinsics.checkNotNullExpressionValue(str4, "BRAND");
            hashMap.put("OCLOUD-BRAND", str4);
            hashMap.put("OCLOUD-BUILD-MODEL", ps7.c());
            hashMap.put("OCLOUD-COLOROS", ps7.b());
            hashMap.put("OCLOUD-GRAY", "201804");
            hashMap.put("OCLOUD-REGION-MARK", (String) eik.f3703a.getValue());
            String d = ps7.d();
            if (d == null) {
                d = str3;
            }
            hashMap.put("OCLOUD-REGION", d);
            String packageName = context.getPackageName();
            if (packageName != null) {
                Intrinsics.checkNotNull(packageName);
                str3 = packageName;
            }
            hashMap.put("OCLOUD-PACKAGE-NAME", str3);
            hashMap.put("OCLOUD-APP", String.valueOf(m51.b(context)));
            if (y11.i.a()) {
                str = "1";
            } else {
                str = "2";
            }
            hashMap.put("BRAND-SHOW-TYPE", str);
            hashMap.put("OCLOUD-IMEI", c());
            Lazy<v8l> lazy = v8l.i;
            hashMap.put("OCLOUD-DUID", v8l.b.a().e);
            hashMap.put("OCLOUD-OUID", v8l.b.a().g);
            hashMap.put("OCLOUD-SYSTEM-OS", "2");
            nxh.b(hashMap.get("OCLOUD-TOKEN"), v8l.b.a().f, v8l.b.a().g);
            String str5 = (String) ps7.d0.getValue();
            if (!TextUtils.isEmpty(str5)) {
                try {
                    String encode = URLEncoder.encode(str5, "UTF-8");
                    Intrinsics.checkNotNullExpressionValue(encode, "encode(...)");
                    hashMap.put("OCLOUD-OTA-VERSION", encode);
                } catch (UnsupportedEncodingException e) {
                    kg8.o("SharedTabHttpHeaderUtils", "addCommonHeader encode e = " + e.getMessage(), null);
                }
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            n4c.b(r9, new StringBuilder("addCommonHeader e = "), "SharedTabHttpHeaderUtils", null);
        }
    }

    @JvmStatic
    public static final String b() {
        String str = (String) ps7.Y.getValue();
        if (!TextUtils.isEmpty(str)) {
            try {
                str = URLEncoder.encode(str, "UTF-8");
            } catch (UnsupportedEncodingException e) {
                kg8.o("SharedTabHttpHeaderUtils", "getDeviceMarketNameByURLEncoder UnsupportedEncodingException e = " + e.getMessage(), null);
            }
        }
        if3.b("getDeviceMarketNameByURLEncoder marketName = ", str, "SharedTabHttpHeaderUtils", null);
        return str;
    }

    @JvmStatic
    public static final String c() {
        Lazy<v8l> lazy = v8l.i;
        if (TextUtils.isEmpty(v8l.b.a().f)) {
            return "";
        }
        return "OPENID-" + v8l.b.a().f + (Process.myUid() / 100000);
    }
}
