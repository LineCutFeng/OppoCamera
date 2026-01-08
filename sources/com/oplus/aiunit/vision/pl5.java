package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Dispatcher.java */
/* loaded from: classes6.dex */
public final class pl5 {
    public static volatile pl5 c;

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f8550a = new ConcurrentHashMap();
    public final ConcurrentHashMap b = new ConcurrentHashMap();

    public static pl5 a() {
        if (c == null) {
            synchronized (pl5.class) {
                if (c == null) {
                    c = new pl5();
                }
            }
        }
        return c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
        if (r1.containsKey(r6) != false) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0026, code lost:
        r1.put(r6, r8);
        c(r6, r7);
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002e, code lost:
        r5 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        com.oplus.aiunit.vision.k0c.b("Dispatcher", com.oplus.aiunit.vision.vm2.b("registerRemoteTransfer: registerSuccess:", r5), new java.lang.Object[0]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003a, code lost:
        return r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0011, code lost:
        if (r1.containsKey(r6) == false) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(java.lang.String r6, java.lang.String r7, android.os.IBinder r8) {
        /*
            r5 = this;
            java.lang.String r0 = "Dispatcher"
            java.util.concurrent.ConcurrentHashMap r1 = r5.f8550a
            r2 = 0
            com.oplus.aiunit.vision.nl5 r3 = new com.oplus.aiunit.vision.nl5     // Catch: RemoteException -> 0x0016, all -> 0x0014
            r3.<init>(r6)     // Catch: RemoteException -> 0x0016, all -> 0x0014
            r8.linkToDeath(r3, r2)     // Catch: RemoteException -> 0x0016, all -> 0x0014
            boolean r3 = r1.containsKey(r6)
            if (r3 != 0) goto L_0x002e
            goto L_0x0026
        L_0x0014:
            r0 = move-exception
            goto L_0x003b
        L_0x0016:
            r3 = move-exception
            java.lang.String r3 = r3.toString()     // Catch: all -> 0x0014
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: all -> 0x0014
            com.oplus.aiunit.vision.k0c.d(r0, r3, r4)     // Catch: all -> 0x0014
            boolean r3 = r1.containsKey(r6)
            if (r3 != 0) goto L_0x002e
        L_0x0026:
            r1.put(r6, r8)
            r5.c(r6, r7)
            r5 = 1
            goto L_0x002f
        L_0x002e:
            r5 = r2
        L_0x002f:
            java.lang.String r6 = "registerRemoteTransfer: registerSuccess:"
            java.lang.String r6 = com.oplus.aiunit.vision.vm2.b(r6, r5)
            java.lang.Object[] r7 = new java.lang.Object[r2]
            com.oplus.aiunit.vision.k0c.b(r0, r6, r7)
            return r5
        L_0x003b:
            boolean r2 = r1.containsKey(r6)
            if (r2 != 0) goto L_0x0047
            r1.put(r6, r8)
            r5.c(r6, r7)
        L_0x0047:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pl5.b(java.lang.String, java.lang.String, android.os.IBinder):boolean");
    }

    public final void c(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = this.b;
        List list = (List) concurrentHashMap.get(str2);
        if (list == null) {
            list = new ArrayList();
            concurrentHashMap.put(str2, list);
        }
        list.add(str);
    }
}
