package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import java.util.Random;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudDeniedTimeInterceptor.java */
/* loaded from: classes6.dex */
public final class jf3 extends fl3 {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        long j;
        long j2;
        boolean z;
        long j3;
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        boolean c = fl3.c(request);
        boolean z2 = vf3.f;
        long currentTimeMillis = System.currentTimeMillis();
        long j4 = 0;
        if (tsb.e == null || tsb.e.clientForbidden == null) {
            j = 0;
        } else {
            j = tsb.e.clientForbidden.startTime;
        }
        if (tsb.e == null || tsb.e.clientForbidden == null) {
            j2 = 0;
        } else {
            j2 = tsb.e.clientForbidden.endTime;
        }
        if (currentTimeMillis < j || currentTimeMillis > j2) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder b = nx9.b("isForceAllow :", c, ", isUserForceMark:", z2, ", isInDeniedDuration:");
        b.append(z);
        b.append(", begin：");
        b.append(j);
        ogc.b(b, ", end:", j2, ", curr:");
        b.append(currentTimeMillis);
        el3.d("Interceptor.DeniedTime", b.toString());
        if (c || z2 || !z) {
            return chain.proceed(request);
        }
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.code = 100001;
        cloudBaseResponse.data = null;
        cloudBaseResponse.errmsg = "in server deny duration time";
        long nextInt = (long) new Random().nextInt(14400000);
        if (tsb.e == null || tsb.e.clientForbidden == null) {
            j3 = 0;
        } else {
            j3 = tsb.e.clientForbidden.endTime;
        }
        long j5 = j3 + nextInt;
        if (!(tsb.e == null || tsb.e.clientForbidden == null)) {
            j4 = tsb.e.clientForbidden.startTime;
        }
        cloudBaseResponse.delayRetryTime = j5 - j4;
        Response b2 = b(request, cloudBaseResponse);
        el3.d("Interceptor.DeniedTime", "intercept !!!!!!!!! :" + cloudBaseResponse.toString());
        return b2;
    }
}
