package com.baidu.sec.privacy.f;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.sec.privacy.d.a;
import com.videoeditor.requestconverter.utils.TextUtil;

/* compiled from: PrvMethodHelper.java */
/* loaded from: classes.dex */
public class f {
    public static boolean a(Context context, int i) {
        if (!a.b(i)) {
            return false;
        }
        return b(context, i);
    }

    public static boolean b(Context context, int i) {
        if (a.a(i)) {
            return true;
        }
        return c.d(context);
    }

    public static int a(Context context, int i, String str, int i2, boolean z, com.baidu.sec.privacy.e.d.a<Integer> aVar, Object... objArr) {
        int a2;
        try {
            if (!a.b(i)) {
                return i2;
            }
            String str2 = i + "";
            if (!TextUtils.isEmpty(str)) {
                str2 = str2 + Base64.encodeToString(str.getBytes(), 0);
            }
            if (!a(str2)) {
                if (a.a(str2) && (a2 = a.a(str2, i2)) != i2) {
                    return a2;
                }
                if (!b(context, i)) {
                    return a(context, i2, z);
                }
                int intValue = aVar.a(str, objArr).intValue();
                if (intValue != i2) {
                    a.b(str2, intValue);
                }
                return intValue;
            } else if (b(context, i)) {
                int intValue2 = aVar.a(str, objArr).intValue();
                if (intValue2 == i2) {
                    return a.a(str2) ? a.a(str2, i2) : i2;
                }
                a.b(str2, intValue2);
                return intValue2;
            } else if (!a.a(str2)) {
                return a(context, i2, z);
            } else {
                int a3 = a.a(str2, i2);
                return a3 == i2 ? a(context, i2, z) : a3;
            }
        } catch (Throwable th) {
            c.a(th);
            return i2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0032 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0008, B:11:0x0016, B:14:0x001d, B:16:0x0032, B:17:0x0049, B:19:0x004f, B:21:0x0055, B:25:0x0062, B:27:0x0068, B:29:0x0074, B:31:0x0078, B:34:0x007f, B:36:0x0085, B:38:0x0091, B:40:0x0097, B:43:0x009d, B:45:0x00a1, B:47:0x00a7, B:49:0x00b1, B:52:0x00b7), top: B:56:0x0008 }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004f A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0008, B:11:0x0016, B:14:0x001d, B:16:0x0032, B:17:0x0049, B:19:0x004f, B:21:0x0055, B:25:0x0062, B:27:0x0068, B:29:0x0074, B:31:0x0078, B:34:0x007f, B:36:0x0085, B:38:0x0091, B:40:0x0097, B:43:0x009d, B:45:0x00a1, B:47:0x00a7, B:49:0x00b1, B:52:0x00b7), top: B:56:0x0008 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x007d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(android.content.Context r6, int r7, java.lang.String r8, boolean r9, com.baidu.sec.privacy.e.d.a<java.lang.String> r10, java.lang.Object... r11) {
        /*
            r0 = 64
            r1 = 0
            java.lang.String r2 = ""
            r3 = 1
            if (r7 != r0) goto L_0x0013
            boolean r0 = com.baidu.sec.privacy.d.a.b()     // Catch: all -> 0x0010
            if (r0 == 0) goto L_0x0013
            r0 = r1
            goto L_0x0014
        L_0x0010:
            r6 = move-exception
            goto L_0x00bc
        L_0x0013:
            r0 = r3
        L_0x0014:
            if (r0 == 0) goto L_0x001d
            boolean r4 = com.baidu.sec.privacy.d.a.b(r7)     // Catch: all -> 0x0010
            if (r4 != 0) goto L_0x001d
            return r2
        L_0x001d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0010
            r4.<init>()     // Catch: all -> 0x0010
            r4.append(r7)     // Catch: all -> 0x0010
            r4.append(r2)     // Catch: all -> 0x0010
            java.lang.String r4 = r4.toString()     // Catch: all -> 0x0010
            boolean r5 = android.text.TextUtils.isEmpty(r8)     // Catch: all -> 0x0010
            if (r5 != 0) goto L_0x0049
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0010
            r5.<init>()     // Catch: all -> 0x0010
            r5.append(r4)     // Catch: all -> 0x0010
            byte[] r4 = r8.getBytes()     // Catch: all -> 0x0010
            java.lang.String r1 = android.util.Base64.encodeToString(r4, r1)     // Catch: all -> 0x0010
            r5.append(r1)     // Catch: all -> 0x0010
            java.lang.String r4 = r5.toString()     // Catch: all -> 0x0010
        L_0x0049:
            boolean r1 = a(r4)     // Catch: all -> 0x0010
            if (r1 != 0) goto L_0x007d
            boolean r1 = com.baidu.sec.privacy.d.a.a(r4)     // Catch: all -> 0x0010
            if (r1 == 0) goto L_0x0060
            java.lang.String r1 = com.baidu.sec.privacy.d.a.a(r4, r2)     // Catch: all -> 0x0010
            boolean r5 = android.text.TextUtils.isEmpty(r1)     // Catch: all -> 0x0010
            if (r5 != 0) goto L_0x0060
            return r1
        L_0x0060:
            if (r0 == 0) goto L_0x0066
            boolean r3 = b(r6, r7)     // Catch: all -> 0x0010
        L_0x0066:
            if (r3 == 0) goto L_0x0078
            java.lang.Object r6 = r10.a(r8, r11)     // Catch: all -> 0x0010
            java.lang.String r6 = (java.lang.String) r6     // Catch: all -> 0x0010
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: all -> 0x0010
            if (r7 != 0) goto L_0x0077
            com.baidu.sec.privacy.d.a.b(r4, r6)     // Catch: all -> 0x0010
        L_0x0077:
            return r6
        L_0x0078:
            java.lang.String r6 = a(r6, r9)     // Catch: all -> 0x0010
            return r6
        L_0x007d:
            if (r0 == 0) goto L_0x0083
            boolean r3 = b(r6, r7)     // Catch: all -> 0x0010
        L_0x0083:
            if (r3 == 0) goto L_0x00a1
            java.lang.Object r6 = r10.a(r8, r11)     // Catch: all -> 0x0010
            java.lang.String r6 = (java.lang.String) r6     // Catch: all -> 0x0010
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch: all -> 0x0010
            if (r7 == 0) goto L_0x009d
            boolean r6 = com.baidu.sec.privacy.d.a.a(r4)     // Catch: all -> 0x0010
            if (r6 == 0) goto L_0x009c
            java.lang.String r6 = com.baidu.sec.privacy.d.a.a(r4, r2)     // Catch: all -> 0x0010
            return r6
        L_0x009c:
            return r2
        L_0x009d:
            com.baidu.sec.privacy.d.a.b(r4, r6)     // Catch: all -> 0x0010
            return r6
        L_0x00a1:
            boolean r7 = com.baidu.sec.privacy.d.a.a(r4)     // Catch: all -> 0x0010
            if (r7 == 0) goto L_0x00b7
            java.lang.String r7 = com.baidu.sec.privacy.d.a.a(r4, r2)     // Catch: all -> 0x0010
            boolean r8 = android.text.TextUtils.isEmpty(r7)     // Catch: all -> 0x0010
            if (r8 == 0) goto L_0x00b6
            java.lang.String r6 = a(r6, r9)     // Catch: all -> 0x0010
            return r6
        L_0x00b6:
            return r7
        L_0x00b7:
            java.lang.String r6 = a(r6, r9)     // Catch: all -> 0x0010
            return r6
        L_0x00bc:
            com.baidu.sec.privacy.f.c.a(r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.sec.privacy.f.f.a(android.content.Context, int, java.lang.String, boolean, com.baidu.sec.privacy.e.d.a, java.lang.Object[]):java.lang.String");
    }

    public static String a(Context context, int i, boolean z, com.baidu.sec.privacy.e.d.a<String> aVar, Object... objArr) {
        return a(context, i, null, z, aVar, objArr);
    }

    public static boolean a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("la_in");
        return System.currentTimeMillis() - a.a(sb.toString(), 0L) >= TextUtil.ONE_DAY;
    }

    public static String a(Context context, boolean z) {
        if (!z) {
            return "";
        }
        return !c.c(context) ? "-1000" : "-1001";
    }

    public static int a(Context context, int i, boolean z) {
        if (!z) {
            return i;
        }
        return !c.c(context) ? -1000 : -1001;
    }
}
