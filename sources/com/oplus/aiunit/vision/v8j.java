package com.oplus.aiunit.vision;

import android.net.SSLSessionCache;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.Arrays;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SSLHelper.kt */
/* loaded from: classes11.dex */
public final class v8j {
    public static SSLSocketFactory a(X509TrustManager x509TrustManager, SSLSessionCache sSLSessionCache) {
        Intrinsics.checkParameterIsNotNull(x509TrustManager, "trustManager");
        SSLContext instance = SSLContext.getInstance("TLS");
        instance.init(null, new TrustManager[]{x509TrustManager}, null);
        Intrinsics.checkExpressionValueIsNotNull(instance, "sslContext");
        SSLSessionContext clientSessionContext = instance.getClientSessionContext();
        Intrinsics.checkExpressionValueIsNotNull(clientSessionContext, "sslContext.clientSessionContext");
        clientSessionContext.setSessionCacheSize(0);
        SSLSessionContext clientSessionContext2 = instance.getClientSessionContext();
        Intrinsics.checkExpressionValueIsNotNull(clientSessionContext2, "sslContext.clientSessionContext");
        clientSessionContext2.setSessionTimeout(604800);
        if (sSLSessionCache != null) {
            try {
                SSLSessionCache.class.getMethod("install", SSLSessionCache.class, SSLContext.class).invoke(null, sSLSessionCache, instance);
            } catch (Exception unused) {
            }
            i0c.b(tmm.f10424a, "RequestNet", "session saved!", null, 12);
        }
        return instance.getSocketFactory();
    }

    public static X509TrustManager b() {
        try {
            TrustManagerFactory instance = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            Intrinsics.checkExpressionValueIsNotNull(instance, "TrustManagerFactory.getI…Algorithm()\n            )");
            instance.init((KeyStore) null);
            TrustManager[] trustManagers = instance.getTrustManagers();
            Intrinsics.checkExpressionValueIsNotNull(trustManagers, "trustManagerFactory.trustManagers");
            boolean z = true;
            if (trustManagers.length != 1 || !(trustManagers[0] instanceof X509TrustManager)) {
                z = false;
            }
            if (z) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager != null) {
                    return (X509TrustManager) trustManager;
                }
                throw new TypeCastException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            }
            StringBuilder sb = new StringBuilder("Unexpected default trust managers:");
            String arrays = Arrays.toString(trustManagers);
            Intrinsics.checkExpressionValueIsNotNull(arrays, "java.util.Arrays.toString(this)");
            sb.append(arrays);
            throw new IllegalStateException(sb.toString().toString());
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }
}
