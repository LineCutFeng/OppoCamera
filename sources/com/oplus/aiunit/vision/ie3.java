package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: CloudClientQpsInterceptor.java */
/* loaded from: classes6.dex */
public class ie3 extends fl3 {
    public static volatile CopyOnWriteArrayList<Long> c = new CopyOnWriteArrayList<>();
    public static final Object d = new Object();

    public int d() {
        if (tsb.e == null || tsb.e.clientQps == null) {
            return 0;
        }
        return tsb.e.clientQps.count;
    }

    public long e() {
        if (tsb.e == null || tsb.e.clientQps == null) {
            return 0;
        }
        return tsb.e.clientQps.time;
    }

    public String f() {
        return "Interceptor.ClientQps";
    }

    public CopyOnWriteArrayList<Long> g() {
        return c;
    }

    public final boolean h(long j) {
        long e = e();
        int d2 = d();
        if (g().size() < d2 || d2 <= 0) {
            return false;
        }
        long longValue = g().get(0).longValue();
        long j2 = j - longValue;
        if (j2 < e) {
            String f = f();
            StringBuilder sb = new StringBuilder();
            sb.append(Thread.currentThread());
            sb.append(", match qps , set ExceedCount true, currRequestTime:");
            sb.append(j);
            sb.append(", preRequestTim");
            sb.append(longValue);
            ogc.b(sb, ", timeGap:", j2, ", clientQpsTime:");
            sb.append(e);
            el3.d(f, sb.toString());
            return true;
        }
        String f2 = f();
        el3.d(f2, Thread.currentThread() + ", match qps , not exceed!" + j2);
        return false;
    }

    public final void i(long j) {
        boolean z;
        long e = e();
        int size = g().size() - 1;
        while (true) {
            if (size >= 0) {
                long longValue = j - g().get(size).longValue();
                int i = (longValue > e ? 1 : (longValue == e ? 0 : -1));
                if (i >= 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (size == 0 || g().size() - 1 == size) {
                    el3.d(f(), Thread.currentThread() + ", isTimeExceedGap:" + z + ", index: " + size + ", timeGap:" + longValue);
                }
                if (i >= 0) {
                    el3.d(f(), Thread.currentThread() + "break, isExceedGap:" + z + ", &index: " + size + ", timeGap:" + longValue);
                    break;
                }
                size--;
            } else {
                break;
            }
        }
        el3.d(f(), Thread.currentThread() + ", finalToRemovedIndex:" + size);
        if (size >= 0 && size < g().size()) {
            int i2 = size + 1;
            g().removeAll(g().subList(0, i2));
            el3.d(f(), Thread.currentThread() + "list has toRemoved [0~" + i2 + ") nowsize is: " + g().size());
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        if (dk3.b(this, chain)) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        boolean c2 = fl3.c(request);
        boolean z = vf3.f;
        long currentTimeMillis = System.currentTimeMillis();
        boolean z2 = vf3.f;
        int d2 = d();
        boolean z3 = false;
        try {
            if (g().size() >= d2 && d2 > 0 && !c2 && !z2) {
                String f = f();
                el3.d(f, Thread.currentThread() + ", match qps , isForceAllow:" + c2 + ", isUserForceMark:" + z2 + ", listSize: " + g().size() + ", clientQpsCount:" + d2);
                synchronized (d) {
                    if (g().size() >= d2 && d2 > 0 && !c2 && !z2) {
                        String f2 = f();
                        el3.d(f2, Thread.currentThread() + ",got lock!!!, match qps , isForceAllow:" + c2 + ", isUserForceMark:" + z2 + ", listSize: " + g().size() + ", clientQpsCount:" + d2);
                        z3 = h(currentTimeMillis);
                    }
                    String f3 = f();
                    el3.d(f3, Thread.currentThread() + ", isExceedCount：" + z3);
                    if (!z3) {
                        i(currentTimeMillis);
                    }
                }
            }
        } catch (Exception e) {
            String f4 = f();
            el3.d(f4, Thread.currentThread() + ", error:" + e.getMessage());
        }
        String f5 = f();
        StringBuilder sb = new StringBuilder();
        sb.append(Thread.currentThread());
        sb.append(", release lock or never unlock, isForceAllow:");
        sb.append(c2);
        sb.append(", isUserForceMark:");
        sb.append(z);
        sb.append(", isExceedCount:");
        sb.append(z3);
        sb.append(", listSize: ");
        sb.append(g().size());
        ogc.b(sb, ", currRequestTime:", currentTimeMillis, ", clientQpsTime:");
        sb.append(e());
        el3.d(f5, sb.toString());
        if (c2 || z || !z3) {
            try {
                synchronized (d) {
                    g().add(Long.valueOf(currentTimeMillis));
                }
            } catch (Exception e2) {
                String f6 = f();
                el3.d(f6, Thread.currentThread() + ", addError:" + e2.getMessage());
            }
            Response proceed = chain.proceed(request);
            String f7 = f();
            el3.d(f7, Thread.currentThread() + "not intercept");
            return proceed;
        }
        String f8 = f();
        el3.d(f8, Thread.currentThread() + "intercept!!!!!!!!!");
        CloudBaseResponse cloudBaseResponse = new CloudBaseResponse();
        cloudBaseResponse.code = 100000;
        cloudBaseResponse.data = null;
        cloudBaseResponse.errmsg = "request too frequently, client qps limit";
        return b(request, cloudBaseResponse);
    }
}
