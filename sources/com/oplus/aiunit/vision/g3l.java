package com.oplus.aiunit.vision;

import java.net.ConnectException;
import java.net.SocketTimeoutException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RouteException;

/* compiled from: SpecialConnectionStub.kt */
/* loaded from: classes6.dex */
public final class g3l implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final qx9 f4409a;

    public g3l(qx9 qx9) {
        this.f4409a = qx9;
    }

    public final void a(Request request, Response response) {
        boolean z;
        int code = response.code();
        if (code != 399) {
            switch (code) {
                case 501:
                case 502:
                case 503:
                case 504:
                    break;
                default:
                    z = true;
                    break;
            }
            b(request, "rsp code " + code, z);
        }
        z = false;
        b(request, "rsp code " + code, z);
    }

    public final void b(Request request, String str, boolean z) {
        l8a l8a;
        m0a m0a;
        String str2;
        String str3 = null;
        qx9 qx9 = this.f4409a;
        if (qx9 != null) {
            l8a = (l8a) qx9.b(l8a.class);
        } else {
            l8a = null;
        }
        nui nui = (nui) request.tag(nui.class);
        if (qx9 != null) {
            m0a = (m0a) qx9.b(m0a.class);
        } else {
            m0a = null;
        }
        if (l8a != null && l8a.c() && m0a != null) {
            String host = request.url().host();
            Integer valueOf = Integer.valueOf(request.url().port());
            if (nui != null) {
                str3 = nui.j;
            }
            if (str3 != null) {
                str2 = str3;
            } else {
                str2 = "";
            }
            m0a.d(host, valueOf, str2, z, str);
        }
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        j0c j0c;
        String str = "";
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        try {
            Response proceed = chain.proceed(request);
            a(request, proceed);
            return proceed;
        } catch (ConnectException e) {
            String obj = e.toString();
            if (obj != null) {
                str = obj;
            }
            b(request, str, false);
            throw e;
        } catch (SocketTimeoutException e2) {
            qx9 qx9 = this.f4409a;
            if (!(qx9 == null || (j0c = qx9.h) == null)) {
                j0c.i("SpecialConnectionStub", "will mark failed when SocketTimeoutException", null, new Object[0]);
            }
            String obj2 = e2.toString();
            if (obj2 != null) {
                str = obj2;
            }
            b(request, str, false);
            throw e2;
        } catch (RouteException e3) {
            Throwable cause = e3.getCause();
            if (cause != null && ((cause instanceof ConnectException) || (cause instanceof SocketTimeoutException))) {
                String obj3 = e3.toString();
                if (obj3 != null) {
                    str = obj3;
                }
                b(request, str, false);
            }
            throw e3;
        }
    }
}
