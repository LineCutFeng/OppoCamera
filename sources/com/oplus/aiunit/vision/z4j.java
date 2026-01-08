package com.oplus.aiunit.vision;

import com.heytap.okhttp.extension.retry.RetryEntity;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Address;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Route;
import okhttp3.internal.connection.RealConnection;

/* compiled from: RetryStub.kt */
/* loaded from: classes6.dex */
public final class z4j {

    /* renamed from: a  reason: collision with root package name */
    public static final a f12841a = new a();

    /* compiled from: RetryStub.kt */
    /* loaded from: classes6.dex */
    public static final class a {
        @JvmStatic
        public static boolean a(qx9 qx9, RealConnection realConnection, Interceptor.Chain chain, IOException iOException) {
            j0c j0c;
            Integer num;
            Integer num2;
            Integer num3;
            int i;
            cn9 cn9;
            cn9 cn92;
            w4j w4j;
            int i2;
            m0a m0a;
            cn9 cn93;
            Intrinsics.checkNotNullParameter(chain, "chain");
            Intrinsics.checkNotNullParameter(iOException, "exception");
            String message = iOException.getMessage();
            if ((message == null || !(StringsKt__StringsKt.contains$default(message, "connect", false, 2, (Object) null))) && !(iOException instanceof UnknownHostException)) {
                return false;
            }
            if (qx9 != null) {
                j0c = qx9.h;
            } else {
                j0c = null;
            }
            Request request = chain.request();
            Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
            nui a2 = fke.a(request);
            if (a2 == null || (cn93 = a2.c) == null) {
                num = null;
            } else {
                num = Integer.valueOf(cn93.f2909a);
            }
            int c = s6o.c(num);
            if (qx9 == null || (m0a = (m0a) qx9.b(m0a.class)) == null) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(m0a.b(request.url().host()));
            }
            if (qx9 == null || (w4j = (w4j) qx9.b(w4j.class)) == null) {
                num3 = null;
            } else {
                String host = request.url().host();
                Intrinsics.checkNotNullParameter(host, "host");
                List<RetryEntity> list = w4j.f11554a;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        RetryEntity retryEntity = (RetryEntity) it.next();
                        if (Intrinsics.areEqual(retryEntity.b(), host)) {
                            try {
                                i2 = Integer.parseInt(retryEntity.a());
                                if (i2 >= 0) {
                                    if (i2 > 2) {
                                        i2 = 2;
                                    }
                                }
                            } catch (Exception unused) {
                                i2 = 1;
                            }
                        }
                    }
                }
                i2 = 0;
                num3 = Integer.valueOf(i2);
            }
            if (num2 != null && num3 != null) {
                i = Math.max(num2.intValue(), num3.intValue());
            } else if (num2 != null) {
                i = num2.intValue();
            } else if (num3 != null) {
                i = num3.intValue();
            } else {
                i = 0;
            }
            if (c >= i) {
                return false;
            }
            int i3 = c + 1;
            Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
            nui a3 = fke.a(request);
            if (!(a3 == null || (cn92 = a3.c) == null)) {
                cn92.f2909a = i3;
            }
            if (j0c != null) {
                StringBuilder a4 = be8.a("enterRetry start ,number ", i3, " of retry times , url is ");
                a4.append(request.url());
                j0c.b(j0c, "RetryStub Custom", a4.toString(), null, 12);
            }
            Intrinsics.checkNotNullParameter(request, SearchProtocol.ARG_REQUEST);
            nui a5 = fke.a(request);
            if (!(a5 == null || (cn9 = a5.c) == null)) {
                cn9.b = true;
            }
            if (realConnection != null) {
                realConnection.noNewExchanges$okhttp4_extension_release();
            }
            return true;
        }

        public static Route b(Route route, String str) {
            InetAddress inetAddress;
            Address address = route.address();
            String host = address.url().host();
            Proxy proxy = route.proxy();
            InetSocketAddress socketAddress = route.socketAddress();
            if (proxy.type() != Proxy.Type.DIRECT) {
                return route;
            }
            if (hel.d(str)) {
                inetAddress = InetAddress.getByAddress(host, hel.h(str));
            } else if (hel.f(str)) {
                inetAddress = InetAddress.getByName(str);
            } else {
                inetAddress = null;
            }
            return new Route(address, proxy, new InetSocketAddress(inetAddress, socketAddress.getPort()));
        }
    }
}
