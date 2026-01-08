package com.oplus.aiunit.vision;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: AcRetrofitManager.java */
/* loaded from: classes6.dex */
public final class zr implements X509TrustManager {
    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        for (X509Certificate x509Certificate : x509CertificateArr) {
            s58.E("AcIntercept.RetrofitMgr", "Chain All Count:" + x509CertificateArr.length + ", Subject: " + x509Certificate.getSubjectDN().getName() + ", issuer: " + x509Certificate.getIssuerDN().getName() + ", not before Date: " + x509Certificate.getNotBefore() + ", not after Data: " + x509Certificate.getNotAfter());
            try {
                x509Certificate.checkValidity();
                TrustManagerFactory instance = TrustManagerFactory.getInstance("X509");
                instance.init((KeyStore) null);
                for (TrustManager trustManager : instance.getTrustManagers()) {
                    ((X509TrustManager) trustManager).checkServerTrusted(x509CertificateArr, str);
                }
            } catch (KeyStoreException e) {
                s58.w("AcIntercept.RetrofitMgr", "checkServerTrusted error: " + e.getMessage());
                throw new RuntimeException(e);
            } catch (NoSuchAlgorithmException e2) {
                s58.w("AcIntercept.RetrofitMgr", "checkServerTrusted error: " + e2.getMessage());
                throw new RuntimeException(e2);
            } catch (CertificateExpiredException unused) {
                s58.E("AcIntercept.RetrofitMgr", "CertificateExpiredException!!!!!!!!!!!!!!");
                throw new RuntimeException("CertificateExpiredException");
            } catch (CertificateNotYetValidException unused2) {
                s58.E("AcIntercept.RetrofitMgr", "CertificateNotYetValidException!!!!!!!!!!!");
                throw new RuntimeException("CertificateNotYetValidException");
            }
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }
}
