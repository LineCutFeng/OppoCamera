package com.oplus.aiunit.vision;

/* compiled from: PoiDBHelper.java */
/* loaded from: classes8.dex */
public final class ggh {

    /* renamed from: a  reason: collision with root package name */
    public static volatile ggh f4574a;

    public static ggh b() {
        if (f4574a == null) {
            synchronized (ggh.class) {
                if (f4574a == null) {
                    f4574a = new ggh();
                }
            }
        }
        return f4574a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0086  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(int r10, int r11, long r12) {
        /*
            java.lang.String r0 = "PoiDBHelper"
            java.lang.String r1 = " SELECT _id FROM poi_grid_route WHERE gps_key = "
            java.lang.String r1 = com.oplus.aiunit.vision.aw.a(r1, r12)
            com.oplus.aiunit.vision.gfi$a r2 = new com.oplus.aiunit.vision.gfi$a
            r2.<init>()
            r3 = 0
            r2.f6623a = r3
            r4 = 20
            r2.b = r4
            com.oplus.aiunit.vision.e93 r4 = new com.oplus.aiunit.vision.e93
            r4.<init>()
            r2.h = r4
            r2.f = r1
            com.oplus.aiunit.vision.gfi r4 = new com.oplus.aiunit.vision.gfi
            r4.<init>(r2)
            r2 = 3
            r5 = 0
            com.oplus.aiunit.vision.j35 r7 = com.oplus.aiunit.vision.j35.b     // Catch: all -> 0x0054
            java.lang.Object r4 = r7.d(r4)     // Catch: all -> 0x0054
            android.database.Cursor r4 = (android.database.Cursor) r4     // Catch: all -> 0x0054
            if (r4 == 0) goto L_0x004b
            boolean r7 = r4.moveToNext()     // Catch: all -> 0x0041
            if (r7 == 0) goto L_0x004b
            java.lang.String r7 = "_id"
            int r7 = r4.getColumnIndexOrThrow(r7)     // Catch: all -> 0x0041
            int r7 = r4.getInt(r7)     // Catch: all -> 0x0041
            long r7 = (long) r7
            goto L_0x004c
        L_0x0041:
            r7 = move-exception
            r4.close()     // Catch: all -> 0x0046
            goto L_0x004a
        L_0x0046:
            r4 = move-exception
            r7.addSuppressed(r4)     // Catch: all -> 0x0054
        L_0x004a:
            throw r7     // Catch: all -> 0x0054
        L_0x004b:
            r7 = r5
        L_0x004c:
            if (r4 == 0) goto L_0x005e
            r4.close()     // Catch: all -> 0x0052
            goto L_0x005e
        L_0x0052:
            r4 = move-exception
            goto L_0x0056
        L_0x0054:
            r4 = move-exception
            r7 = r5
        L_0x0056:
            com.oplus.aiunit.vision.tfh r9 = new com.oplus.aiunit.vision.tfh
            r9.<init>(r3)
            com.oplus.aiunit.vision.kg8.m(r0, r2, r4, r9)
        L_0x005e:
            boolean r4 = com.oplus.aiunit.vision.bi8.T()
            if (r4 == 0) goto L_0x006c
            com.oplus.aiunit.vision.ufh r4 = new com.oplus.aiunit.vision.ufh
            r4.<init>(r1, r7)
            com.oplus.aiunit.vision.kg8.c(r0, r2, r4)
        L_0x006c:
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            r1 = 48
            if (r0 > 0) goto L_0x0086
            com.oplus.aiunit.vision.x2b$a r0 = new com.oplus.aiunit.vision.x2b$a
            r0.<init>()
            r0.f6623a = r3
            r0.b = r1
            com.oplus.aiunit.vision.wfh r1 = new com.oplus.aiunit.vision.wfh
            r1.<init>(r12, r10, r11)
            r0.f = r1
            com.oplus.aiunit.vision.q15.c(r0)
            goto L_0x00a6
        L_0x0086:
            com.oplus.aiunit.vision.h6n$a r0 = new com.oplus.aiunit.vision.h6n$a
            r0.<init>()
            r0.f6623a = r3
            r0.b = r1
            java.lang.String r1 = "_id = "
            java.lang.String r1 = com.oplus.aiunit.vision.aw.a(r1, r7)
            r0.g = r1
            com.oplus.aiunit.vision.vfh r1 = new com.oplus.aiunit.vision.vfh
            r1.<init>(r12, r10, r11)
            r0.f = r1
            com.oplus.aiunit.vision.h6n r10 = new com.oplus.aiunit.vision.h6n
            r10.<init>(r0)
            r10.a()
        L_0x00a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ggh.c(int, int, long):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x009d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void d(com.oplus.aiunit.vision.mgh r12) {
        /*
            java.lang.String r0 = "PoiDBHelper"
            double r1 = r12.b
            double r3 = r12.c
            boolean r1 = com.oplus.aiunit.vision.ai8.c(r1, r3)
            if (r1 == 0) goto L_0x000d
            return
        L_0x000d:
            double r1 = r12.b
            long r1 = com.oplus.aiunit.vision.jyb.a(r1, r3)
            com.oplus.aiunit.vision.gfi$a r3 = new com.oplus.aiunit.vision.gfi$a
            r3.<init>()
            r4 = 2
            r3.f6623a = r4
            r5 = 7
            r3.b = r5
            com.oplus.aiunit.vision.e93 r5 = new com.oplus.aiunit.vision.e93
            r5.<init>()
            r3.h = r5
            java.lang.String r5 = " SELECT _id FROM poi_route WHERE poi_hash = ? "
            r3.f = r5
            java.lang.String r5 = java.lang.String.valueOf(r1)
            java.lang.String[] r5 = new java.lang.String[]{r5}
            r3.g = r5
            com.oplus.aiunit.vision.gfi r5 = new com.oplus.aiunit.vision.gfi
            r5.<init>(r3)
            r3 = 3
            r6 = 0
            com.oplus.aiunit.vision.j35 r8 = com.oplus.aiunit.vision.j35.b     // Catch: all -> 0x006a
            java.lang.Object r5 = r8.d(r5)     // Catch: all -> 0x006a
            android.database.Cursor r5 = (android.database.Cursor) r5     // Catch: all -> 0x006a
            if (r5 == 0) goto L_0x0061
            boolean r8 = r5.moveToNext()     // Catch: all -> 0x0057
            if (r8 == 0) goto L_0x0061
            java.lang.String r8 = "_id"
            int r8 = r5.getColumnIndexOrThrow(r8)     // Catch: all -> 0x0057
            int r8 = r5.getInt(r8)     // Catch: all -> 0x0057
            long r8 = (long) r8
            goto L_0x0062
        L_0x0057:
            r8 = move-exception
            r5.close()     // Catch: all -> 0x005c
            goto L_0x0060
        L_0x005c:
            r5 = move-exception
            r8.addSuppressed(r5)     // Catch: all -> 0x006a
        L_0x0060:
            throw r8     // Catch: all -> 0x006a
        L_0x0061:
            r8 = r6
        L_0x0062:
            if (r5 == 0) goto L_0x0075
            r5.close()     // Catch: all -> 0x0068
            goto L_0x0075
        L_0x0068:
            r5 = move-exception
            goto L_0x006c
        L_0x006a:
            r5 = move-exception
            r8 = r6
        L_0x006c:
            com.oplus.aiunit.vision.pfh r10 = new com.oplus.aiunit.vision.pfh
            r11 = 0
            r10.<init>(r11)
            com.oplus.aiunit.vision.kg8.m(r0, r3, r5, r10)
        L_0x0075:
            boolean r5 = com.oplus.aiunit.vision.bi8.T()
            if (r5 == 0) goto L_0x0083
            com.oplus.aiunit.vision.qfh r5 = new com.oplus.aiunit.vision.qfh
            r5.<init>(r1, r8)
            com.oplus.aiunit.vision.kg8.c(r0, r3, r5)
        L_0x0083:
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            r3 = 10
            if (r0 > 0) goto L_0x009d
            com.oplus.aiunit.vision.x2b$a r0 = new com.oplus.aiunit.vision.x2b$a
            r0.<init>()
            r0.f6623a = r4
            r0.b = r3
            com.oplus.aiunit.vision.sfh r3 = new com.oplus.aiunit.vision.sfh
            r3.<init>(r1)
            r0.f = r3
            com.oplus.aiunit.vision.q15.c(r0)
            goto L_0x00c3
        L_0x009d:
            com.oplus.aiunit.vision.h6n$a r0 = new com.oplus.aiunit.vision.h6n$a
            r0.<init>()
            r0.f6623a = r4
            r0.b = r3
            java.lang.String r3 = "_id = ? "
            r0.g = r3
            java.lang.String r3 = java.lang.String.valueOf(r8)
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r0.h = r3
            com.oplus.aiunit.vision.rfh r3 = new com.oplus.aiunit.vision.rfh
            r3.<init>(r1)
            r0.f = r3
            com.oplus.aiunit.vision.h6n r12 = new com.oplus.aiunit.vision.h6n
            r12.<init>(r0)
            r12.a()
        L_0x00c3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ggh.d(com.oplus.aiunit.vision.mgh):void");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(10:11|(2:70|12)|(4:(3:72|14|(11:16|17|(5:19|68|20|(2:22|82)(1:83)|23)|66|29|(1:31)(1:32)|33|34|79|35|36))|79|35|36)|28|66|29|(0)(0)|33|34|9) */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0184, code lost:
        r0 = th;
     */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x016d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.util.ArrayList a() {
        /*
        // Method dump skipped, instructions count: 465
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ggh.a():java.util.ArrayList");
    }
}
