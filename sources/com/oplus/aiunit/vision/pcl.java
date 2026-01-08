package com.oplus.aiunit.vision;

/* compiled from: StorageManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class pcl {
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0060  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.os.storage.StorageVolume[] a(android.content.Context r4) {
        /*
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch: all -> 0x0041
            kotlin.Lazy r1 = com.oplus.aiunit.vision.gbn.f4514a     // Catch: all -> 0x0041
            r1 = 26
            r2 = 1
            boolean r1 = com.oplus.aiunit.vision.gbn.f(r1, r2)     // Catch: all -> 0x0041
            if (r1 == 0) goto L_0x002c
            if (r4 == 0) goto L_0x0017
            java.lang.String r1 = "storage"
            java.lang.Object r4 = r4.getSystemService(r1)     // Catch: all -> 0x0041
            goto L_0x0018
        L_0x0017:
            r4 = r0
        L_0x0018:
            boolean r1 = r4 instanceof android.os.storage.StorageManager     // Catch: all -> 0x0041
            if (r1 == 0) goto L_0x001f
            android.os.storage.StorageManager r4 = (android.os.storage.StorageManager) r4     // Catch: all -> 0x0041
            goto L_0x0020
        L_0x001f:
            r4 = r0
        L_0x0020:
            if (r4 == 0) goto L_0x003b
            com.oplus.wrapper.os.storage.StorageManager r1 = new com.oplus.wrapper.os.storage.StorageManager     // Catch: all -> 0x0041
            r1.<init>(r4)     // Catch: all -> 0x0041
            android.os.storage.StorageVolume[] r4 = r1.getVolumeList()     // Catch: all -> 0x0041
            goto L_0x003c
        L_0x002c:
            java.lang.Integer r4 = com.oplus.aiunit.vision.a9n.a()     // Catch: all -> 0x0041
            if (r4 == 0) goto L_0x003b
            int r4 = r4.intValue()     // Catch: all -> 0x0041
            android.os.storage.StorageVolume[] r4 = com.oplus.aiunit.vision.ocl.a(r4)     // Catch: all -> 0x0041
            goto L_0x003c
        L_0x003b:
            r4 = r0
        L_0x003c:
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)     // Catch: all -> 0x0041
            goto L_0x004c
        L_0x0041:
            r4 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            java.lang.Object r4 = kotlin.Result.m99constructorimpl(r4)
        L_0x004c:
            java.lang.Throwable r1 = kotlin.Result.m102exceptionOrNullimpl(r4)
            if (r1 == 0) goto L_0x0059
            java.lang.String r2 = "StorageManagerWrapper"
            java.lang.String r3 = "getVolumeList, e:"
            com.oplus.aiunit.vision.q8j.f(r2, r3, r1)
        L_0x0059:
            boolean r1 = kotlin.Result.m105isFailureimpl(r4)
            if (r1 == 0) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r0 = r4
        L_0x0061:
            android.os.storage.StorageVolume[] r0 = (android.os.storage.StorageVolume[]) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pcl.a(android.content.Context):android.os.storage.StorageVolume[]");
    }
}
