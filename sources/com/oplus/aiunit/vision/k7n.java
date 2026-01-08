package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: UriImageRegionDecoderRequest.kt */
/* loaded from: classes9.dex */
public final class k7n extends c7n implements bka {
    public final k5a l;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k7n(s7n s7n, k5a k5a) {
        super(s7n.b, new rxi(5, 0, 0, null, null, null, 62), s7n.c, s7n.f9791a);
        Intrinsics.checkNotNullParameter(s7n, "originalResource");
        this.l = k5a;
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final dsa b(fcb fcb, int i) {
        Intrinsics.checkNotNullParameter(fcb, "jc");
        return null;
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final int i() {
        return 0;
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, com.oplus.aiunit.vision.g52] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0057 A[Catch: all -> 0x0068, TryCatch #0 {all -> 0x0068, blocks: (B:5:0x0017, B:7:0x002e, B:9:0x0032, B:11:0x0038, B:12:0x0040, B:14:0x0044, B:16:0x004a, B:18:0x0053, B:20:0x0057, B:22:0x0063), top: B:32:0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.bka
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object request() {
        /*
            r7 = this;
            com.oplus.aiunit.vision.cy1 r0 = r7.e
            com.oplus.aiunit.vision.lyi r1 = new com.oplus.aiunit.vision.lyi
            com.oplus.aiunit.vision.k5a r2 = r7.l
            r1.<init>(r2)
            boolean r1 = r7.g(r1)
            r2 = 0
            if (r1 != 0) goto L_0x0012
            goto L_0x0096
        L_0x0012:
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch: all -> 0x0068
            com.oplus.aiunit.vision.ad2 r3 = new com.oplus.aiunit.vision.ad2     // Catch: all -> 0x0068
            java.lang.String r4 = r0.w()     // Catch: all -> 0x0068
            long r5 = r0.m     // Catch: all -> 0x0068
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: all -> 0x0068
            r3.<init>(r4, r5)     // Catch: all -> 0x0068
            boolean r4 = r7.d()     // Catch: all -> 0x0068
            if (r4 == 0) goto L_0x0040
            android.os.ParcelFileDescriptor r4 = r7.i     // Catch: all -> 0x0068
            if (r4 == 0) goto L_0x0052
            java.io.FileDescriptor r4 = r4.getFileDescriptor()     // Catch: all -> 0x0068
            if (r4 == 0) goto L_0x0052
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x0068
            com.oplus.aiunit.vision.g52 r4 = com.oplus.aiunit.vision.c95.e(r4)     // Catch: all -> 0x0068
            goto L_0x0053
        L_0x0040:
            android.os.ParcelFileDescriptor r4 = r7.i     // Catch: all -> 0x0068
            if (r4 == 0) goto L_0x0052
            java.io.FileDescriptor r4 = r4.getFileDescriptor()     // Catch: all -> 0x0068
            if (r4 == 0) goto L_0x0052
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)     // Catch: all -> 0x0068
            com.oplus.aiunit.vision.g52 r4 = com.oplus.aiunit.vision.c95.e(r4)     // Catch: all -> 0x0068
            goto L_0x0053
        L_0x0052:
            r4 = r2
        L_0x0053:
            r1.element = r4     // Catch: all -> 0x0068
            if (r4 == 0) goto L_0x0062
            java.lang.String r5 = "tombstone"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r5)     // Catch: all -> 0x0068
            r4.d = r3     // Catch: all -> 0x0068
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0068
            goto L_0x0063
        L_0x0062:
            r3 = r2
        L_0x0063:
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)     // Catch: all -> 0x0068
            goto L_0x0073
        L_0x0068:
            r3 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r3)
            java.lang.Object r3 = kotlin.Result.m99constructorimpl(r3)
        L_0x0073:
            java.lang.Throwable r3 = kotlin.Result.m102exceptionOrNullimpl(r3)
            if (r3 == 0) goto L_0x0080
            java.lang.String r4 = "UriImageRegionDecoderRequest"
            java.lang.String r5 = "RegionDecoderJob"
            com.oplus.aiunit.vision.kg8.o(r4, r5, r3)
        L_0x0080:
            r7.a()
            T r7 = r1.element
            com.oplus.aiunit.vision.qja r7 = (com.oplus.aiunit.vision.qja) r7
            if (r7 == 0) goto L_0x0096
            int r1 = r7.getWidth()
            r0.x = r1
            int r1 = r7.getHeight()
            r0.y = r1
            r2 = r7
        L_0x0096:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.k7n.request():java.lang.Object");
    }

    @Override // com.oplus.aiunit.vision.c7n
    public final void h() {
    }
}
