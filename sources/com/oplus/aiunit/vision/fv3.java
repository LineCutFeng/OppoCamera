package com.oplus.aiunit.vision;

import android.os.SystemClock;
import okhttp3.Interceptor;

/* compiled from: CloudTimeSyncInterceptor.java */
/* loaded from: classes6.dex */
public final class fv3 implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public static volatile long f4291a = Long.MAX_VALUE;
    public static volatile long b = 0;
    public static volatile long c = 0;
    public static volatile boolean d = false;

    public static synchronized long a() {
        synchronized (fv3.class) {
            if (!d) {
                el3.d("Interceptor.TimeSync", "CloudTimeSyncInterceptor return localTime");
                return System.currentTimeMillis();
            }
            return b + SystemClock.elapsedRealtime();
        }
    }

    public static synchronized void b(long j, long j2) {
        boolean z;
        synchronized (fv3.class) {
            boolean z2 = false;
            if (j2 <= f4291a) {
                z = true;
            } else {
                z = false;
            }
            if (j - c > 120000) {
                z2 = true;
            }
            el3.d("Interceptor.TimeSync", "CloudTimeSyncInterceptor durationTime:" + j2 + ", isMoreAccurate:" + z + ", currServerTime:" + j + ", lastSavedServerTime: " + c + ", isExpired:" + z2);
            if (z2 || z) {
                b = j - SystemClock.elapsedRealtime();
                c = j;
                if (j2 > 0) {
                    f4291a = j2;
                }
                d = true;
                el3.d("Interceptor.TimeSync", "CloudTimeSyncInterceptor refresh Time");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0082  */
    @Override // okhttp3.Interceptor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r12) {
        /*
            r11 = this;
            okhttp3.Request r11 = r12.request()
            long r0 = java.lang.System.nanoTime()
            okhttp3.Response r11 = r12.proceed(r11)
            long r2 = java.lang.System.nanoTime()
            long r2 = r2 - r0
            okhttp3.Headers r12 = r11.headers()
            if (r12 != 0) goto L_0x0018
            return r11
        L_0x0018:
            java.lang.String r0 = "Date"
            java.lang.String r12 = r12.get(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 == 0) goto L_0x0025
            return r11
        L_0x0025:
            java.util.TimeZone r0 = com.oplus.aiunit.vision.k0a.f6110a
            int r0 = r12.length()
            if (r0 != 0) goto L_0x002e
            goto L_0x007e
        L_0x002e:
            java.text.ParsePosition r0 = new java.text.ParsePosition
            r1 = 0
            r0.<init>(r1)
            com.oplus.aiunit.vision.k0a$a r4 = com.oplus.aiunit.vision.k0a.b
            java.lang.Object r4 = r4.get()
            java.text.DateFormat r4 = (java.text.DateFormat) r4
            java.util.Date r4 = r4.parse(r12, r0)
            int r5 = r0.getIndex()
            int r6 = r12.length()
            if (r5 != r6) goto L_0x004b
            goto L_0x007f
        L_0x004b:
            java.lang.String[] r4 = com.oplus.aiunit.vision.k0a.c
            monitor-enter(r4)
            int r5 = r4.length     // Catch: all -> 0x008a
            r6 = r1
        L_0x0050:
            if (r6 >= r5) goto L_0x007d
            java.text.DateFormat[] r7 = com.oplus.aiunit.vision.k0a.d     // Catch: all -> 0x008a
            r8 = r7[r6]     // Catch: all -> 0x008a
            if (r8 != 0) goto L_0x006a
            java.text.SimpleDateFormat r8 = new java.text.SimpleDateFormat     // Catch: all -> 0x008a
            java.lang.String[] r9 = com.oplus.aiunit.vision.k0a.c     // Catch: all -> 0x008a
            r9 = r9[r6]     // Catch: all -> 0x008a
            java.util.Locale r10 = java.util.Locale.US     // Catch: all -> 0x008a
            r8.<init>(r9, r10)     // Catch: all -> 0x008a
            java.util.TimeZone r9 = com.oplus.aiunit.vision.k0a.f6110a     // Catch: all -> 0x008a
            r8.setTimeZone(r9)     // Catch: all -> 0x008a
            r7[r6] = r8     // Catch: all -> 0x008a
        L_0x006a:
            r0.setIndex(r1)     // Catch: all -> 0x008a
            java.util.Date r7 = r8.parse(r12, r0)     // Catch: all -> 0x008a
            int r8 = r0.getIndex()     // Catch: all -> 0x008a
            if (r8 == 0) goto L_0x007a
            monitor-exit(r4)     // Catch: all -> 0x008a
            r4 = r7
            goto L_0x007f
        L_0x007a:
            int r6 = r6 + 1
            goto L_0x0050
        L_0x007d:
            monitor-exit(r4)     // Catch: all -> 0x008a
        L_0x007e:
            r4 = 0
        L_0x007f:
            if (r4 != 0) goto L_0x0082
            goto L_0x0089
        L_0x0082:
            long r0 = r4.getTime()
            b(r0, r2)
        L_0x0089:
            return r11
        L_0x008a:
            r11 = move-exception
            monitor-exit(r4)     // Catch: all -> 0x008a
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fv3.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
