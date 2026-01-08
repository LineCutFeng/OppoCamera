package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libcommon.config.CloudEnv;
import com.heytap.cloudkit.libcommon.netrequest.TapHttpControl;
import com.heytap.cloudkit.libcommon.netrequest.converter.CloudGsonConverterFactory;
import com.heytap.cloudkit.libcommon.netrequest.converter.CloudIOConverterFactory;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode402Interceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode429Interceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudLoggingInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudRefreshIORouteInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudSwitchCloseInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudTokenExpireRetryInterceptor;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.b;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.iu4;
import com.oplus.aiunit.vision.mn3;
import com.oplus.aiunit.vision.u4j;
import com.oplus.aiunit.vision.yv2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.OkHttpClient;

/* compiled from: CloudRetrofitProvider.java */
/* loaded from: classes6.dex */
public final class mq3 {
    public static volatile mq3 f;

    /* renamed from: a  reason: collision with root package name */
    public final u4j f7281a;
    public final u4j c;
    public volatile a e;
    public final HashMap<String, u4j> b = new HashMap<>();
    public final ConcurrentHashMap<Integer, OkHttpClient> d = new ConcurrentHashMap<>();

    /* compiled from: CloudRetrofitProvider.java */
    /* loaded from: classes6.dex */
    public interface a {
        void setSuccess();
    }

    public mq3() {
        String str;
        String str2;
        this.f7281a = null;
        this.c = null;
        Context context = tsb.b;
        String d = xf3.d(context);
        OkHttpClient a2 = on3.a(context, true, false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(CloudGsonConverterFactory.create());
        ArrayList arrayList2 = new ArrayList();
        u4j.b bVar = new u4j.b();
        bVar.c(d);
        bVar.e(a2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            bVar.b((iu4.a) it.next());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            bVar.a((yv2.a) it2.next());
        }
        this.f7281a = bVar.d();
        Context context2 = tsb.b;
        String str3 = xf3.f12084a;
        String deviceRegionMark = CloudDeviceInfoUtil.getDeviceRegionMark(context2);
        CloudConfig cloudConfig = tsb.c;
        if (cloudConfig == null || !cloudConfig.isEnableHttp()) {
            str = ProxyConfig.MATCH_HTTPS;
        } else {
            str = ProxyConfig.MATCH_HTTP;
        }
        if (TextUtils.isEmpty(deviceRegionMark) || !CloudDeviceInfoUtil.isRegionSupport(tsb.c)) {
            str2 = str.concat("://cloudkit-support");
        } else {
            str2 = fq.a(str, "://cloudkit-support-", deviceRegionMark);
        }
        OkHttpClient a3 = on3.a(context2, true, true);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(CloudGsonConverterFactory.create());
        ArrayList arrayList4 = new ArrayList();
        u4j.b bVar2 = new u4j.b();
        bVar2.c(str2);
        bVar2.e(a3);
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            bVar2.b((iu4.a) it3.next());
        }
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            bVar2.a((yv2.a) it4.next());
        }
        this.c = bVar2.d();
    }

    public static mq3 b() {
        if (f == null) {
            synchronized (mq3.class) {
                if (f == null) {
                    f = new mq3();
                }
            }
        }
        return f;
    }

    public final u4j a(Context context, int i, boolean z) {
        String d = xf3.d(context);
        ArrayList arrayList = new ArrayList();
        zd3 zd3 = new zd3();
        fv3 fv3 = new fv3();
        zf3 zf3 = new zf3();
        b bVar = new b();
        vf3 vf3 = new vf3(context);
        kj3 kj3 = new kj3();
        ce3 ce3 = new ce3();
        be3 be3 = new be3();
        CloudCode402Interceptor cloudCode402Interceptor = new CloudCode402Interceptor();
        ke3 ke3 = new ke3();
        le3 le3 = new le3();
        CloudTokenExpireRetryInterceptor cloudTokenExpireRetryInterceptor = new CloudTokenExpireRetryInterceptor();
        CloudLoggingInterceptor cloudLoggingInterceptor = new CloudLoggingInterceptor(new nn3());
        ie3 ie3 = new ie3();
        jf3 jf3 = new jf3();
        com.heytap.cloudkit.libcommon.netrequest.interceptor.a aVar = new com.heytap.cloudkit.libcommon.netrequest.interceptor.a();
        uq3 uq3 = new uq3();
        CloudCode429Interceptor cloudCode429Interceptor = new CloudCode429Interceptor();
        CloudRefreshIORouteInterceptor cloudRefreshIORouteInterceptor = new CloudRefreshIORouteInterceptor();
        if (tsb.c.getEnv() != CloudEnv.RELEASE) {
            cloudLoggingInterceptor.b(CloudLoggingInterceptor.Level.HEADERS);
        } else {
            cloudLoggingInterceptor.b(CloudLoggingInterceptor.Level.BASIC);
        }
        arrayList.add(zd3);
        arrayList.add(new CloudSwitchCloseInterceptor());
        arrayList.add(fv3);
        arrayList.add(zf3);
        arrayList.add(bVar);
        arrayList.add(kj3);
        arrayList.add(vf3);
        arrayList.add(ce3);
        arrayList.add(be3);
        arrayList.add(cloudCode402Interceptor);
        arrayList.add(ke3);
        arrayList.add(le3);
        arrayList.add(cloudTokenExpireRetryInterceptor);
        arrayList.add(jf3);
        arrayList.add(ie3);
        arrayList.add(aVar);
        arrayList.add(uq3);
        arrayList.add(cloudCode429Interceptor);
        arrayList.add(cloudRefreshIORouteInterceptor);
        arrayList.add(cloudLoggingInterceptor);
        mn3.a aVar2 = new mn3.a();
        aVar2.f7240a = TapHttpControl.with(context).build();
        OkHttpClient a2 = mn3.a(aVar2, arrayList, true, true);
        if (z) {
            this.d.put(Integer.valueOf(i), a2);
            if (this.e != null) {
                this.e.setSuccess();
            }
            el3.d("CloudRetrofitProvider", "setLimitIOHttpClient");
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(CloudIOConverterFactory.create());
        arrayList2.add(CloudGsonConverterFactory.create());
        ArrayList arrayList3 = new ArrayList();
        u4j.b bVar2 = new u4j.b();
        bVar2.c(d);
        bVar2.e(a2);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            bVar2.b((iu4.a) it.next());
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            bVar2.a((yv2.a) it2.next());
        }
        return bVar2.d();
    }
}
