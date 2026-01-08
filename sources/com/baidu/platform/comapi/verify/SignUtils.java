package com.baidu.platform.comapi.verify;

import android.content.Context;
import android.content.pm.Signature;

/* loaded from: classes.dex */
public class SignUtils {

    /* renamed from: a  reason: collision with root package name */
    private static int f1173a = 621133959;

    private static int a(Context context) {
        Signature[] signatureArr;
        try {
            if (context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.hasMultipleSigners()) {
                signatureArr = context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.getApkContentsSigners();
            } else {
                signatureArr = context.getPackageManager().getPackageInfo("com.baidu.BaiduMap", 134217728).signingInfo.getSigningCertificateHistory();
            }
            return signatureArr[0].hashCode();
        } catch (Exception unused) {
            return 0;
        }
    }

    private static boolean b(Context context) {
        if (a(context) == f1173a) {
            return true;
        }
        return false;
    }

    public static boolean verifySign(Context context) {
        return b(context);
    }
}
