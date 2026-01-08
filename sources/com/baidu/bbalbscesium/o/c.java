package com.baidu.bbalbscesium.o;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.IOException;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final boolean f545a = false;
    private static final String b = "Util";

    private c() {
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.io.File r5) {
        /*
            r0 = 0
            java.io.FileReader r1 = new java.io.FileReader     // Catch: Exception -> 0x002b, all -> 0x0029
            r1.<init>(r5)     // Catch: Exception -> 0x002b, all -> 0x0029
            r5 = 8192(0x2000, float:1.148E-41)
            char[] r5 = new char[r5]     // Catch: Exception -> 0x0027, all -> 0x003b
            java.io.CharArrayWriter r2 = new java.io.CharArrayWriter     // Catch: Exception -> 0x0027, all -> 0x003b
            r2.<init>()     // Catch: Exception -> 0x0027, all -> 0x003b
        L_0x000f:
            int r3 = r1.read(r5)     // Catch: Exception -> 0x0027, all -> 0x003b
            if (r3 <= 0) goto L_0x001a
            r4 = 0
            r2.write(r5, r4, r3)     // Catch: Exception -> 0x0027, all -> 0x003b
            goto L_0x000f
        L_0x001a:
            java.lang.String r5 = r2.toString()     // Catch: Exception -> 0x0027, all -> 0x003b
            r1.close()     // Catch: Exception -> 0x0022
            goto L_0x0026
        L_0x0022:
            r0 = move-exception
            a(r0)
        L_0x0026:
            return r5
        L_0x0027:
            r5 = move-exception
            goto L_0x002d
        L_0x0029:
            r5 = move-exception
            goto L_0x003d
        L_0x002b:
            r5 = move-exception
            r1 = r0
        L_0x002d:
            a(r5)     // Catch: all -> 0x003b
            if (r1 == 0) goto L_0x003a
            r1.close()     // Catch: Exception -> 0x0036
            goto L_0x003a
        L_0x0036:
            r5 = move-exception
            a(r5)
        L_0x003a:
            return r0
        L_0x003b:
            r5 = move-exception
            r0 = r1
        L_0x003d:
            if (r0 == 0) goto L_0x0047
            r0.close()     // Catch: Exception -> 0x0043
            goto L_0x0047
        L_0x0043:
            r0 = move-exception
            a(r0)
        L_0x0047:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.bbalbscesium.o.c.a(java.io.File):java.lang.String");
    }

    public static String a(byte[] bArr, String str, boolean z) {
        return com.baidu.bbalbscesium.m.c.a(bArr, str, z);
    }

    public static String a(byte[] bArr, boolean z) {
        return com.baidu.bbalbscesium.m.c.a(bArr, z);
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                a(e);
            }
        }
    }

    public static void a(Throwable th) {
    }

    public static boolean a(Context context, String str) {
        for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningServices(100)) {
            if (runningServiceInfo.pid == Process.myPid() && !TextUtils.equals(runningServiceInfo.service.getClassName(), str)) {
                return true;
            }
        }
        return false;
    }
}
