package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.oplus.account.netrequest.bean.AcGetInitHostResponse;
import com.oplus.account.netrequest.bean.AcHostUrlConfig;
import com.oplus.account.netrequest.service.AcInnerRequestService;
import com.oplus.aiunit.vision.as;
import com.oplus.aiunit.vision.lr;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: AcAppInitInterceptor.java */
/* loaded from: classes6.dex */
public final class uq extends wq {
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static volatile AtomicBoolean c = new AtomicBoolean(false);
    public static volatile AtomicBoolean d = new AtomicBoolean(false);

    /* renamed from: a  reason: collision with root package name */
    public final Context f10935a;

    /* compiled from: AcAppInitInterceptor.java */
    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z);
    }

    public uq(Context context) {
        this.f10935a = context;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        zq<AcGetInitHostResponse, Object> zqVar;
        AcGetInitHostResponse acGetInitHostResponse;
        AcGetInitHostResponse acGetInitHostResponse2;
        Map<String, String> map;
        Request request = chain.request();
        if (isIgnoreIntercept(request)) {
            s58.E("AcIntercept.Init", "ignore intercept!");
            return chain.proceed(request);
        }
        boolean z = true;
        if (c.compareAndSet(false, true)) {
            s58.E("AcIntercept.Init", Thread.currentThread() + ", isGetHostConfigRequesting:" + c.get());
            StringBuilder sb = new StringBuilder("");
            sb.append(request.url().scheme());
            sb.append(request.url.host());
            String sb2 = sb.toString();
            lr lrVar = lr.a.f6883a;
            Context context = this.f10935a;
            if (!lrVar.f6882a.containsKey(sb2)) {
                long j = sr.a(context).f10043a.getLong("key_last_fetch_config_time", 0);
                long j2 = sr.a(context).f10043a.getLong("key_refresh_config_interval", 0);
                long a2 = cs.a() - j;
                if (a2 <= 0 || a2 > j2) {
                    as asVar = as.a.f2051a;
                    u4j u4j = asVar.d;
                    if (u4j == null) {
                        synchronized (asVar) {
                            if (u4j == null) {
                                u4j = asVar.a();
                                asVar.d = u4j;
                            }
                        }
                    }
                    try {
                        nyi<zq<AcGetInitHostResponse, Object>> execute = ((AcInnerRequestService) u4j.b(AcInnerRequestService.class)).requestInitHostConfig().execute();
                        if (200 == execute.a() && (zqVar = execute.b) != null) {
                            zq<AcGetInitHostResponse, Object> zqVar2 = zqVar;
                            if (200 == zqVar2.b && (acGetInitHostResponse = zqVar2.c) != null && (map = (acGetInitHostResponse2 = acGetInitHostResponse).hostUrlMap) != null && !map.isEmpty()) {
                                lrVar.a(context, sb2, acGetInitHostResponse2.region, acGetInitHostResponse2.hostUrlMap);
                                sr a3 = sr.a(context);
                                long j3 = acGetInitHostResponse2.refreshInterval;
                                SharedPreferences.Editor editor = a3.b;
                                editor.putLong("key_refresh_config_interval", j3);
                                editor.commit();
                            }
                        }
                    } catch (Exception e) {
                        Log.e("AcHostConfigMgr", e.getMessage());
                    }
                    z = false;
                } else {
                    sr a4 = sr.a(context);
                    a4.getClass();
                    lrVar.f6882a.put(sb2, AcHostUrlConfig.a(a4.f10043a.getString("key_host_config" + sb2, "")));
                    lrVar.c = sr.a(context).f10043a.getString("key_user_region", "");
                }
            }
            c.set(false);
            d.set(z);
            s58.E("AcIntercept.Init", Thread.currentThread() + ", isGetHostConfigSuccess:" + d.get());
            boolean z2 = d.get();
            try {
                Iterator it = b.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a(z2);
                }
            } catch (Throwable th) {
                s58.w("AcIntercept.Init", Thread.currentThread() + " triggerRefreshListener exception " + th.getMessage());
            }
            return chain.proceed(request);
        }
        try {
            s58.E("AcIntercept.Init", Thread.currentThread() + " prepare to wait");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            b.add(new tq(countDownLatch));
            countDownLatch.await(20, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            s58.w("AcIntercept.Init", Thread.currentThread() + "get interrupted exception: " + e2.getMessage());
            e2.printStackTrace();
            Thread.currentThread().interrupt();
        }
        s58.E("AcIntercept.Init", Thread.currentThread() + " other request, after await, wait size:" + b.size() + ", isGetHostConfigSuccess:" + d.get());
        if (d.get()) {
            s58.E("AcIntercept.Init", Thread.currentThread() + ", other request retry same request");
        } else {
            s58.E("AcIntercept.Init", Thread.currentThread() + ", other request get host config failed, not retry");
        }
        return chain.proceed(request);
    }
}
