package com.baidu.lbsapi.auth;

import android.content.Context;
import com.google.common.base.Ascii;
import com.oplus.aiunit.vision.fq;
import com.oplus.aiunit.vision.o58;
import com.oplus.backup.sdk.common.utils.Constants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.Locale;

/* loaded from: classes.dex */
class d {

    /* loaded from: classes.dex */
    public static class a {
        public static String a(byte[] bArr) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
            StringBuilder sb = new StringBuilder(bArr.length * 2);
            for (int i = 0; i < bArr.length; i++) {
                sb.append(cArr[(bArr[i] & 240) >> 4]);
                sb.append(cArr[bArr[i] & Ascii.SI]);
            }
            return sb.toString();
        }
    }

    public static String a() {
        return Locale.getDefault().getLanguage();
    }

    public static String[] b(Context context) {
        String packageName = context.getPackageName();
        String[] b = b(context, packageName);
        if (b == null || b.length <= 0) {
            return null;
        }
        int length = b.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = o58.a(new StringBuilder(), b[i], Constants.DataMigration.SPLIT_TAG, packageName);
            if (b.f547a) {
                b.a("mcode" + strArr[i]);
            }
        }
        return strArr;
    }

    public static String a(Context context) {
        String packageName = context.getPackageName();
        return fq.a(a(context, packageName), Constants.DataMigration.SPLIT_TAG, packageName);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0081 A[LOOP:0: B:18:0x0081->B:27:0x00a1, LOOP_START, PHI: r1 
      PHI: (r1v1 int) = (r1v0 int), (r1v2 int) binds: [B:17:0x007f, B:27:0x00a1] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String a(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.String r0 = "getFingerPrint："
            r1 = 0
            android.content.pm.PackageManager r2 = r4.getPackageManager()     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            r3 = 134217728(0x8000000, float:3.85186E-34)
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r5, r3)     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            android.content.pm.SigningInfo r2 = r2.signingInfo     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            if (r2 != 0) goto L_0x001e
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            r2 = 64
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r5, r2)     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            android.content.pm.Signature[] r4 = r4.signatures     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            goto L_0x0041
        L_0x001e:
            boolean r2 = r2.hasMultipleSigners()     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            if (r2 == 0) goto L_0x0033
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r5, r3)     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            android.content.pm.SigningInfo r4 = r4.signingInfo     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            android.content.pm.Signature[] r4 = r4.getApkContentsSigners()     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            goto L_0x0041
        L_0x0033:
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            android.content.pm.PackageInfo r4 = r4.getPackageInfo(r5, r3)     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            android.content.pm.SigningInfo r4 = r4.signingInfo     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            android.content.pm.Signature[] r4 = r4.getSigningCertificateHistory()     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
        L_0x0041:
            java.lang.String r5 = "X.509"
            java.security.cert.CertificateFactory r5 = java.security.cert.CertificateFactory.getInstance(r5)     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            r4 = r4[r1]     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            byte[] r4 = r4.toByteArray()     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            r2.<init>(r4)     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            java.security.cert.Certificate r4 = r5.generateCertificate(r2)     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            java.lang.String r4 = a(r4)     // Catch: NameNotFoundException -> 0x0064, CertificateException -> 0x005d
            goto L_0x007a
        L_0x005d:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r0)
            goto L_0x006a
        L_0x0064:
            r4 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r0)
        L_0x006a:
            java.lang.String r4 = r4.toString()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            com.baidu.lbsapi.auth.b.a(r4)
            java.lang.String r4 = ""
        L_0x007a:
            java.lang.StringBuffer r5 = new java.lang.StringBuffer
            r5.<init>()
            if (r4 == 0) goto L_0x00a4
        L_0x0081:
            int r0 = r4.length()
            if (r1 >= r0) goto L_0x00a4
            char r0 = r4.charAt(r1)
            r5.append(r0)
            if (r1 <= 0) goto L_0x00a1
            int r0 = r1 % 2
            r2 = 1
            if (r0 != r2) goto L_0x00a1
            int r0 = r4.length()
            int r0 = r0 - r2
            if (r1 >= r0) goto L_0x00a1
            java.lang.String r0 = ":"
            r5.append(r0)
        L_0x00a1:
            int r1 = r1 + 1
            goto L_0x0081
        L_0x00a4:
            java.lang.String r4 = r5.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.d.a(android.content.Context, java.lang.String):java.lang.String");
    }

    public static String a(X509Certificate x509Certificate) {
        try {
            return a.a(a(x509Certificate.getEncoded()));
        } catch (CertificateEncodingException e) {
            b.a("getFingerprintAs：" + e.toString());
            return null;
        }
    }

    public static byte[] a(byte[] bArr) {
        try {
            return MessageDigest.getInstance("SHA1").digest(bArr);
        } catch (NoSuchAlgorithmException e) {
            b.a("generateSHA1：" + e.toString());
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0089  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String[] b(android.content.Context r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "getFingerPrint："
            r1 = 0
            r2 = 0
            android.content.pm.PackageManager r3 = r7.getPackageManager()     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            r4 = 134217728(0x8000000, float:3.85186E-34)
            android.content.pm.PackageInfo r3 = r3.getPackageInfo(r8, r4)     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            android.content.pm.SigningInfo r3 = r3.signingInfo     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            if (r3 != 0) goto L_0x001f
            android.content.pm.PackageManager r7 = r7.getPackageManager()     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            r3 = 64
            android.content.pm.PackageInfo r7 = r7.getPackageInfo(r8, r3)     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            android.content.pm.Signature[] r7 = r7.signatures     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            goto L_0x002e
        L_0x001f:
            boolean r7 = r3.hasMultipleSigners()     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            if (r7 == 0) goto L_0x002a
            android.content.pm.Signature[] r7 = r3.getApkContentsSigners()     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            goto L_0x002e
        L_0x002a:
            android.content.pm.Signature[] r7 = r3.getSigningCertificateHistory()     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
        L_0x002e:
            if (r7 == 0) goto L_0x005e
            int r8 = r7.length     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            if (r8 <= 0) goto L_0x005e
            int r8 = r7.length     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            java.lang.String[] r8 = new java.lang.String[r8]     // Catch: NameNotFoundException -> 0x0068, CertificateException -> 0x0060
            r3 = r1
        L_0x0037:
            int r4 = r7.length     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            if (r3 >= r4) goto L_0x007d
            java.lang.String r4 = "X.509"
            java.security.cert.CertificateFactory r4 = java.security.cert.CertificateFactory.getInstance(r4)     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            r6 = r7[r3]     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            byte[] r6 = r6.toByteArray()     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            r5.<init>(r6)     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            java.security.cert.Certificate r4 = r4.generateCertificate(r5)     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            java.lang.String r4 = a(r4)     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            r8[r3] = r4     // Catch: NameNotFoundException -> 0x005c, CertificateException -> 0x005a
            int r3 = r3 + 1
            goto L_0x0037
        L_0x005a:
            r7 = move-exception
            goto L_0x0062
        L_0x005c:
            r7 = move-exception
            goto L_0x006a
        L_0x005e:
            r8 = r2
            goto L_0x007d
        L_0x0060:
            r7 = move-exception
            r8 = r2
        L_0x0062:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
            goto L_0x006f
        L_0x0068:
            r7 = move-exception
            r8 = r2
        L_0x006a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r0)
        L_0x006f:
            java.lang.String r7 = r7.toString()
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            com.baidu.lbsapi.auth.b.a(r7)
        L_0x007d:
            if (r8 == 0) goto L_0x00c1
            int r7 = r8.length
            if (r7 <= 0) goto L_0x00c1
            int r7 = r8.length
            java.lang.String[] r2 = new java.lang.String[r7]
            r7 = r1
        L_0x0086:
            int r0 = r8.length
            if (r7 >= r0) goto L_0x00c1
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            r3 = r1
        L_0x008f:
            r4 = r8[r7]
            if (r4 == 0) goto L_0x00b8
            int r4 = r4.length()
            if (r3 >= r4) goto L_0x00b8
            r4 = r8[r7]
            char r4 = r4.charAt(r3)
            r0.append(r4)
            int r4 = r3 % 2
            r5 = 1
            if (r4 != r5) goto L_0x00b5
            r4 = r8[r7]
            int r4 = r4.length()
            int r4 = r4 - r5
            if (r3 >= r4) goto L_0x00b5
            java.lang.String r4 = ":"
            r0.append(r4)
        L_0x00b5:
            int r3 = r3 + 1
            goto L_0x008f
        L_0x00b8:
            java.lang.String r0 = r0.toString()
            r2[r7] = r0
            int r7 = r7 + 1
            goto L_0x0086
        L_0x00c1:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.d.b(android.content.Context, java.lang.String):java.lang.String[]");
    }
}
