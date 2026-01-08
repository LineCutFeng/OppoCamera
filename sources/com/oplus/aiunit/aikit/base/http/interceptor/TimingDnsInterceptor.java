package com.oplus.aiunit.aikit.base.http.interceptor;

import androidx.annotation.NonNull;
import com.oplus.aiunit.aikit.base.utils.LogUtil;
import com.oplus.aiunit.vision.yxh;
import java.net.InetAddress;
import java.util.List;
import okhttp3.Dns;

/* loaded from: classes6.dex */
public class TimingDnsInterceptor implements Dns {
    private static final String TAG = "TimingDnsInterceptor";

    @Override // okhttp3.Dns
    @NonNull
    public List<InetAddress> lookup(@NonNull String str) {
        long currentTimeMillis = System.currentTimeMillis();
        List<InetAddress> lookup = Dns.SYSTEM.lookup(str);
        long currentTimeMillis2 = System.currentTimeMillis();
        StringBuilder a2 = yxh.a("DNS resolution for ", str, " took ");
        a2.append(currentTimeMillis2 - currentTimeMillis);
        a2.append(" ms.");
        LogUtil.i(TAG, a2.toString());
        return lookup;
    }
}
