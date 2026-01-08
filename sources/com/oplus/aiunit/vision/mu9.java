package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: HeaderInterceptor.java */
/* loaded from: classes4.dex */
public final class mu9 extends dq1 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f7336a;
    public final q4a b;

    public mu9(Context context, q4a q4a) {
        this.f7336a = context;
        this.b = q4a;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Context context = this.f7336a;
        q4a q4a = this.b;
        Request request = chain.request();
        if (!b(request)) {
            jn3.e("HeaderInterceptor", "no need intercept");
            return chain.proceed(request);
        }
        try {
            HashMap b = p2n.b(context, q4a);
            b.putAll(q2n.a(context, q4a));
            b.putAll(w07.l(q4a));
            if (!(q4a == null || q4a.getCommonHeader() == null)) {
                b.putAll(q4a.getCommonHeader());
            }
            if (!b.isEmpty()) {
                for (Map.Entry entry : b.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        request = request.newBuilder().addHeader(str.trim(), o2n.e(str2.trim())).build();
                    }
                }
            }
        } catch (Exception e) {
            jn3.a("HeaderInterceptor", e.toString());
        }
        try {
            return chain.proceed(request);
        } catch (Exception e2) {
            jn3.a("HeaderInterceptor", e2.toString());
            throw new IOException(e2);
        }
    }
}
