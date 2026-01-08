package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.rhe;
import com.oplus.aiunit.vision.v8l;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpHeader.kt */
/* loaded from: classes9.dex */
public final class f1a {
    @JvmStatic
    public static final LinkedHashMap a(boolean z) {
        String str;
        String str2;
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e7c.e(linkedHashMap, RequestData.TYPE_MODEL, wre.f11825a);
        e7c.e(linkedHashMap, "otaVersion", wre.b);
        e7c.e(linkedHashMap, "romVersion", wre.c);
        e7c.e(linkedHashMap, "oplusOSVersion", wre.d);
        e7c.e(linkedHashMap, "androidVersion", wre.e);
        e7c.e(linkedHashMap, "operator", wre.f);
        e7c.e(linkedHashMap, "trackRegion", wre.g);
        e7c.e(linkedHashMap, "uRegion", wre.h);
        linkedHashMap.put("uLang", Locale.getDefault().toString());
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        linkedHashMap.put(RequestParamConstant.PARAM_KEY_APP_VERSION, m51.d(context));
        Lazy<v8l> lazy = v8l.i;
        linkedHashMap.put(RequestData.TYPE_OPEN_ID, (String) v8l.b.a().h.getValue());
        linkedHashMap.put("duId", v8l.b.a().e);
        String valueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
        linkedHashMap.put("ts", valueOf);
        String[] strArr = new String[3];
        strArr[0] = (String) v8l.b.a().h.getValue();
        strArr[1] = valueOf;
        boolean z2 = rhe.f9484a;
        rhe.a.f9485a.getClass();
        if (rhe.f9484a || rhe.b) {
            str = (String) voe.d(zt4.f13129a.getPackageName(), "com.oplus.gallery.testServerKey");
        } else {
            str = (String) voe.d(zt4.f13129a.getPackageName(), "com.oplus.gallery.serverKey");
        }
        strArr[2] = str;
        byte[] bArr = new byte[0];
        for (int i = 0; i < 3; i++) {
            String str4 = strArr[i];
            if (str4 != null && str4.length() > 0) {
                byte[] bytes = str4.getBytes(Charset.defaultCharset());
                byte[] bArr2 = new byte[bArr.length + bytes.length];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                System.arraycopy(bytes, 0, bArr2, bArr.length, bytes.length);
                bArr = bArr2;
            }
        }
        if (bArr.length > 0) {
            str2 = f87.d(bArr);
        } else {
            str2 = "";
        }
        Intrinsics.checkNotNullExpressionValue(str2, "encryptMD5ToString(...)");
        String lowerCase = str2.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        linkedHashMap.put(BuildHeader.SIGN, lowerCase);
        nxh.d("rom_version");
        nxh.d("os_version");
        nxh.d("app_version");
        nxh.d("language_and_regional_settings");
        nxh.d("duid");
        nxh.d("operator_information");
        String str5 = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str5, "BRAND");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase2 = str5.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase2, "oneplus")) {
            str3 = "2106";
        } else if (Intrinsics.areEqual(lowerCase2, "realme")) {
            str3 = "4101";
        } else {
            str3 = "2101";
        }
        linkedHashMap.put("channel", str3);
        Context context3 = zt4.f13129a;
        if (context3 != null) {
            context2 = context3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        String valueOf2 = String.valueOf(m51.b(context2));
        if (z && valueOf2.length() > 8) {
            valueOf2 = valueOf2.substring(0, 8);
            Intrinsics.checkNotNullExpressionValue(valueOf2, "substring(...)");
        }
        e7c.e(linkedHashMap, "appVersionCode", valueOf2);
        return linkedHashMap;
    }
}
