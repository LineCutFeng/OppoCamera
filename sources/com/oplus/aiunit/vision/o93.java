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
/* loaded from: classes11.dex */
public final class o93 {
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

    public static String b(Context context, String str, String str2) {
        PackageInfo packageInfo;
        SigningInfo signingInfo = null;
        try {
            packageInfo = context.getPackageManager().getPackageInfo(str2, 134217728);
        } catch (PackageManager.NameNotFoundException e) {
            soe.c("get packageInfo exception " + e.getMessage());
            packageInfo = null;
        }
        if (packageInfo != null) {
            signingInfo = packageInfo.signingInfo;
        }
        if (signingInfo == null) {
            return "";
        }
        Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
        if (apkContentsSigners.length == 1) {
            return c(str, apkContentsSigners[0].toByteArray());
        }
        if (!signingInfo.hasMultipleSigners()) {
            return c(str, apkContentsSigners[0].toByteArray());
        }
        int length = apkContentsSigners.length;
        String[] strArr = new String[length];
        for (int i = 0; i < apkContentsSigners.length; i++) {
            strArr[i] = c(str, apkContentsSigners[i].toByteArray());
        }
        Arrays.sort(strArr);
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < length; i2++) {
            if (i2 != length - 1) {
                sb.append(strArr[i2]);
                sb.append(EventType.EventAssociationExtra.JOINT);
            } else {
                sb.append(strArr[i2]);
            }
        }
        return sb.toString();
    }

    public static String c(String str, byte[] bArr) {
        CertificateFactory certificateFactory;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        X509Certificate x509Certificate = null;
        try {
            certificateFactory = CertificateFactory.getInstance("X509");
        } catch (Exception e) {
            soe.c("get instance of CertificateFactory exception " + e.getMessage());
            certificateFactory = null;
        }
        if (certificateFactory != null) {
            try {
                x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
            } catch (Exception e2) {
                soe.c("get X509Certificate from CertificateFactory exception " + e2.getMessage());
            }
        }
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            if (x509Certificate != null) {
                return a(instance.digest(x509Certificate.getEncoded()));
            }
        } catch (NoSuchAlgorithmException | CertificateEncodingException e3) {
            soe.c("getHexStringCertificate from X509Certificate exception " + e3.getMessage());
        }
        return "";
    }
}
