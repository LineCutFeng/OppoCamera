package com.platform.account.net;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.jn3;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.m21;
import com.oplus.aiunit.vision.w65;
import com.oplus.aiunit.vision.yz9;
import com.platform.account.net.netrequest.bean.DynamicHostResponse;

/* compiled from: HostConfigManager.java */
/* loaded from: classes4.dex */
public final class a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.Map] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0047 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.yz9 a(com.platform.account.net.netrequest.bean.DynamicHostResponse r10, long r11) {
        /*
            java.lang.String r0 = r10.getCountryDomainMapping()
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap
            r1.<init>()
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r3 = "HostConfigManager"
            if (r2 != 0) goto L_0x002f
            com.google.gson.Gson r2 = new com.google.gson.Gson     // Catch: Exception -> 0x0027
            r2.<init>()     // Catch: Exception -> 0x0027
            com.platform.account.net.HostConfigManager$2 r4 = new com.platform.account.net.HostConfigManager$2     // Catch: Exception -> 0x0027
            r4.<init>()     // Catch: Exception -> 0x0027
            java.lang.reflect.Type r4 = r4.getType()     // Catch: Exception -> 0x0027
            java.lang.Object r0 = r2.fromJson(r0, r4)     // Catch: Exception -> 0x0027
            java.util.Map r0 = (java.util.Map) r0     // Catch: Exception -> 0x0027
            r5 = r0
            goto L_0x0030
        L_0x0027:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.jn3.a(r3, r0)
        L_0x002f:
            r5 = r1
        L_0x0030:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "createHostConfig, host config map = "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.jn3.c(r3, r0)
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L_0x0049
            r10 = 0
            return r10
        L_0x0049:
            com.oplus.aiunit.vision.yz9 r0 = new com.oplus.aiunit.vision.yz9
            long r6 = r10.getRefreshInterval()
            r4 = r0
            r8 = r11
            r4.<init>(r5, r6, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.platform.account.net.a.a(com.platform.account.net.netrequest.bean.DynamicHostResponse, long):com.oplus.aiunit.vision.yz9");
    }

    public static boolean b(String str) {
        try {
            yz9 a2 = m21.a(str);
            if (a2 != null) {
                long j = a2.c;
                jn3.c("HostConfigManager", "loadHostConfig, host config is in memory");
                long currentTimeMillis = (System.currentTimeMillis() - j) / 1000;
                jn3.c("HostConfigManager", "loadHostConfig, currentTimeMillis is: " + System.currentTimeMillis());
                jn3.c("HostConfigManager", "loadHostConfig, preSuccessTime is: " + j);
                jn3.c("HostConfigManager", "loadHostConfig, intervalInSecond is: " + currentTimeMillis);
                if (currentTimeMillis <= a2.b * 60) {
                    jn3.c("HostConfigManager", "loadHostConfig, dynamic host is not expired");
                    return true;
                }
                jn3.c("HostConfigManager", "loadHostConfig, dynamic host is expired");
            } else {
                jn3.c("HostConfigManager", "loadHostConfig, host config is not in memory");
            }
            DynamicHostResponse g = w65.g(str);
            if (g != null && !TextUtils.isEmpty(g.getCountryDomainMapping())) {
                long currentTimeMillis2 = System.currentTimeMillis();
                jn3.c("HostConfigManager", "loadHostConfig, preSuccessTimeMillis is: " + currentTimeMillis2);
                yz9 a3 = a(g, currentTimeMillis2);
                if (a3 != null) {
                    c(str, g, currentTimeMillis2);
                    if (str != null) {
                        m21.c.put(str, a3);
                    } else {
                        jn3.e("AppContext", "baseUrl or hostConfig is null");
                    }
                    return true;
                }
                jn3.c("HostConfigManager", "loadHostConfig, hostConfig is null");
                return false;
            }
            jn3.c("HostConfigManager", "loadHostConfig, response is null or country domain content is empty");
            return false;
        } catch (Exception e) {
            jn3.c("HostConfigManager", "loadHostConfig, exception = " + e.getMessage());
            return false;
        }
    }

    public static void c(String str, DynamicHostResponse dynamicHostResponse, long j) {
        Gson gson = new Gson();
        Context context = m21.f7015a;
        context.getSharedPreferences("net_request", 0).edit().putString(lda.b("key_host_config_", str), gson.toJson(dynamicHostResponse)).apply();
        Context context2 = m21.f7015a;
        context2.getSharedPreferences("net_request", 0).edit().putLong(lda.b("key_pre_success_time_", str), j).apply();
    }
}
