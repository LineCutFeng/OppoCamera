package com.oplus.aiunit.vision;

/* compiled from: DefaultTransferController.java */
/* loaded from: classes5.dex */
public final class ac5 {

    /* renamed from: a  reason: collision with root package name */
    public Object f1860a;

    public ac5(int i) {
        if (i != 1) {
            this.f1860a = y22.a();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.os.IBinder a(java.lang.String r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.f1860a
            com.oplus.aiunit.vision.y22 r0 = (com.oplus.aiunit.vision.y22) r0
            java.util.HashMap r0 = r0.f12367a
            java.lang.Object r0 = r0.get(r9)
            android.os.IBinder r0 = (android.os.IBinder) r0
            if (r0 != 0) goto L_0x00b9
            android.content.Context r1 = com.oplus.aiunit.vision.xb7.a()
            java.lang.String r2 = r1.getPackageName()
            java.lang.String r3 = "com.oplus.appplatform"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L_0x002c
            com.oplus.aiunit.vision.ql5 r0 = com.oplus.aiunit.vision.ql5.b()
            java.util.concurrent.ConcurrentHashMap r0 = r0.f9042a
            java.lang.Object r0 = r0.get(r9)
            android.os.IBinder r0 = (android.os.IBinder) r0
            goto L_0x00a4
        L_0x002c:
            java.lang.String r2 = "Epona->ProviderUtils"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "content://com.oplus.appplatform.dispatcher/find_transfer/"
            r3.<init>(r4)
            r3.append(r9)
            java.lang.String r3 = r3.toString()
            android.net.Uri r3 = android.net.Uri.parse(r3)
            r4 = 0
            r5 = 0
            android.content.ContentResolver r6 = r1.getContentResolver()     // Catch: Exception -> 0x006f
            android.database.Cursor r3 = r6.query(r3, r4, r4, r4)     // Catch: Exception -> 0x006f
            if (r3 != 0) goto L_0x0059
            java.lang.String r6 = "Get cursor null."
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch: all -> 0x0063
            com.oplus.aiunit.vision.o0c.b(r2, r6, r7)     // Catch: all -> 0x0063
            if (r3 == 0) goto L_0x007e
            r3.close()     // Catch: Exception -> 0x006f
            goto L_0x007e
        L_0x0059:
            java.lang.String[] r6 = com.oplus.aiunit.vision.r7i.b     // Catch: all -> 0x0063
            android.os.Bundle r6 = r3.getExtras()     // Catch: all -> 0x0063
            r3.close()     // Catch: Exception -> 0x006f
            goto L_0x007f
        L_0x0063:
            r6 = move-exception
            if (r3 == 0) goto L_0x006e
            r3.close()     // Catch: all -> 0x006a
            goto L_0x006e
        L_0x006a:
            r3 = move-exception
            r6.addSuppressed(r3)     // Catch: Exception -> 0x006f
        L_0x006e:
            throw r6     // Catch: Exception -> 0x006f
        L_0x006f:
            r3 = move-exception
            java.lang.String r6 = "Get cursor Exception : "
            java.lang.String r6 = com.oplus.aiunit.vision.sn4.a(r6, r3)
            java.lang.Object[] r7 = new java.lang.Object[r5]
            com.oplus.aiunit.vision.o0c.b(r2, r6, r7)
            r3.printStackTrace()
        L_0x007e:
            r6 = r4
        L_0x007f:
            if (r6 != 0) goto L_0x009c
            java.lang.String r3 = "com.oplus.epona.Dispatcher.TRANSFER_KEY"
            android.os.Bundle r3 = com.oplus.aiunit.vision.yn.a(r3, r9)
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: Exception -> 0x0094
            java.lang.String r6 = "com.oplus.appplatform.dispatcher"
            java.lang.String r7 = "com.oplus.epona.Dispatcher.FIND_TRANSFER"
            android.os.Bundle r4 = r1.call(r6, r7, r4, r3)     // Catch: Exception -> 0x0094
            goto L_0x009b
        L_0x0094:
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.String r3 = "failed to call provider: com.oplus.appplatform.dispatcher"
            com.oplus.aiunit.vision.o0c.b(r2, r3, r1)
        L_0x009b:
            r6 = r4
        L_0x009c:
            if (r6 == 0) goto L_0x00a4
            java.lang.String r0 = "com.oplus.epona.Dispatcher.TRANSFER_VALUE"
            android.os.IBinder r0 = r6.getBinder(r0)
        L_0x00a4:
            if (r0 == 0) goto L_0x00ae
            java.lang.Object r8 = r8.f1860a
            com.oplus.aiunit.vision.y22 r8 = (com.oplus.aiunit.vision.y22) r8
            r8.b(r9, r0)
            goto L_0x00b9
        L_0x00ae:
            java.lang.Object[] r8 = new java.lang.Object[]{r9}
            java.lang.String r9 = "Epona->DefaultTransferController"
            java.lang.String r1 = "Get remote binder null. ComponentName : %s"
            com.oplus.aiunit.vision.o0c.b(r9, r1, r8)
        L_0x00b9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ac5.a(java.lang.String):android.os.IBinder");
    }
}
