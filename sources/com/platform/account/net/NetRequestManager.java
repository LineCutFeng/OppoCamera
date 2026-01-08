package com.platform.account.net;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.m21;
import com.platform.account.net.app.AppConfig;

@Keep
/* loaded from: classes4.dex */
public class NetRequestManager {
    private static final String TAG = "NetRequestManager";

    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final NetRequestManager f16307a = new NetRequestManager();
    }

    public static NetRequestManager getInstance() {
        return b.f16307a;
    }

    public AppConfig getAppConfig() {
        return m21.b;
    }

    public String getDefaultHost(String str) {
        if (m21.a(str) == null) {
            return null;
        }
        return (String) m21.a(str).f12777a.get("default");
    }

    public String getHostByCurrentRegion(String str) {
        AppConfig appConfig = m21.b;
        if (appConfig == null || TextUtils.isEmpty(appConfig.getRegion())) {
            return getDefaultHost(str);
        }
        return getHostByRegion(str, m21.b.getRegion());
    }

    public String getHostByRegion(String str, String str2) {
        if (m21.a(str) == null) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            return getDefaultHost(str);
        }
        return m21.a(str).a(str2, "default");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0080, code lost:
        if (r12 == false) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0097, code lost:
        if (r12 == false) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x009a, code lost:
        r2 = false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void init(android.content.Context r13, com.platform.account.net.app.AppConfig r14) {
        /*
        // Method dump skipped, instructions count: 573
        */
        throw new UnsupportedOperationException("Method not decompiled: com.platform.account.net.NetRequestManager.init(android.content.Context, com.platform.account.net.app.AppConfig):void");
    }

    public void setAppConfig(AppConfig appConfig) {
        if (appConfig != null) {
            m21.b = appConfig;
        }
    }

    private NetRequestManager() {
    }

    public String getHostByRegion(String str, String str2, String str3) {
        if (m21.a(str) == null) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            return getDefaultHost(str);
        }
        return m21.a(str).a(str2, str3);
    }
}
