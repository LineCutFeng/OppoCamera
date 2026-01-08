package com.oplus.aiunit.vision;

/* compiled from: SharedConditionManager.kt */
/* loaded from: classes11.dex */
public final class aik {
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x004d  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.lnl a() {
        /*
            com.oplus.aiunit.vision.au3 r0 = com.oplus.aiunit.vision.au3.d()
            r0.getClass()
            boolean r0 = com.oplus.aiunit.vision.au3.m()
            r1 = 1
            java.lang.String r2 = "SharedConditionManager"
            r3 = 0
            r4 = 0
            if (r0 != 0) goto L_0x0018
            java.lang.String r0 = "permissionCheck, shared sync not authorized, return false"
            com.oplus.aiunit.vision.kg8.e(r2, r0, r4)
            goto L_0x003b
        L_0x0018:
            android.content.Context r0 = com.oplus.aiunit.vision.zt4.f13129a
            if (r0 == 0) goto L_0x001d
            goto L_0x0023
        L_0x001d:
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r4
        L_0x0023:
            boolean r0 = com.oplus.aiunit.vision.z7j.d(r0)
            if (r0 != 0) goto L_0x002f
            java.lang.String r0 = "permissionCheck, don't have storage permission, return false"
            com.oplus.aiunit.vision.kg8.e(r2, r0, r4)
            goto L_0x003b
        L_0x002f:
            boolean r0 = com.oplus.aiunit.vision.z7j.c()
            r0 = r0 ^ r1
            if (r0 == 0) goto L_0x003d
            java.lang.String r0 = "permissionCheck, don't have hasManageExternalStorage, return false"
            com.oplus.aiunit.vision.kg8.e(r2, r0, r4)
        L_0x003b:
            r0 = r3
            goto L_0x003e
        L_0x003d:
            r0 = r1
        L_0x003e:
            if (r0 != 0) goto L_0x004d
            java.lang.String r0 = "checkState, permissionCheck=false"
            com.oplus.aiunit.vision.kg8.K(r2, r0, r4)
            com.oplus.aiunit.vision.lnl r0 = new com.oplus.aiunit.vision.lnl
            r1 = 102(0x66, float:1.43E-43)
            r0.<init>(r3, r1)
            return r0
        L_0x004d:
            com.oplus.aiunit.vision.au3 r0 = com.oplus.aiunit.vision.au3.d()
            boolean r0 = r0.o(r3)
            if (r0 != 0) goto L_0x0064
            java.lang.String r0 = "checkState, isSharedAlbumEnable=false"
            com.oplus.aiunit.vision.kg8.K(r2, r0, r4)
            com.oplus.aiunit.vision.lnl r0 = new com.oplus.aiunit.vision.lnl
            r1 = 108(0x6c, float:1.51E-43)
            r0.<init>(r3, r1)
            return r0
        L_0x0064:
            boolean r0 = com.oplus.aiunit.vision.vid.d()
            if (r0 != 0) goto L_0x0077
            java.lang.String r0 = "checkState, isUseOpenNetwork=false"
            com.oplus.aiunit.vision.kg8.K(r2, r0, r4)
            com.oplus.aiunit.vision.lnl r0 = new com.oplus.aiunit.vision.lnl
            r1 = 103(0x67, float:1.44E-43)
            r0.<init>(r3, r1)
            return r0
        L_0x0077:
            com.oplus.aiunit.vision.lnl r0 = new com.oplus.aiunit.vision.lnl
            r0.<init>(r1, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.aik.a():com.oplus.aiunit.vision.lnl");
    }
}
