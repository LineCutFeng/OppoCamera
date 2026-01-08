package com.oplus.aiunit.vision;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ds2 implements s7a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0040 A[Catch: all -> 0x004d, TryCatch #1 {all -> 0x004d, blocks: (B:5:0x000c, B:6:0x000f, B:8:0x0016, B:10:0x0034, B:16:0x0040, B:21:0x0052, B:28:0x005f, B:29:0x0069), top: B:38:0x000c }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x005e  */
    @Override // com.oplus.aiunit.vision.s7a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object convert(java.lang.Object r12) {
        /*
            r11 = this;
            android.database.Cursor r12 = (android.database.Cursor) r12
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            if (r12 == 0) goto L_0x0075
            r0 = r12
            java.io.Closeable r0 = (java.io.Closeable) r0
            r1 = r0
            android.database.Cursor r1 = (android.database.Cursor) r1     // Catch: all -> 0x004d
        L_0x000f:
            boolean r2 = r1.moveToNext()     // Catch: all -> 0x004d
            r3 = 0
            if (r2 == 0) goto L_0x0069
            r2 = 1
            int r5 = r12.getInt(r2)     // Catch: all -> 0x004d
            r4 = 3
            java.lang.String r6 = r12.getString(r4)     // Catch: all -> 0x004d
            r4 = 5
            int r7 = r12.getInt(r4)     // Catch: all -> 0x004d
            r4 = 8
            int r9 = r12.getInt(r4)     // Catch: all -> 0x004d
            r4 = 13
            java.lang.String r4 = r12.getString(r4)     // Catch: all -> 0x004d
            r8 = 0
            if (r4 == 0) goto L_0x003d
            int r10 = r4.length()     // Catch: all -> 0x004d
            if (r10 != 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r10 = r8
            goto L_0x003e
        L_0x003d:
            r10 = r2
        L_0x003e:
            if (r10 != 0) goto L_0x004f
            com.oplus.gallery.foundation.database.album.entry.CoverItem$a r10 = com.oplus.gallery.foundation.database.album.entry.CoverItem.Companion     // Catch: all -> 0x004d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x004d
            r10.getClass()     // Catch: all -> 0x004d
            com.oplus.gallery.foundation.database.album.entry.CoverItem r10 = com.oplus.gallery.foundation.database.album.entry.CoverItem.a.b(r4)     // Catch: all -> 0x004d
            goto L_0x0050
        L_0x004d:
            r11 = move-exception
            goto L_0x006f
        L_0x004f:
            r10 = r3
        L_0x0050:
            if (r10 == 0) goto L_0x0059
            boolean r10 = r10.isCustom()     // Catch: all -> 0x004d
            if (r10 != r2) goto L_0x0059
            goto L_0x005a
        L_0x0059:
            r2 = r8
        L_0x005a:
            if (r2 == 0) goto L_0x005e
            r8 = r4
            goto L_0x005f
        L_0x005e:
            r8 = r3
        L_0x005f:
            com.oplus.aiunit.vision.hh0 r2 = new com.oplus.aiunit.vision.hh0     // Catch: all -> 0x004d
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: all -> 0x004d
            r11.add(r2)     // Catch: all -> 0x004d
            goto L_0x000f
        L_0x0069:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch: all -> 0x004d
            kotlin.io.CloseableKt.closeFinally(r0, r3)
            goto L_0x0075
        L_0x006f:
            throw r11     // Catch: all -> 0x0070
        L_0x0070:
            r12 = move-exception
            kotlin.io.CloseableKt.closeFinally(r0, r11)
            throw r12
        L_0x0075:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ds2.convert(java.lang.Object):java.lang.Object");
    }
}
