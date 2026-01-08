package com.oplus.aiunit.vision;

import android.content.Context;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CertParameters;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: CertUtil.java */
/* loaded from: classes.dex */
public final class m93 {
    public static boolean a(CertParameters certParameters) {
        try {
            CertParameters.TrustCAListEnum trustCAListEnum = certParameters.b;
            CertParameters.TrustCAListEnum trustCAListEnum2 = CertParameters.TrustCAListEnum.OPLUS_LIST;
            X509Certificate x509Certificate = certParameters.c;
            if (trustCAListEnum == trustCAListEnum2) {
                return b(certParameters.f473a, x509Certificate);
            }
            X509Certificate[] x509CertificateArr = {x509Certificate};
            if (trustCAListEnum == CertParameters.TrustCAListEnum.SYSTEM_LIST) {
                return f(null, x509CertificateArr);
            }
            if (trustCAListEnum != CertParameters.TrustCAListEnum.THIRD_PARTY_LIST) {
                return false;
            }
            throw new InvalidArgumentException("No third-party root certificate is set");
        } catch (InvalidArgumentException | IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e) {
            throw new EncryptException(e);
        }
    }

    public static boolean b(Context context, X509Certificate x509Certificate) {
        boolean z;
        try {
            if (b05.a(x509Certificate)) {
                try {
                    try {
                        x509Certificate.checkValidity();
                        z = true;
                    } catch (CertificateExpiredException | CertificateNotYetValidException e) {
                        e.printStackTrace();
                        z = false;
                    }
                    if (z) {
                        return true;
                    }
                } catch (InvalidArgumentException e2) {
                    throw new EncryptException(e2);
                }
            }
            return false;
        } catch (TAInterfaceException unused) {
            a0c.a("CertUtil", "checkOplusCert unable to request ta to verify the certificate chain.");
            if (context != null) {
                InputStream open = context.getAssets().open("crypto_android_sdk/oplus_prod_cert_chain/OPlus_Global_Root_CA_E1.pem");
                X509Certificate c = c(open);
                open.close();
                InputStream open2 = context.getAssets().open("crypto_android_sdk/oplus_prod_cert_chain/OPlus_Device_CA_E1.pem");
                X509Certificate c2 = c(open2);
                open2.close();
                InputStream open3 = context.getAssets().open("crypto_android_sdk/oplus_prod_cert_chain/OPlus_Service_CA_E1.pem");
                X509Certificate c3 = c(open3);
                open3.close();
                X509Certificate[] x509CertificateArr = {c};
                X509Certificate[] x509CertificateArr2 = {x509Certificate, c2, c3};
                KeyStore instance = KeyStore.getInstance(KeyStore.getDefaultType());
                instance.load(null);
                instance.setCertificateEntry("user:1", x509CertificateArr[0]);
                return f(instance, x509CertificateArr2);
            }
            throw new InvalidArgumentException("context is null");
        }
    }

    public static X509Certificate c(InputStream inputStream) {
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(inputStream);
    }

    public static X509Certificate d(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        X509Certificate c = c(byteArrayInputStream);
        byteArrayInputStream.close();
        return c;
    }

    public static String e(X509Certificate x509Certificate) {
        try {
            Matcher matcher = Pattern.compile("(?:^|,\\s?)(?:CN=(?<val>\"(?:[^\"]|\"\")+\"|[^,]+))").matcher(x509Certificate.getSubjectX500Principal().getName());
            if (matcher.find()) {
                return matcher.group(1);
            }
            return null;
        } catch (InvalidArgumentException e) {
            throw new EncryptException(e);
        }
    }

    public static boolean f(KeyStore keyStore, X509Certificate[] x509CertificateArr) {
        TrustManagerFactory instance = TrustManagerFactory.getInstance("X509");
        instance.init(keyStore);
        try {
            ((X509TrustManager) instance.getTrustManagers()[0]).checkServerTrusted(x509CertificateArr, "RSA");
            return true;
        } catch (CertificateException e) {
            a0c.a("CertUtil", "verityCert e = " + e.toString());
            e.printStackTrace();
            return false;
        }
    }
}
