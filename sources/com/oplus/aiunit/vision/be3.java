package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNotInit;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudCheckSchrArgsInterceptor.java */
/* loaded from: classes6.dex */
public final class be3 extends fl3 {
    public static final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public static volatile AtomicBoolean e = new AtomicBoolean(false);
    public static volatile AtomicBoolean f = new AtomicBoolean(false);
    public volatile CloudBaseResponse<String> c = null;

    /* compiled from: CloudCheckSchrArgsInterceptor.java */
    /* loaded from: classes6.dex */
    public interface a {
        void a(boolean z);
    }

    public final Request d(Request request) {
        String valueOf = String.valueOf(fv3.a());
        return request.newBuilder().header("CLOUD-KIT-SCHR", vf3.b).header("CLOUD-KIT-TIMESTAMP", valueOf).header("CLOUD-KIT-SIGN", vf3.a(request, valueOf)).build();
    }

    public final Response e(Request request) {
        CloudBaseResponse<String> cloudBaseResponse;
        if (this.c != null && this.c.code == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
            el3.d("Interceptor.CheckSchrArgs", "request init failed, network error");
            return b(request, this.c);
        } else if (this.c == null || (cloudBaseResponse = this.c) == null || cloudBaseResponse.code != 410) {
            CloudBaseResponse<String> cloudBaseResponse2 = new CloudBaseResponse<>();
            cloudBaseResponse2.code = CloudHttpStatusCode.HTTP_UNINIT_CLOUD;
            cloudBaseResponse2.data = null;
            cloudBaseResponse2.errmsg = "init failed, client denied, code: 428";
            if (this.c != null) {
                cloudBaseResponse2 = this.c;
            }
            return b(request, cloudBaseResponse2);
        } else {
            el3.h("Interceptor.CheckSchrArgs", "cloud server is shut down");
            return b(request, cloudBaseResponse);
        }
    }

    public final void f(boolean z) {
        try {
            Iterator it = d.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(z);
            }
        } catch (Throwable th) {
            el3.b("Interceptor.CheckSchrArgs", Thread.currentThread() + " triggerRefreshListener exception " + th.getMessage());
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        boolean z;
        boolean z2;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        boolean isEmpty = TextUtils.isEmpty(request.header("CLOUD-KIT-SCHR"));
        CloudNotInit cloudNotInit = (CloudNotInit) dk3.a(request, CloudNotInit.class);
        if (cloudNotInit != null) {
            z = cloudNotInit.value();
        } else {
            z = false;
        }
        if (!isEmpty || z) {
            el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + "not intercept, needSendInit:" + isEmpty + ", notNeedinitAnno:" + z);
            return chain.proceed(request);
        } else if (e.compareAndSet(false, true)) {
            el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + ", isRefreshing:" + e.get() + "   got refresh init");
            this.c = ck3.b("Interceptor.CheckSchrArgs", (CloudCommonService) xf3.c(), null, false);
            if (200 != this.c.code || TextUtils.isEmpty(this.c.data)) {
                el3.d("Interceptor.CheckSchrArgs", "sendInitRequest result:false");
                z2 = false;
            } else {
                el3.d("Interceptor.CheckSchrArgs", "sendInitRequestsucess");
                z2 = true;
            }
            e.set(false);
            f.set(z2);
            if (f.get()) {
                el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + ", isInitSucess:" + f);
                Request d2 = d(request);
                f(true);
                return chain.proceed(d2);
            }
            el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + ", isInitSucess:" + f + ", intercept fail,response:" + this.c);
            f(false);
            return e(request);
        } else {
            try {
                el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + " prepare to wait");
                CountDownLatch countDownLatch = new CountDownLatch(1);
                d.add(new ae3(countDownLatch));
                countDownLatch.await(20, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
            el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + "other request, after await, waitsize: " + d.size() + ", isInitSucess: " + f.get());
            if (f.get()) {
                el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + "other request retry same request");
                return chain.proceed(d(request));
            }
            el3.d("Interceptor.CheckSchrArgs", Thread.currentThread() + "other request init failed, not retry, return initResponse：" + this.c);
            return e(request);
        }
    }
}
