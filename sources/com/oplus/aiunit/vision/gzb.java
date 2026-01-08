package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.LocaleList;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LocationUtils.java */
/* loaded from: classes11.dex */
public final class gzb {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicBoolean f4865a = new AtomicBoolean(false);
    public static final gho b = new gho();
    public static final Gson c = new Gson();
    public static final ArrayList<a> d = new ArrayList<>();
    public static boolean e = false;
    public static boolean f = false;
    public static boolean g = false;

    /* compiled from: LocationUtils.java */
    /* loaded from: classes11.dex */
    public static class a {
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(@androidx.annotation.NonNull android.content.Context r6, @androidx.annotation.NonNull java.lang.String r7) {
        /*
            java.lang.String r0 = "getAssertData, close stream failed!"
            java.lang.String r1 = "LocationUtils"
            r2 = 0
            android.content.res.AssetManager r6 = r6.getAssets()     // Catch: IOException -> 0x0035, all -> 0x0033
            java.io.InputStream r6 = r6.open(r7)     // Catch: IOException -> 0x0035, all -> 0x0033
            int r3 = r6.available()     // Catch: IOException -> 0x0031, all -> 0x002e
            byte[] r3 = new byte[r3]     // Catch: IOException -> 0x0031, all -> 0x002e
            int r4 = r6.read(r3)     // Catch: IOException -> 0x0031, all -> 0x002e
            com.oplus.aiunit.vision.fzb r5 = new com.oplus.aiunit.vision.fzb     // Catch: IOException -> 0x0031, all -> 0x002e
            r5.<init>(r7, r4)     // Catch: IOException -> 0x0031, all -> 0x002e
            com.oplus.aiunit.vision.m0c.b(r1, r5)     // Catch: IOException -> 0x0031, all -> 0x002e
            java.lang.String r7 = new java.lang.String     // Catch: IOException -> 0x0031, all -> 0x002e
            java.nio.charset.Charset r4 = java.nio.charset.StandardCharsets.UTF_8     // Catch: IOException -> 0x0031, all -> 0x002e
            r7.<init>(r3, r4)     // Catch: IOException -> 0x0031, all -> 0x002e
            r6.close()     // Catch: IOException -> 0x002a
            goto L_0x002d
        L_0x002a:
            com.oplus.aiunit.vision.m0c.c(r1, r0)
        L_0x002d:
            return r7
        L_0x002e:
            r7 = move-exception
            r2 = r6
            goto L_0x0047
        L_0x0031:
            r7 = move-exception
            goto L_0x0038
        L_0x0033:
            r6 = move-exception
            goto L_0x0048
        L_0x0035:
            r6 = move-exception
            r7 = r6
            r6 = r2
        L_0x0038:
            java.lang.String r3 = "some thing has error!"
            com.oplus.aiunit.vision.m0c.d(r1, r3, r7)     // Catch: all -> 0x002e
            if (r6 == 0) goto L_0x0046
            r6.close()     // Catch: IOException -> 0x0043
            goto L_0x0046
        L_0x0043:
            com.oplus.aiunit.vision.m0c.c(r1, r0)
        L_0x0046:
            return r2
        L_0x0047:
            r6 = r7
        L_0x0048:
            if (r2 == 0) goto L_0x0051
            r2.close()     // Catch: IOException -> 0x004e
            goto L_0x0051
        L_0x004e:
            com.oplus.aiunit.vision.m0c.c(r1, r0)
        L_0x0051:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.gzb.a(android.content.Context, java.lang.String):java.lang.String");
    }

    public static boolean b(Context context) {
        Locale locale;
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        if (locales == null || locales.isEmpty() || (locale = locales.get(0)) == null || (!"zh".equalsIgnoreCase(locale.getLanguage()) && !"cn".equalsIgnoreCase(locale.getCountry()))) {
            return false;
        }
        return true;
    }

    public static boolean c(ix2 ix2) {
        boolean z;
        String str = ix2.f;
        yl4 yl4 = (yl4) b.b;
        if (yl4 == null) {
            return false;
        }
        List<String> f2 = yl4.f();
        if (f2 == null || f2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !TextUtils.isEmpty(str)) {
            for (String str2 : f2) {
                if (str.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void d(Context context) {
        m0c.f("LocationUtils", new ezb());
        String a2 = a(context, "sensor_area.json");
        String a3 = a(context, "sensor_area_replace.json");
        String a4 = a(context, "common_area.json");
        f(a2);
        boolean isEmpty = TextUtils.isEmpty(a3);
        Gson gson = c;
        gho gho = b;
        if (!isEmpty) {
            try {
                gho.d = (iyj) gson.fromJson(a3, (Class<Object>) iyj.class);
            } catch (Exception e2) {
                m0c.d("LocationUtils", "updateSensorAreaReplaceFromJson", e2);
            }
        }
        if (!TextUtils.isEmpty(a4)) {
            try {
                gho.b = (yl4) gson.fromJson(a4, (Class<Object>) yl4.class);
            } catch (Exception e3) {
                m0c.d("LocationUtils", "updateCommonAreaFromJson", e3);
            }
        }
        m0c.f("LocationUtils", new ri4(1));
    }

    public static void e(Context context) {
        AtomicBoolean atomicBoolean = f4865a;
        try {
            m0c.f("LocationUtils", new bzb(0));
            if (!atomicBoolean.getAndSet(false)) {
                d(context);
            }
            atomicBoolean.set(true);
            m0c.f("LocationUtils", new czb(0));
        } catch (Exception e2) {
            atomicBoolean.set(false);
            m0c.d("LocationUtils", "some thing has error!", e2);
        }
    }

    public static void f(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                b.c = (hyj) c.fromJson(str, (Class<Object>) hyj.class);
            } catch (Exception e2) {
                m0c.d("LocationUtils", "updateSensorAreaConfigFromJson", e2);
            }
        }
    }
}
