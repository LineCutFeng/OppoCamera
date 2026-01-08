package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.util.Base64;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.platform.usercenter.tools.device.OpenIDHelper;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: AppUtils.java */
/* loaded from: classes3.dex */
public final class ugo {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadPoolExecutor f10804a = new ThreadPoolExecutor(0, 3, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(2048), new ThreadPoolExecutor.DiscardPolicy());
    public static String b = "phone";

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(android.content.Context r6, java.lang.String r7) {
        /*
            r0 = 0
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: NameNotFoundException -> 0x0015, Exception -> 0x000e
            r1 = 64
            android.content.pm.PackageInfo r6 = r6.getPackageInfo(r7, r1)     // Catch: NameNotFoundException -> 0x0015, Exception -> 0x000e
            android.content.pm.Signature[] r6 = r6.signatures     // Catch: NameNotFoundException -> 0x0015, Exception -> 0x000e
            goto L_0x001c
        L_0x000e:
            r6 = move-exception
            java.lang.String r7 = "1082"
            com.oplus.aiunit.vision.d65.d(r7, r6)
            goto L_0x001b
        L_0x0015:
            r6 = move-exception
            java.lang.String r7 = "1011"
            com.oplus.aiunit.vision.d65.d(r7, r6)
        L_0x001b:
            r6 = r0
        L_0x001c:
            if (r6 == 0) goto L_0x0064
            int r7 = r6.length
            if (r7 <= 0) goto L_0x0064
            r7 = 0
            r6 = r6[r7]
            java.lang.String r1 = "SHA1"
            byte[] r6 = r6.toByteArray()
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            if (r1 == 0) goto L_0x0064
            byte[] r6 = r1.digest(r6)     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            r1.<init>()     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            int r2 = r6.length     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
        L_0x003a:
            if (r7 >= r2) goto L_0x0052
            byte r3 = r6[r7]     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            r3 = r3 & 255(0xff, float:3.57E-43)
            r3 = r3 | 256(0x100, float:3.59E-43)
            java.lang.String r3 = java.lang.Integer.toHexString(r3)     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            r4 = 3
            r5 = 1
            java.lang.String r3 = r3.substring(r5, r4)     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            r1.append(r3)     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            int r7 = r7 + 1
            goto L_0x003a
        L_0x0052:
            java.lang.String r0 = r1.toString()     // Catch: NoSuchAlgorithmException -> 0x005e, Exception -> 0x0057
            goto L_0x0064
        L_0x0057:
            r6 = move-exception
            java.lang.String r7 = "1083"
            com.oplus.aiunit.vision.d65.d(r7, r6)
            goto L_0x0064
        L_0x005e:
            r6 = move-exception
            java.lang.String r7 = "1012"
            com.oplus.aiunit.vision.d65.d(r7, r6)
        L_0x0064:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ugo.a(android.content.Context, java.lang.String):java.lang.String");
    }

    public static String b(String str) {
        try {
            return new String(Base64.decode(str, 0));
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(android.content.SharedPreferences.Editor r4, com.oplus.aiunit.vision.dho r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "U3RkSWRBcHBLZXk="
            java.lang.String r0 = b(r0)
            java.lang.String r1 = r5.f3280a
            byte[] r1 = r1.getBytes()
            java.lang.String r2 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r2 = javax.crypto.Cipher.getInstance(r2)     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            javax.crypto.SecretKey r0 = com.oplus.aiunit.vision.eho.c(r0)     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            if (r0 != 0) goto L_0x0019
            goto L_0x0042
        L_0x0019:
            r3 = 1
            r2.init(r3, r0)     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            byte[] r0 = r2.doFinal(r1)     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            android.util.Pair r1 = new android.util.Pair     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            r3 = 2
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r3)     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            byte[] r2 = r2.getIV()     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            java.lang.String r2 = android.util.Base64.encodeToString(r2, r3)     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            r1.<init>(r0, r2)     // Catch: Exception -> 0x003c, InstantiationError -> 0x0034
            goto L_0x0043
        L_0x0034:
            java.lang.String r0 = "IDHelper"
            java.lang.String r1 = "1092"
            android.util.Log.e(r0, r1)
            goto L_0x0042
        L_0x003c:
            r0 = move-exception
            java.lang.String r1 = "1018"
            com.oplus.aiunit.vision.d65.d(r1, r0)
        L_0x0042:
            r1 = 0
        L_0x0043:
            if (r1 == 0) goto L_0x0058
            java.lang.Object r0 = r1.first
            java.lang.String r0 = (java.lang.String) r0
            r4.putString(r6, r0)
            long r5 = r5.b
            r4.putLong(r7, r5)
            java.lang.Object r5 = r1.second
            java.lang.String r5 = (java.lang.String) r5
            r4.putString(r8, r5)
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ugo.c(android.content.SharedPreferences$Editor, com.oplus.aiunit.vision.dho, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public static void d(SharedPreferences sharedPreferences, ConcurrentHashMap concurrentHashMap, String str, String str2) {
        if (!concurrentHashMap.containsKey(str)) {
            String string = sharedPreferences.getString(str, null);
            long j = sharedPreferences.getLong(str2, 0);
            if (string != null && j != 0) {
                concurrentHashMap.put(str, new dho(string, j));
            }
        }
    }

    public static void e(SharedPreferences sharedPreferences, ConcurrentHashMap concurrentHashMap, String str, String str2, String str3) {
        if (!concurrentHashMap.containsKey(str)) {
            String string = sharedPreferences.getString(str, null);
            long j = sharedPreferences.getLong(str2, 0);
            String string2 = sharedPreferences.getString(str3, null);
            if (string != null && j != 0 && string2 != null) {
                try {
                    byte[] b2 = eho.b(b("U3RkSWRBcHBLZXk="), string, string2);
                    if (b2 != null) {
                        concurrentHashMap.put(str, new dho(new String(b2, "ISO-8859-1"), j));
                    }
                } catch (UnsupportedEncodingException e) {
                    d65.d("1065", e);
                } catch (Exception e2) {
                    d65.d("1066", e2);
                }
            }
        }
    }

    public static long f(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 2015626:
                if (str.equals(OpenIDHelper.APID)) {
                    c = 0;
                    break;
                }
                break;
            case 2020431:
                if (str.equals(OpenIDHelper.AUID)) {
                    c = 1;
                    break;
                }
                break;
            case 2109804:
                if (str.equals(OpenIDHelper.DUID)) {
                    c = 2;
                    break;
                }
                break;
            case 2199177:
                if (str.equals(OpenIDHelper.GUID)) {
                    c = 3;
                    break;
                }
                break;
            case 2437505:
                if (str.equals(OpenIDHelper.OUID)) {
                    c = 4;
                    break;
                }
                break;
            case 572132464:
                if (str.equals("OUID_STATUS")) {
                    c = 5;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 3:
                return 259200000;
            case 1:
                return 604800000;
            case 2:
                return TextUtil.ONE_DAY;
            case 4:
            case 5:
                return SDKConfig.ACCOUNT_INTERVAL_TIME;
            default:
                return 0;
        }
    }

    public static ArrayList g(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 8) == 8) {
            arrayList.add(OpenIDHelper.OUID);
            arrayList.add("OUID_STATUS");
        }
        if ((i & 32) == 32 && !arrayList.contains("OUID_STATUS")) {
            arrayList.add("OUID_STATUS");
        }
        if ((i & 2) == 2) {
            arrayList.add(OpenIDHelper.AUID);
        }
        if ((i & 16) == 16) {
            arrayList.add(OpenIDHelper.GUID);
        }
        if ((i & 1) == 1) {
            arrayList.add(OpenIDHelper.APID);
        }
        if ((i & 4) == 4) {
            arrayList.add(OpenIDHelper.DUID);
        }
        return arrayList;
    }
}
