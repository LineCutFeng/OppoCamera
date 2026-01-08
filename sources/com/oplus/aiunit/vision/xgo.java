package com.oplus.aiunit.vision;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: BaseCache.java */
/* loaded from: classes3.dex */
public class xgo {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f12115a = new ConcurrentHashMap();
    public String b;

    public HashMap a(Context context, ArrayList arrayList) {
        return new HashMap();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009a, code lost:
        if (r11.equals(com.platform.usercenter.tools.device.OpenIDHelper.APID) != false) goto L_0x009e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00c9 A[Catch: IllegalStateException -> 0x00db, Exception -> 0x00d4, TryCatch #2 {IllegalStateException -> 0x00db, Exception -> 0x00d4, blocks: (B:20:0x0053, B:29:0x007e, B:32:0x0086, B:35:0x008e, B:38:0x0096, B:46:0x00a9, B:48:0x00b6, B:49:0x00c1, B:50:0x00c9, B:51:0x00d0), top: B:57:0x0053 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.content.Context r10, java.lang.String r11, java.lang.String r12) {
        /*
        // Method dump skipped, instructions count: 226
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xgo.b(android.content.Context, java.lang.String, java.lang.String):void");
    }

    public void c(Context context, List<String> list, boolean z) {
        throw null;
    }

    public final boolean d(String str) {
        ConcurrentHashMap concurrentHashMap = this.f12115a;
        if (concurrentHashMap.isEmpty() || !concurrentHashMap.containsKey(str)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x008b A[Catch: Exception -> 0x009e, TRY_LEAVE, TryCatch #0 {Exception -> 0x009e, blocks: (B:20:0x006e, B:23:0x007a, B:28:0x008b), top: B:58:0x006e }] */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00c8 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0053 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.HashMap e(android.content.Context r13, java.util.ArrayList r14) {
        /*
        // Method dump skipped, instructions count: 271
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xgo.e(android.content.Context, java.util.ArrayList):java.util.HashMap");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0036 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f(java.lang.String r7) {
        /*
            r6 = this;
            java.util.concurrent.ConcurrentHashMap r6 = r6.f12115a
            boolean r0 = r6.isEmpty()
            r1 = 0
            if (r0 != 0) goto L_0x005b
            boolean r0 = r6.containsKey(r7)
            if (r0 != 0) goto L_0x0010
            goto L_0x005b
        L_0x0010:
            java.lang.Object r6 = r6.get(r7)     // Catch: Exception -> 0x0038
            com.oplus.aiunit.vision.dho r6 = (com.oplus.aiunit.vision.dho) r6     // Catch: Exception -> 0x0038
            if (r6 == 0) goto L_0x0037
            long r2 = java.lang.System.currentTimeMillis()     // Catch: Exception -> 0x0038
            long r4 = r6.b     // Catch: Exception -> 0x0038
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r0 = 1
            if (r6 < 0) goto L_0x0025
        L_0x0023:
            r6 = r1
            goto L_0x0034
        L_0x0025:
            long r4 = r4 - r2
            long r2 = java.lang.Math.abs(r4)     // Catch: Exception -> 0x0038
            long r6 = com.oplus.aiunit.vision.ugo.f(r7)     // Catch: Exception -> 0x0038
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x0033
            goto L_0x0023
        L_0x0033:
            r6 = r0
        L_0x0034:
            if (r6 == 0) goto L_0x0037
            return r0
        L_0x0037:
            return r1
        L_0x0038:
            r6 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "1094: "
            r7.<init>(r0)
            java.lang.String r0 = r6.getMessage()
            if (r0 == 0) goto L_0x004b
            java.lang.String r6 = r6.getMessage()
            goto L_0x004f
        L_0x004b:
            java.lang.String r6 = r6.getLocalizedMessage()
        L_0x004f:
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "IDHelper"
            android.util.Log.e(r7, r6)
        L_0x005b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xgo.f(java.lang.String):boolean");
    }
}
