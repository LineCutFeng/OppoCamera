package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.platform.account.net.exception.ReflectException;
import com.platform.usercenter.tools.device.UCDeviceInfoUtil;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.util.Locale;

/* compiled from: UCDeviceInfoUtil.java */
/* loaded from: classes4.dex */
public final class o2n {

    /* renamed from: a  reason: collision with root package name */
    public static String f7878a;

    public static String a() {
        String str;
        if (lbd.e() >= 22) {
            String str2 = s2n.f9740a;
            str = epl.a(e7j.h("xmz{a{|&{q{&gxd}{&zmoagf"), "");
        } else {
            String str3 = s2n.f9740a;
            str = epl.a(e7j.h("xmz{a{|&{q{&gxxg&zmoagf"), "CN");
        }
        if (AreaHostServiceKt.OC.equalsIgnoreCase(str)) {
            return "CN";
        }
        return str;
    }

    public static String b(Context context) {
        if (!TextUtils.isEmpty(f7878a)) {
            return f7878a;
        }
        try {
            try {
                String str = (String) new tmi(Class.forName(s2n.f9740a)).a(context).f10421a;
                if (!TextUtils.isEmpty(str) && str.length() >= 100) {
                    str = TextUtils.substring(str, 0, 99);
                }
                f7878a = str;
                return str;
            } catch (Exception e) {
                throw new ReflectException(e);
            }
        } catch (Exception e2) {
            jn3.a("UCDeviceInfoUtil", e2.toString());
            return "";
        }
    }

    public static String c() {
        String str;
        if (r2n.f9257a) {
            str = "en-US";
        } else {
            str = "zh-CN";
        }
        if (lbd.e() >= 24) {
            Context context = m21.f7015a;
            if (context != null) {
                try {
                    int identifier = context.getResources().getIdentifier("language_values_exam", "string", "oplus");
                    if (identifier != -1) {
                        str = m21.f7015a.getResources().getString(identifier);
                    }
                } catch (Exception e) {
                    jn3.a("UCDeviceInfoUtil", e.toString());
                }
            } else {
                throw new NullPointerException(UCDeviceInfoUtil.CONTEXT_IS_NULL);
            }
        } else {
            String languageTag = Locale.getDefault().toLanguageTag();
            if ("id-ID".equalsIgnoreCase(languageTag)) {
                str = "in-ID";
            } else {
                Locale forLanguageTag = Locale.forLanguageTag(languageTag);
                str = forLanguageTag.getLanguage() + "-" + forLanguageTag.getCountry();
            }
        }
        jn3.a("UCDeviceInfoUtil", "languageTag:" + str);
        return str;
    }

    public static String d() {
        String str;
        String str2 = s2n.f9740a;
        if (lbd.e() >= 24) {
            str = s2n.d;
        } else {
            str = s2n.c;
        }
        String a2 = epl.a(str, "CN");
        if (TextUtils.isEmpty(a2)) {
            a2 = epl.a(e7j.h("zg&gxxg&in|mz{idm&zmoagf"), "CN");
            if (AreaHostServiceKt.OC.equalsIgnoreCase(a2)) {
                return "CN";
            }
        } else if (AreaHostServiceKt.OC.equalsIgnoreCase(a2)) {
            return "CN";
        }
        return a2;
    }

    public static String e(String str) {
        if (str == null) {
            return "0";
        }
        String replace = str.replace("\n", "");
        int length = replace.length();
        for (int i = 0; i < length; i++) {
            char charAt = replace.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                try {
                    return URLEncoder.encode(replace, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    jn3.a("UCDeviceInfoUtil", e.toString());
                }
            }
        }
        return replace;
    }

    public static boolean f(Context context) {
        String d = bse.d("gfmxd}{");
        PackageManager packageManager = context.getPackageManager();
        String str = s2n.f9740a;
        if (!packageManager.hasSystemFeature(bse.d("kge&gfmxd}{&egjadmx`gfm"))) {
            String str2 = Build.BRAND;
            if (!d.equalsIgnoreCase(str2) && !"Kepler".equalsIgnoreCase(str2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean g(String str) {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Method method = cls.getMethod("getInstance", new Class[0]);
            method.setAccessible(true);
            Object invoke = method.invoke(cls, new Object[0]);
            Method method2 = cls.getMethod("hasFeature", String.class);
            method2.setAccessible(true);
            return ((Boolean) method2.invoke(cls.cast(invoke), str)).booleanValue();
        } catch (Exception e) {
            jn3.a("UCDeviceInfoUtil", e.toString());
            return false;
        }
    }
}
