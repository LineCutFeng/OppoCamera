package com.oplus.gallery.framework.abilities.mediadbsync.parse.expand;

/* compiled from: OpMediaExpandUtils.kt */
/* loaded from: classes9.dex */
public final class a {
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0016, code lost:
        if (com.oplus.aiunit.vision.nw7.a(r5) != false) goto L_0x001a;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(android.content.ContentResolver r4, com.oplus.aiunit.vision.jwb.a r5, com.oplus.aiunit.vision.akc r6) {
        /*
            int r0 = r5.d
            r1 = 1
            if (r0 != r1) goto L_0x0085
            boolean r0 = com.oplus.aiunit.vision.y11.i.a()
            if (r0 == 0) goto L_0x0019
            java.lang.String r5 = r5.b
            java.lang.String r0 = "mPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            boolean r5 = com.oplus.aiunit.vision.nw7.a(r5)
            if (r5 == 0) goto L_0x0019
            goto L_0x001a
        L_0x0019:
            r1 = 0
        L_0x001a:
            if (r1 != 0) goto L_0x001d
            goto L_0x0085
        L_0x001d:
            java.lang.String r5 = "readXmpMetadata() - e:"
            java.lang.String r0 = "ImageUtils"
            r1 = 0
            if (r4 == 0) goto L_0x0059
            int r2 = r6.f1965a
            java.lang.String r2 = java.lang.String.valueOf(r2)
            android.net.Uri r3 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            android.net.Uri r2 = android.net.Uri.withAppendedPath(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.String r3 = "resolver"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            java.lang.String r3 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
            java.io.InputStream r4 = r4.openInputStream(r2)     // Catch: Exception -> 0x0054
            com.oplus.aiunit.vision.erk r2 = com.oplus.aiunit.vision.c7o.b(r4)     // Catch: all -> 0x004d
            kotlin.io.CloseableKt.closeFinally(r4, r1)     // Catch: Exception -> 0x0054
            r1 = r2
            goto L_0x0074
        L_0x004d:
            r2 = move-exception
            throw r2     // Catch: all -> 0x004f
        L_0x004f:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r2)     // Catch: Exception -> 0x0054
            throw r3     // Catch: Exception -> 0x0054
        L_0x0054:
            r4 = move-exception
            com.oplus.aiunit.vision.kg8.K(r0, r5, r4)
            goto L_0x0074
        L_0x0059:
            java.lang.String r4 = r6.b
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: Exception -> 0x0070
            r2.<init>(r4)     // Catch: Exception -> 0x0070
            com.oplus.aiunit.vision.erk r4 = com.oplus.aiunit.vision.c7o.b(r2)     // Catch: all -> 0x0069
            kotlin.io.CloseableKt.closeFinally(r2, r1)     // Catch: Exception -> 0x0070
            r1 = r4
            goto L_0x0074
        L_0x0069:
            r4 = move-exception
            throw r4     // Catch: all -> 0x006b
        L_0x006b:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r4)     // Catch: Exception -> 0x0070
            throw r3     // Catch: Exception -> 0x0070
        L_0x0070:
            r4 = move-exception
            com.oplus.aiunit.vision.kg8.K(r0, r5, r4)
        L_0x0074:
            com.oplus.gallery.framework.abilities.mediadbsync.parse.expand.OpCaptureMode$a r4 = com.oplus.gallery.framework.abilities.mediadbsync.parse.expand.OpCaptureMode.Companion
            r4.getClass()
            com.oplus.gallery.framework.abilities.mediadbsync.parse.expand.OpCaptureMode r4 = com.oplus.gallery.framework.abilities.mediadbsync.parse.expand.OpCaptureMode.a.a(r1)
            com.oplus.gallery.framework.abilities.mediadbsync.parse.expand.OpCaptureMode r5 = com.oplus.gallery.framework.abilities.mediadbsync.parse.expand.OpCaptureMode.PANORAMA
            if (r4 != r5) goto L_0x0085
            r4 = 4
            r6.e = r4
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.mediadbsync.parse.expand.a.a(android.content.ContentResolver, com.oplus.aiunit.vision.jwb$a, com.oplus.aiunit.vision.akc):void");
    }
}
