package com.oplus.aiunit.vision;

/* compiled from: DngToJpgConverter.kt */
/* loaded from: classes11.dex */
public final class xo5 {
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:7:0x0021 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: android.graphics.Bitmap */
    /* JADX DEBUG: Multi-variable search result rejected for r4v9, resolved type: android.graphics.Bitmap */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0059  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.graphics.Bitmap a(java.io.File r4) {
        /*
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x002d
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: all -> 0x002d
            r1.<init>()     // Catch: all -> 0x002d
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888     // Catch: all -> 0x002d
            r1.inPreferredConfig = r2     // Catch: all -> 0x002d
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: all -> 0x002d
            r2.<init>(r4)     // Catch: all -> 0x002d
            android.graphics.Bitmap r4 = android.graphics.BitmapFactory.decodeStream(r2, r0, r1)     // Catch: all -> 0x0025
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0023
            kotlin.io.CloseableKt.closeFinally(r2, r0)     // Catch: all -> 0x0021
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0021
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)     // Catch: all -> 0x0021
            goto L_0x003a
        L_0x0021:
            r1 = move-exception
            goto L_0x0030
        L_0x0023:
            r1 = move-exception
            goto L_0x0027
        L_0x0025:
            r1 = move-exception
            r4 = r0
        L_0x0027:
            throw r1     // Catch: all -> 0x0028
        L_0x0028:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r2, r1)     // Catch: all -> 0x0021
            throw r3     // Catch: all -> 0x0021
        L_0x002d:
            r4 = move-exception
            r1 = r4
            r4 = r0
        L_0x0030:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r1)
            java.lang.Object r1 = kotlin.Result.m99constructorimpl(r1)
        L_0x003a:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r1)
            if (r1 == 0) goto L_0x0059
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r2 = "[decodeDng] decodeDng failed: "
            r4.<init>(r2)
            java.lang.String r1 = r1.getMessage()
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            java.lang.String r1 = "DngToJpgConverter"
            r2 = 3
            com.oplus.aiunit.vision.kg8.l(r1, r2, r4, r0)
            goto L_0x005a
        L_0x0059:
            r0 = r4
        L_0x005a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xo5.a(java.io.File):android.graphics.Bitmap");
    }
}
