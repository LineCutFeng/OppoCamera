package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.util.LruCache;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.cvi;
import com.oplus.aiunit.vision.da3;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.regex.Pattern;

/* compiled from: OplusTrack.java */
/* loaded from: classes11.dex */
public final class yhe {

    /* renamed from: a  reason: collision with root package name */
    public static final cqe f12559a = new cqe();
    public static final cvi b = new cvi(new cvi.a());
    public static volatile h8l c;

    static {
        Pattern.compile("^[a-zA-Z0-9\\_\\-]{1,64}$");
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(@androidx.annotation.NonNull android.content.Context r4, @androidx.annotation.Nullable com.oplus.aiunit.vision.dsd r5, java.lang.String r6) {
        /*
            android.content.Context r0 = r4.getApplicationContext()
            if (r0 == 0) goto L_0x001a
            com.oplus.aiunit.vision.z21 r1 = com.oplus.aiunit.vision.z21.a.f12813a
            android.app.Application r0 = (android.app.Application) r0
            monitor-enter(r1)
            boolean r2 = r1.b     // Catch: all -> 0x0017
            if (r2 != 0) goto L_0x0015
            r0.registerActivityLifecycleCallbacks(r1)     // Catch: all -> 0x0017
            r0 = 1
            r1.b = r0     // Catch: all -> 0x0017
        L_0x0015:
            monitor-exit(r1)
            goto L_0x001a
        L_0x0017:
            r4 = move-exception
            monitor-exit(r1)
            throw r4
        L_0x001a:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L_0x0027
            java.lang.String r0 = "OplusTrack-OplusTrack"
            java.lang.String r1 = "AppCode is empty."
            android.util.Log.w(r0, r1)
        L_0x0027:
            java.util.HashMap r0 = com.oplus.aiunit.vision.m01.f6990a
            android.content.Context r1 = r4.getApplicationContext()
            android.app.Application r1 = (android.app.Application) r1
            r0.put(r1, r6)
            java.util.HashMap r0 = com.oplus.aiunit.vision.esd.c
            java.lang.Class<com.oplus.aiunit.vision.esd> r0 = com.oplus.aiunit.vision.esd.class
            monitor-enter(r0)
            java.lang.Class<com.oplus.aiunit.vision.esd> r1 = com.oplus.aiunit.vision.esd.class
            monitor-enter(r1)     // Catch: all -> 0x004e
            java.util.HashMap r2 = com.oplus.aiunit.vision.esd.c     // Catch: all -> 0x0057
            java.lang.Object r3 = r2.get(r6)     // Catch: all -> 0x0057
            com.oplus.aiunit.vision.esd r3 = (com.oplus.aiunit.vision.esd) r3     // Catch: all -> 0x0057
            monitor-exit(r1)     // Catch: all -> 0x004e
            if (r3 != 0) goto L_0x0050
            com.oplus.aiunit.vision.esd r1 = new com.oplus.aiunit.vision.esd     // Catch: all -> 0x004e
            r1.<init>(r4, r5)     // Catch: all -> 0x004e
            r2.put(r6, r1)     // Catch: all -> 0x004e
            goto L_0x0050
        L_0x004e:
            r4 = move-exception
            goto L_0x005a
        L_0x0050:
            monitor-exit(r0)
            if (r5 == 0) goto L_0x0056
            r4 = 0
            com.oplus.aiunit.vision.zzb.f13200a = r4
        L_0x0056:
            return
        L_0x0057:
            r4 = move-exception
            monitor-exit(r1)     // Catch: all -> 0x004e
            throw r4     // Catch: all -> 0x004e
        L_0x005a:
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.yhe.a(android.content.Context, com.oplus.aiunit.vision.dsd, java.lang.String):void");
    }

    public static void b(@NonNull Context context, String str, String str2, String str3, Map map) {
        zl4 zl4 = new zl4(context);
        zl4.c(str);
        zl4.e = str2;
        zl4.a("logTag", str2);
        zl4.f = str3;
        zl4.a("eventID", str3);
        zl4.d(map);
        c(zl4);
    }

    public static boolean c(zl4 zl4) {
        boolean z;
        String str = zl4.c + "_" + zl4.e + "_" + zl4.f;
        cvi cvi = b;
        LruCache<String, Queue<Long>> lruCache = cvi.c;
        Queue<Long> queue = lruCache.get(str);
        if (queue == null) {
            queue = new LinkedList<>();
            lruCache.put(str, queue);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        queue.add(Long.valueOf(elapsedRealtime));
        Long peek = queue.peek();
        while (peek != null && peek.longValue() < elapsedRealtime - cvi.b) {
            queue.poll();
            peek = queue.peek();
        }
        long size = (long) queue.size();
        if (size <= ((long) cvi.f3008a)) {
            z = true;
        } else {
            z = false;
        }
        if (!z && size % ((long) 10) == 1) {
            zzb.i("FireWall", new bkl(str, size) { // from class: com.oplus.aiunit.vision.bvi
                public final /* synthetic */ String b;
                public final /* synthetic */ long c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // com.oplus.aiunit.vision.bkl
                public final Object get() {
                    StringBuilder sb = new StringBuilder("Chatty!!! Allow ");
                    cvi cvi2 = cvi.this;
                    sb.append(cvi2.f3008a);
                    sb.append("/");
                    sb.append(cvi2.b);
                    sb.append("ms, but ");
                    sb.append(this.b);
                    sb.append(" request ");
                    sb.append(this.c);
                    sb.append(" in the recent period.");
                    return sb.toString();
                }
            });
        }
        if (!z) {
            da3 da3 = da3.b.f3171a;
            da3.getClass();
            Context applicationContext = zl4.f5556a.getApplicationContext();
            if (applicationContext == null) {
                Log.e("OplusTrack-ChattyEventTracker", "context is empty.");
            } else {
                n5o.a(new osf(1, da3, applicationContext, zl4));
            }
            return false;
        }
        try {
            if (zzb.f13200a) {
                Log.v("OplusTrack-OplusTrack", "onCommon logTag is " + zl4.e + ",eventID:" + zl4.f + ",flagSendTo:1");
            }
            n5o.a(new t3o(zl4, 7));
            return true;
        } catch (Exception e) {
            Log.e("OplusTrack-OplusTrack", e.toString());
            return false;
        }
    }
}
