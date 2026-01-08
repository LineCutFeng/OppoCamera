package com.heytap.cloudkit.libcommon.netrequest.interceptor;

import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpStatusCode;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.oplus.aiunit.vision.dk3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fl3;
import com.oplus.aiunit.vision.lp6;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.vf3;
import com.oplus.aiunit.vision.yxh;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes6.dex */
public final class CloudCode429Interceptor extends fl3 {
    public static final ConcurrentHashMap<String, a> c = new ConcurrentHashMap<>();

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f1509a;
        public long b;
    }

    public static CloudBaseResponse d(int i, long j) {
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.code = i;
        cloudBaseResponse.data = null;
        cloudBaseResponse.errmsg = lp6.a("request too frequently, still in delay duration, please retry after ", j, " millseconds");
        cloudBaseResponse.delayRetryTime = j;
        return cloudBaseResponse;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        long j;
        T t;
        boolean z;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        String encodedPath = request.url().encodedPath();
        boolean c2 = fl3.c(request);
        boolean z2 = vf3.f;
        ConcurrentHashMap<String, a> concurrentHashMap = c;
        a aVar = concurrentHashMap.get(encodedPath);
        if (aVar != null) {
            long j2 = aVar.f1509a + aVar.b;
            if (System.currentTimeMillis() < j2) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder b = nx9.b("Url in limitMap, isForceAllow:", c2, "  isUserForceMark:", z2, "  isInDelayDuration:");
            b.append(z);
            el3.d("Interceptor.Code429", b.toString());
            if (!c2 && !z2 && z) {
                CloudBaseResponse d = d(100002, j2 - System.currentTimeMillis());
                Response b2 = b(request, d);
                el3.d("Interceptor.Code429", "return locallimitResponse:" + d.toString());
                return b2;
            } else if (!z) {
                concurrentHashMap.remove(encodedPath);
                el3.d("Interceptor.Code429", "removed in limitmap: " + encodedPath);
            }
        }
        Response proceed = chain.proceed(request);
        CloudBaseResponse a2 = a(proceed, new TypeToken<CloudBaseResponse<Object>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode429Interceptor.1
        }.getType());
        if (a2 == null || a2.code != 429) {
            return proceed;
        }
        CloudBaseResponse a3 = a(proceed, new TypeToken<CloudBaseResponse<Long>>() { // from class: com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode429Interceptor.2
        }.getType());
        a aVar2 = new a();
        if (a3 == null || (t = a3.data) == 0) {
            j = 0;
        } else {
            j = ((Long) t).longValue();
        }
        aVar2.b = j;
        aVar2.f1509a = System.currentTimeMillis();
        concurrentHashMap.put(encodedPath, aVar2);
        Response b3 = b(request, d(CloudHttpStatusCode.BizFocusServerCode.HTTP_REQUEST_TOO_FREQUENT, aVar2.b));
        proceed.close();
        StringBuilder a4 = yxh.a("Server return 429 prepare to limit:", encodedPath, "  limitStartTime:");
        a4.append(aVar2.f1509a);
        a4.append("  limitDuration:");
        a4.append(aVar2.b);
        el3.d("Interceptor.Code429", a4.toString());
        return b3;
    }
}
