package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.CloudCommonService;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.oplus.aiunit.vision.ck3;
import com.oplus.aiunit.vision.dk3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fl3;
import com.oplus.aiunit.vision.fv3;
import com.oplus.aiunit.vision.vf3;
import com.oplus.aiunit.vision.xf3;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudCode428Interceptor.java */
/* loaded from: classes6.dex */
public final class a extends fl3 {
    public static String g;
    public volatile AtomicBoolean c = new AtomicBoolean(false);
    public volatile AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicInteger e = new AtomicInteger(0);
    public volatile CloudBaseResponse<String> f = null;

    public final Request d(Request request) {
        String valueOf = String.valueOf(fv3.a());
        return request.newBuilder().header("CLOUD-KIT-SCHR", vf3.b).header("CLOUD-KIT-TIMESTAMP", valueOf).header("CLOUD-KIT-SIGN", vf3.a(request, valueOf)).build();
    }

    public final Response e(Request request, Response response) {
        CloudBaseResponse<String> cloudBaseResponse;
        if (this.f != null && this.f.code == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
            return b(request, this.f);
        }
        if (this.f == null || (cloudBaseResponse = this.f) == null || cloudBaseResponse.code != 410) {
            CloudBaseResponse<String> cloudBaseResponse2 = new CloudBaseResponse<>();
            cloudBaseResponse2.code = CloudHttpStatusCode.HTTP_UNINIT_CLOUD;
            cloudBaseResponse2.data = null;
            cloudBaseResponse2.errmsg = "init failed, client denied, code: 428";
            if (this.f != null) {
                cloudBaseResponse2 = this.f;
            }
            Response b = b(request, cloudBaseResponse2);
            response.close();
            return b;
        }
        el3.h("Interceptor.Code428", "cloud server is shut down");
        return b(request, cloudBaseResponse);
    }

    public final boolean f(Response response) {
        int i;
        CloudBaseResponse a2 = a(response, new TypeToken<CloudBaseResponse<Object>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode428Interceptor$1
        }.getType());
        if (a2 != null && 428 == a2.code) {
            return true;
        }
        if (a2 == null) {
            i = 0;
        } else {
            i = a2.code;
        }
        el3.d("Interceptor.Code428", "not intercept " + Thread.currentThread() + ", ServerCode:" + i);
        return false;
    }

    public final boolean g() {
        this.f = ck3.b("Interceptor.Code428", (CloudCommonService) xf3.c(), g, true);
        if (200 != this.f.code || TextUtils.isEmpty(this.f.data)) {
            return false;
        }
        el3.d("Interceptor.Code428", "sendInitRequestsucess");
        return true;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        if (200 != proceed.code()) {
            el3.d("Interceptor.Code428", "not intercept, " + Thread.currentThread() + ", Code:" + proceed.code());
            return proceed;
        } else if (!f(proceed)) {
            return proceed;
        } else {
            if (!this.d.get()) {
                el3.d("Interceptor.Code428", Thread.currentThread() + "set isInitSucess false");
                synchronized (this) {
                    this.c.set(false);
                }
            }
            el3.d("Interceptor.Code428", Thread.currentThread() + "before get lock await, waitsize: , isInitSucess: " + this.c.get());
            synchronized (this) {
                el3.d("Interceptor.Code428", Thread.currentThread() + " got lock");
                if (!this.c.get()) {
                    this.d.set(true);
                    while (true) {
                        if (this.c.get() || this.e.get() >= 3) {
                            break;
                        }
                        this.e.incrementAndGet();
                        el3.d("Interceptor.Code428", Thread.currentThread() + " got refresh init");
                        boolean g2 = g();
                        el3.h("Interceptor.Code428", Thread.currentThread() + "sendInitRequest result:" + g2);
                        if (!g2) {
                            if (this.f != null && this.f.code == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                                el3.h("Interceptor.Code428", Thread.currentThread() + " network error, no need to sendInitRequest");
                                break;
                            }
                        } else {
                            Request d = d(request);
                            proceed.close();
                            proceed = chain.proceed(d);
                            if (proceed.isSuccessful() && !f(proceed)) {
                                el3.h("Interceptor.Code428", Thread.currentThread() + ", isInitSucess: and retry originalRequest success");
                                this.c.set(true);
                                this.e.set(0);
                                this.d.set(false);
                                return proceed;
                            }
                        }
                    }
                    this.e.set(0);
                    el3.d("Interceptor.Code428", Thread.currentThread() + "other request init failed, not retry, return initResponse:" + this.f);
                    Response e = e(request, proceed);
                    this.d.set(false);
                    return e;
                }
                el3.h("Interceptor.Code428", Thread.currentThread() + " isInitSucess is true, no need to sendInitRequest");
                Request d2 = d(request);
                proceed.close();
                return chain.proceed(d2);
            }
        }
    }
}
