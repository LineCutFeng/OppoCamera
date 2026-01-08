package com.oplus.aiunit.aikit.base.http.interceptor;

import com.oplus.aiunit.aikit.base.encrypt.a;
import com.oplus.aiunit.aikit.base.utils.LogUtil;
import com.oplus.aiunit.vision.eq;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public class HttpLogInterceptor implements Interceptor {
    private static final String TAG = "HttpLogInterceptor";
    private final boolean isDebug;

    public HttpLogInterceptor(boolean z) {
        this.isDebug = z;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        String str;
        Request request = chain.request();
        long currentTimeMillis = System.currentTimeMillis();
        try {
            Response proceed = chain.proceed(request);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            StringBuilder a2 = a.a("-->");
            a2.append(request.method());
            a2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            a2.append(request.url());
            a2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            String sb = a2.toString();
            if (chain.connection() != null) {
                StringBuilder a3 = a.a(sb);
                a3.append(chain.connection());
                a3.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                sb = a3.toString();
            }
            Headers headers = request.headers();
            for (int i = 0; i < headers.size(); i++) {
                LogUtil.d(TAG, headers.name(i) + ": " + headers.value(i));
            }
            RequestBody body = request.body();
            String str2 = "unknown-length";
            if (body != null) {
                if (body.contentLength() == -1) {
                    str = str2;
                } else {
                    str = body.contentLength() + "-body length";
                }
                sb = eq.a(sb, str);
            }
            StringBuilder a4 = a.a("<-- ");
            a4.append(proceed.code());
            a4.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            String sb2 = a4.toString();
            if (!proceed.message().isEmpty()) {
                StringBuilder a5 = a.a(sb2);
                a5.append(proceed.message());
                a5.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                sb2 = a5.toString();
            }
            StringBuilder a6 = a.a(sb2);
            a6.append(request.url());
            a6.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            String sb3 = a6.toString();
            ResponseBody body2 = proceed.body();
            if (body2 != null) {
                if (body2.contentLength() != -1) {
                    str2 = body2.contentLength() + "-body length";
                }
                sb3 = eq.a(sb3, str2);
            }
            LogUtil.d(TAG, sb);
            LogUtil.d(TAG, sb3 + "(" + currentTimeMillis2 + "ms)");
            return proceed;
        } catch (Exception e) {
            LogUtil.e(TAG, e);
            throw e;
        }
    }
}
