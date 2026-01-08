package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.webkit.ProxyConfig;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libcommon.config.CloudEnv;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.converter.CloudGsonConverterFactory;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.iu4;
import com.oplus.aiunit.vision.u4j;
import com.oplus.aiunit.vision.yv2;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.OkHttpClient;

/* compiled from: CloudHostMgr.java */
/* loaded from: classes6.dex */
public final class xf3 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f12084a = w83.e("q~}gvy{f?sb{?vwd<es|k}~<q}");
    public static final String b = w83.e("q~}gvy{f?sb{?fwaf<es|k}~<q}");
    public static final String c = w83.e("q~}gvy{f?sb{?u~<zwkfsb}p{<q}");
    public static final String d = w83.e("q~}gvy{f?sb{?u~<zwkfsb}p{~w<q}");
    public static final String e = w83.e("q~}gvy{f?zfb`wsb{?u~<zwkfsb}p{<q}");
    public static final String f = w83.e("q~}gvy{f?zfb`wsb{?u~<zwkfsb}p{~w<q}");

    public static <T> T a(Class<T> cls) {
        return (T) mq3.b().f7281a.b(cls);
    }

    public static Object b(CloudIOFile cloudIOFile) {
        u4j u4j;
        boolean z;
        mq3 b2 = mq3.b();
        int type = cloudIOFile.getType();
        int limitType = cloudIOFile.getLimitType();
        synchronized (b2) {
            String str = type + "_" + limitType;
            u4j = b2.b.get(str);
            if (u4j == null) {
                Context context = tsb.b;
                if (limitType == 0) {
                    z = true;
                } else {
                    z = false;
                }
                u4j = b2.a(context, type, z);
                b2.b.put(str, u4j);
            }
        }
        return u4j.b(CloudHostService.class);
    }

    public static Object c() {
        mq3.b().getClass();
        Context context = tsb.b;
        String d2 = d(context);
        OkHttpClient a2 = on3.a(context, false, false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(CloudGsonConverterFactory.create());
        ArrayList arrayList2 = new ArrayList();
        u4j.b bVar = new u4j.b();
        bVar.c(d2);
        bVar.e(a2);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            bVar.b((iu4.a) it.next());
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            bVar.a((yv2.a) it2.next());
        }
        return bVar.d().b(CloudCommonService.class);
    }

    public static String d(Context context) {
        String str;
        CloudConfig cloudConfig = tsb.c;
        if (cloudConfig == null || !cloudConfig.isEnableHttp()) {
            str = ProxyConfig.MATCH_HTTPS;
        } else {
            str = ProxyConfig.MATCH_HTTP;
        }
        CloudConfig cloudConfig2 = tsb.c;
        if (cloudConfig2 == null || cloudConfig2.getEnv() == null) {
            el3.b("CloudHostMgr", "getDefaultEnv error use CloudEnv.RELEASE");
            return str + "://" + CloudEnv.RELEASE.getCnHost();
        }
        String deviceRegionMark = CloudDeviceInfoUtil.getDeviceRegionMark(context);
        CloudEnv env = tsb.c.getEnv();
        el3.h("CloudHostMgr", "getDefaultEnv:" + env);
        String cnHost = env.getCnHost();
        if (!"cn".equals(deviceRegionMark)) {
            el3.h("CloudHostMgr", "use OverseasHost");
            cnHost = env.getOverseasHost();
        }
        return fq.a(str, "://", cnHost);
    }
}
