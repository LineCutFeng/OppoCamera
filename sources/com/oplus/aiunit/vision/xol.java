package com.oplus.aiunit.vision;

/* compiled from: SystemFeatureUtils.kt */
/* loaded from: classes5.dex */
public final class xol {
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002d, code lost:
        if (r0.resolveActivity(r2.getPackageManager()) != null) goto L_0x002f;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(android.content.Context r2) {
        /*
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x003b
            if (r2 != 0) goto L_0x0005
            goto L_0x0031
        L_0x0005:
            android.content.Intent r0 = new android.content.Intent     // Catch: all -> 0x003b
            r0.<init>()     // Catch: all -> 0x003b
            java.lang.String r1 = "vnd.android.cursor.item/contact"
            r0.setType(r1)     // Catch: all -> 0x003b
            java.lang.String r1 = "oplus.intent.action.INSERT_OR_EDIT_IN_MMS"
            r0.setAction(r1)     // Catch: all -> 0x003b
            android.content.pm.PackageManager r1 = r2.getPackageManager()     // Catch: all -> 0x003b
            android.content.ComponentName r1 = r0.resolveActivity(r1)     // Catch: all -> 0x003b
            if (r1 == 0) goto L_0x0020
            goto L_0x002f
        L_0x0020:
            java.lang.String r1 = "oppo.intent.action.INSERT_OR_EDIT_IN_MMS"
            r0.setAction(r1)     // Catch: all -> 0x003b
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: all -> 0x003b
            android.content.ComponentName r2 = r0.resolveActivity(r2)     // Catch: all -> 0x003b
            if (r2 == 0) goto L_0x0031
        L_0x002f:
            r2 = 1
            goto L_0x0032
        L_0x0031:
            r2 = 0
        L_0x0032:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: all -> 0x003b
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)     // Catch: all -> 0x003b
            goto L_0x0046
        L_0x003b:
            r2 = move-exception
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r2)
            java.lang.Object r2 = kotlin.Result.m99constructorimpl(r2)
        L_0x0046:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.Result.m105isFailureimpl(r2)
            if (r1 == 0) goto L_0x004f
            r2 = r0
        L_0x004f:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.xol.a(android.content.Context):boolean");
    }
}
