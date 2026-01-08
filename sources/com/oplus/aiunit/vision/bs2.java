package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bs2 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2491a;

    public /* synthetic */ bs2(int i) {
        this.f2491a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Throwable] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0047 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:7:0x0014, B:8:0x0017, B:10:0x001e, B:12:0x003b, B:18:0x0047, B:23:0x0059, B:30:0x0066, B:31:0x0070), top: B:40:0x0014 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0065  */
    @Override // com.oplus.aiunit.vision.s7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object convert(java.lang.Object r12) {
        /*
            r11 = this;
            int r11 = r11.f2491a
            r0 = 0
            switch(r11) {
                case 0: goto L_0x0008;
                default: goto L_0x0006;
            }
        L_0x0006:
            goto L_0x007d
        L_0x0008:
            android.database.Cursor r12 = (android.database.Cursor) r12
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            if (r12 == 0) goto L_0x007c
            r1 = r12
            java.io.Closeable r1 = (java.io.Closeable) r1
            r2 = r1
            android.database.Cursor r2 = (android.database.Cursor) r2     // Catch: all -> 0x0054
        L_0x0017:
            boolean r3 = r2.moveToNext()     // Catch: all -> 0x0054
            r4 = 0
            if (r3 == 0) goto L_0x0070
            r3 = 1
            int r6 = r12.getInt(r3)     // Catch: all -> 0x0054
            r5 = 3
            java.lang.String r7 = r12.getString(r5)     // Catch: all -> 0x0054
            r5 = 5
            int r8 = r12.getInt(r5)     // Catch: all -> 0x0054
            r5 = 8
            int r10 = r12.getInt(r5)     // Catch: all -> 0x0054
            r5 = 13
            java.lang.String r5 = r12.getString(r5)     // Catch: all -> 0x0054
            if (r5 == 0) goto L_0x0044
            int r9 = r5.length()     // Catch: all -> 0x0054
            if (r9 != 0) goto L_0x0042
            goto L_0x0044
        L_0x0042:
            r9 = r0
            goto L_0x0045
        L_0x0044:
            r9 = r3
        L_0x0045:
            if (r9 != 0) goto L_0x0056
            com.oplus.gallery.foundation.database.album.entry.CoverItem$a r9 = com.oplus.gallery.foundation.database.album.entry.CoverItem.Companion     // Catch: all -> 0x0054
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: all -> 0x0054
            r9.getClass()     // Catch: all -> 0x0054
            com.oplus.gallery.foundation.database.album.entry.CoverItem r9 = com.oplus.gallery.foundation.database.album.entry.CoverItem.a.b(r5)     // Catch: all -> 0x0054
            goto L_0x0057
        L_0x0054:
            r11 = move-exception
            goto L_0x0076
        L_0x0056:
            r9 = r4
        L_0x0057:
            if (r9 == 0) goto L_0x0060
            boolean r9 = r9.isCustom()     // Catch: all -> 0x0054
            if (r9 != r3) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r3 = r0
        L_0x0061:
            if (r3 == 0) goto L_0x0065
            r9 = r5
            goto L_0x0066
        L_0x0065:
            r9 = r4
        L_0x0066:
            com.oplus.aiunit.vision.hh0 r3 = new com.oplus.aiunit.vision.hh0     // Catch: all -> 0x0054
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10)     // Catch: all -> 0x0054
            r11.add(r3)     // Catch: all -> 0x0054
            goto L_0x0017
        L_0x0070:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0054
            kotlin.io.CloseableKt.closeFinally(r1, r4)
            goto L_0x007c
        L_0x0076:
            throw r11     // Catch: all -> 0x0077
        L_0x0077:
            r12 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r11)
            throw r12
        L_0x007c:
            return r11
        L_0x007d:
            java.lang.Void r12 = (java.lang.Void) r12
            kotlin.Lazy<java.lang.String> r11 = com.oplus.aiunit.vision.ek5.f3723a
            android.content.ContentValues r11 = new android.content.ContentValues
            r11.<init>()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "media_id"
            r11.put(r0, r12)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bs2.convert(java.lang.Object):java.lang.Object");
    }
}
