package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;

/* compiled from: CertUtils.java */
/* loaded from: classes9.dex */
public final class n93 {
    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0".concat(hexString);
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase());
            if (i < bArr.length - 1) {
                sb.append(COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR);
            }
        }
        return sb.toString();
    }

    public static String b(byte[] bArr) {
        X509Certificate x509Certificate;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            CertificateFactory instance = CertificateFactory.getInstance("X509");
            if (instance != null) {
                try {
                    x509Certificate = (X509Certificate) instance.generateCertificate(byteArrayInputStream);
                } catch (Exception e) {
                    mq1.b("getCertAlgorithm, generateCertificate, e:", e, "CertUtils", null);
                    return "";
                }
            } else {
                x509Certificate = null;
            }
            try {
                MessageDigest instance2 = MessageDigest.getInstance("SHA1");
                if (x509Certificate != null) {
                    return a(instance2.digest(x509Certificate.getEncoded()));
                }
                return "";
            } catch (NoSuchAlgorithmException e2) {
                kg8.o("CertUtils", "getCertAlgorithm, e1:" + e2, null);
                return "";
            } catch (CertificateEncodingException e3) {
                kg8.o("CertUtils", "getCertAlgorithm, e:" + e3, null);
                return "";
            }
        } catch (Exception e4) {
            mq1.b("getCertAlgorithm, CertificateFactory.getInstance, e:", e4, "CertUtils", null);
            return "";
        }
    }

    public static String[] c(Context context, String str) {
        PackageInfo packageInfo;
        SigningInfo signingInfo = null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str, 134217728);
        } catch (PackageManager.NameNotFoundException e) {
            kg8.l("CertUtils", 3, "[getPackageSigningInfo] exception:" + e.getMessage(), null);
            packageInfo = null;
        }
        if (packageInfo != null) {
            signingInfo = packageInfo.signingInfo;
        }
        int i = 0;
        if (signingInfo == null) {
            return new String[0];
        }
        if (signingInfo.hasMultipleSigners()) {
            Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
            kg8.A("CertUtils", "has multiple signers");
            int length = apkContentsSigners.length;
            String[] strArr = new String[length];
            for (int i2 = 0; i2 < apkContentsSigners.length; i2++) {
                strArr[i2] = b(apkContentsSigners[i2].toByteArray());
            }
            Arrays.sort(strArr);
            StringBuilder sb = new StringBuilder();
            while (i < length) {
                if (i != length - 1) {
                    sb.append(strArr[i]);
                    sb.append(EventType.EventAssociationExtra.JOINT);
                } else {
                    sb.append(strArr[i]);
                }
                i++;
            }
            return new String[]{sb.toString()};
        }
        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
        String[] strArr2 = new String[signingCertificateHistory.length];
        while (i < signingCertificateHistory.length) {
            strArr2[i] = b(signingCertificateHistory[i].toByteArray());
            i++;
        }
        return strArr2;
    }
}
