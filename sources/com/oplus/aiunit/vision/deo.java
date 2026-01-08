package com.oplus.aiunit.vision;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.oplus.log.Logger;
import com.oplus.log.Settings;
import com.oplus.log.env.oversea.AreaEnv;
import com.oplus.log.env.test.TestAreaEnv;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* compiled from: UrlProvider.java */
/* loaded from: classes.dex */
public final class deo {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f3234a = {97, 100, 102, 64, 115, 102, 83, 115, 40, 82, 92, 116, 127, 40, 32, 83, 92, 93, 85, 58, 68, 80, 44, 44};
    public static String b = "";
    public static String c;

    public static String a() {
        String str;
        try {
            str = TestAreaEnv.getHostTest();
        } catch (Throwable unused) {
            str = "";
        }
        try {
            if (Logger.isDebug()) {
                return str;
            }
            if (!kco.f()) {
                return g5j.a();
            }
            if (kco.e()) {
                return AreaEnv.getIndiaHost();
            }
            return AreaEnv.getSingaporeHost();
        } catch (Throwable th) {
            if (Logger.isDebug()) {
                Log.e("NearX-HLog", "makeUploadUrl-->" + th);
                th.printStackTrace();
            } else {
                Log.e("NearX-HLog", "makeUploadUrl--> Don't find AreaEnv class");
            }
            return "";
        }
    }

    public static String b(Settings.IOpenIdProvider iOpenIdProvider) {
        String str;
        String str2;
        String str3 = "";
        if (iOpenIdProvider == null) {
            return str3;
        }
        if (iOpenIdProvider.getGuid() == null) {
            str = str3;
        } else {
            str = iOpenIdProvider.getGuid();
        }
        if (iOpenIdProvider.getOuid() == null) {
            str2 = str3;
        } else {
            str2 = iOpenIdProvider.getOuid();
        }
        if (iOpenIdProvider.getDuid() != null) {
            str3 = iOpenIdProvider.getDuid();
        }
        return str + "/" + str2 + "/" + str3;
    }

    public static String c(String str) {
        try {
            if (TextUtils.isEmpty(b)) {
                b = "222%23" + gq1.b(str, f3234a);
            }
            if (TextUtils.isEmpty(b) || "222%23".equals(b)) {
                return str;
            }
            return b;
        } catch (Exception e) {
            if (!Logger.isDebug()) {
                return str;
            }
            e.printStackTrace();
            return str;
        }
    }

    public static String d(String str, String str2, Settings.IImeiProvider iImeiProvider, Settings.IOpenIdProvider iOpenIdProvider, String str3) {
        String str4;
        StringBuilder sb = new StringBuilder((a() + "/usertrace/log/business/config").replace("business", str));
        sb.append("?subType=");
        sb.append(str2);
        sb.append("&imei=");
        if (iImeiProvider == null) {
            str4 = "";
        } else {
            str4 = iImeiProvider.getImei();
        }
        sb.append(c(str4));
        sb.append("&openId=");
        sb.append(g(b(iOpenIdProvider)));
        sb.append("&tracePkg=");
        sb.append(str3);
        return sb.toString().replaceAll(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "_");
    }

    public static String e(String str, String str2, String str3, int i, String str4, String str5, Settings.IImeiProvider iImeiProvider, Settings.IOpenIdProvider iOpenIdProvider, String str6) {
        String str7;
        StringBuilder sb = new StringBuilder((a() + "/usertrace/log/business/upload").replace("business", str));
        sb.append("?traceId=");
        sb.append(str2);
        sb.append("&businessVersion=");
        sb.append(kco.b(kco.e));
        sb.append("&protocolVersion=3&errorCode=");
        sb.append(i);
        sb.append("&subType=");
        sb.append(str5);
        sb.append("&brand=");
        sb.append(zdo.c());
        sb.append("&model=");
        sb.append(Build.MODEL);
        sb.append("&osVersion=");
        sb.append(zdo.b());
        sb.append("&romVersion=");
        sb.append(zdo.a());
        sb.append("&androidVersion=");
        sb.append(Build.VERSION.RELEASE);
        sb.append("&imei=");
        if (iImeiProvider == null) {
            str7 = "";
        } else {
            str7 = iImeiProvider.getImei();
        }
        sb.append(c(str7));
        sb.append("&openId=");
        sb.append(g(b(iOpenIdProvider)));
        sb.append("&tracePkg=");
        sb.append(str6);
        if (!TextUtils.isEmpty(str3)) {
            sb.append("&fileName=");
            sb.append(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append("&errorMsg=");
            sb.append(str4);
        }
        return sb.toString().replaceAll(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, "_");
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x01b8  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x01f2 A[Catch: Exception -> 0x0312, TryCatch #5 {Exception -> 0x0312, blocks: (B:44:0x01c9, B:45:0x01ef, B:47:0x01f2, B:49:0x01fa, B:50:0x01ff, B:51:0x0210), top: B:65:0x01c9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x02c7  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x02d7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String f(java.lang.String r18, java.lang.String r19, java.lang.String r20, int r21, java.lang.String r22, java.lang.String r23, com.oplus.log.Settings.IImeiProvider r24, com.oplus.log.Settings.IOpenIdProvider r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, long r29, java.lang.String r31, java.lang.String r32, com.oplus.log.ISimpleLog r33) {
        /*
        // Method dump skipped, instructions count: 795
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.deo.f(java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, com.oplus.log.Settings$IImeiProvider, com.oplus.log.Settings$IOpenIdProvider, java.lang.String, java.lang.String, java.lang.String, long, java.lang.String, java.lang.String, com.oplus.log.ISimpleLog):java.lang.String");
    }

    public static String g(String str) {
        try {
            if (TextUtils.isEmpty(c)) {
                c = "222%23" + gq1.b(str, f3234a);
            }
            if (TextUtils.isEmpty(c) || "222%23".equals(c)) {
                return str;
            }
            return c;
        } catch (Exception e) {
            if (!Logger.isDebug()) {
                return str;
            }
            e.printStackTrace();
            return str;
        }
    }
}
