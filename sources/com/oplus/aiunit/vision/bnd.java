package com.oplus.aiunit.vision;

import android.os.SystemClock;
import com.oplus.channel.client.utils.Constants;
import com.oplus.nearx.track.internal.common.ntp.TimeStamp;
import java.net.InetAddress;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NtpHelper.kt */
/* loaded from: classes11.dex */
public final class bnd {

    /* renamed from: a  reason: collision with root package name */
    public static volatile a f2443a = null;
    public static volatile long b = 0;
    public static volatile boolean c = false;
    public static volatile String d = "pool.ntp.org";
    public static final bnd e = new bnd();

    /* compiled from: NtpHelper.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f2444a;
        public final long b;

        public a(long j, long j2) {
            this.f2444a = j;
            this.b = j2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f2444a == aVar.f2444a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (Long.hashCode(this.f2444a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("NtpTimeResult(requestNtpTime=");
            sb.append(this.f2444a);
            sb.append(", elapsedRealtimeWhenNtpGet=");
            return tmc.a(sb, this.b, ")");
        }
    }

    /* compiled from: NtpHelper.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<Unit> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            bnd.b = SystemClock.elapsedRealtime();
            bnd.c = true;
            Long a2 = bnd.a(bnd.d);
            if (a2 == null || a2.longValue() <= 0) {
                a2 = bnd.a("pool.ntp.org");
            }
            bnd.c = false;
            if (a2 != null) {
                bnd.f2443a = new a(a2.longValue(), SystemClock.elapsedRealtime());
            }
        }
    }

    public static final Long a(String str) {
        Long l;
        ngd ngd = new ngd();
        try {
            ngd.f7451a = (int) 5000;
            TimeStamp a2 = ngd.b(InetAddress.getByName(str)).f7093a.a();
            if (a2 != null) {
                l = Long.valueOf(a2.getTime());
            } else {
                l = null;
            }
            i0c.b(tmm.f10424a, "NtpHelper", "getNtpNetTime success! time=[" + l + ']', null, 12);
            return l;
        } catch (Exception e2) {
            i0c.m(tmm.f10424a, "NtpHelper", "getNtpNetTime error=[" + tmm.b(e2) + ']', null, 12);
            return null;
        } finally {
            ngd.a();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003d, code lost:
        if (r8.isConnected() != false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(java.lang.String r8) {
        /*
            r0 = 0
            r1 = 1
            if (r8 == 0) goto L_0x000d
            boolean r2 = kotlin.text.StringsKt.isBlank(r8)
            if (r2 == 0) goto L_0x000b
            goto L_0x000d
        L_0x000b:
            r2 = r0
            goto L_0x000e
        L_0x000d:
            r2 = r1
        L_0x000e:
            if (r2 != 0) goto L_0x0012
            com.oplus.aiunit.vision.bnd.d = r8
        L_0x0012:
            android.content.Context r8 = com.oplus.aiunit.vision.h79.b()
            java.lang.String r2 = "context"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r2)
            r2 = 12
            r3 = 0
            java.lang.String r4 = "connectivity"
            java.lang.Object r8 = r8.getSystemService(r4)     // Catch: Exception -> 0x0041
            android.net.ConnectivityManager r8 = (android.net.ConnectivityManager) r8     // Catch: Exception -> 0x0041
            if (r8 == 0) goto L_0x004a
            android.net.NetworkInfo r8 = r8.getActiveNetworkInfo()     // Catch: Exception -> 0x0041
            if (r8 == 0) goto L_0x004a
            java.lang.String r4 = "it"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r8, r4)     // Catch: Exception -> 0x0041
            boolean r4 = r8.isAvailable()     // Catch: Exception -> 0x0041
            if (r4 != 0) goto L_0x003f
            boolean r8 = r8.isConnected()     // Catch: Exception -> 0x0041
            if (r8 == 0) goto L_0x004a
        L_0x003f:
            r0 = r1
            goto L_0x004a
        L_0x0041:
            com.oplus.aiunit.vision.i0c r8 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.String r1 = "NetworkUtil"
            java.lang.String r4 = "isNetworkConnected exception"
            com.oplus.aiunit.vision.i0c.d(r8, r1, r4, r3, r2)
        L_0x004a:
            java.lang.String r8 = "NtpHelper"
            r1 = 93
            if (r0 == 0) goto L_0x0081
            boolean r0 = com.oplus.aiunit.vision.h79.f
            if (r0 != 0) goto L_0x0055
            goto L_0x0081
        L_0x0055:
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r6 = com.oplus.aiunit.vision.bnd.b
            long r4 = r4 - r6
            r6 = 120000(0x1d4c0, double:5.9288E-319)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 < 0) goto L_0x006e
            boolean r0 = com.oplus.aiunit.vision.bnd.c
            if (r0 == 0) goto L_0x0068
            goto L_0x006e
        L_0x0068:
            com.oplus.aiunit.vision.bnd$b r8 = com.oplus.aiunit.vision.bnd.b.INSTANCE
            com.oplus.aiunit.vision.tmm.a(r8)
            return
        L_0x006e:
            com.oplus.aiunit.vision.i0c r0 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "not allow request, 2 minutes interval or already has a ntpTask running["
            r4.<init>(r5)
            boolean r5 = com.oplus.aiunit.vision.bnd.c
            java.lang.String r1 = com.oplus.aiunit.vision.lg2.c(r4, r5, r1)
            com.oplus.aiunit.vision.i0c.b(r0, r8, r1, r3, r2)
            return
        L_0x0081:
            com.oplus.aiunit.vision.i0c r0 = com.oplus.aiunit.vision.tmm.f10424a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "error=[No network connected!] ,cta is ["
            r4.<init>(r5)
            boolean r5 = com.oplus.aiunit.vision.h79.f
            java.lang.String r1 = com.oplus.aiunit.vision.lg2.c(r4, r5, r1)
            com.oplus.aiunit.vision.i0c.b(r0, r8, r1, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bnd.c(java.lang.String):void");
    }

    public final synchronized void b(Function2<? super Long, ? super Integer, Unit> function2) {
        Intrinsics.checkParameterIsNotNull(function2, Constants.METHOD_CALLBACK);
        a aVar = f2443a;
        if (aVar != null) {
            function2.invoke(Long.valueOf((SystemClock.elapsedRealtime() - aVar.b) + aVar.f2444a), 1);
        } else {
            function2.invoke(Long.valueOf(System.currentTimeMillis()), 2);
            c(d);
        }
    }
}
