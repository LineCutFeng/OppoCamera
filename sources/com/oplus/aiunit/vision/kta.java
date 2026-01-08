package com.oplus.aiunit.vision;

/* compiled from: ImageFormatUtils.kt */
/* loaded from: classes8.dex */
public final class kta {
    /* JADX WARNING: Removed duplicated region for block: B:38:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a4  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final int a(java.lang.String r13) {
        /*
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            r1 = 0
            if (r0 == 0) goto L_0x000e
            return r1
        L_0x000e:
            kotlin.Result$Companion r0 = kotlin.Result.Companion     // Catch: all -> 0x0089
            java.lang.String r0 = "/IMG"
            int r0 = kotlin.text.StringsKt.q(r13, r0)     // Catch: all -> 0x0089
            if (r0 > 0) goto L_0x0019
            return r1
        L_0x0019:
            com.oplus.gallery.business_lib.model.data.fastcapture.a r0 = new com.oplus.gallery.business_lib.model.data.fastcapture.a     // Catch: all -> 0x0089
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 62
            r2 = r0
            r3 = r13
            r2.<init>(r3, r4, r6, r8, r9, r10, r12)     // Catch: all -> 0x0089
            r0.a()     // Catch: all -> 0x0089
            boolean r2 = r0.h()     // Catch: all -> 0x0089
            if (r2 != 0) goto L_0x0034
            return r1
        L_0x0034:
            com.oplus.gallery.business_lib.model.data.fastcapture.FastCaptureType r2 = r0.h     // Catch: all -> 0x0089
            com.oplus.gallery.business_lib.model.data.fastcapture.FastCaptureMode r2 = r2.getCaptureMode()     // Catch: all -> 0x0089
            boolean r2 = r2.isSuperResolution()     // Catch: all -> 0x0089
            if (r2 == 0) goto L_0x0048
            boolean r2 = com.oplus.aiunit.vision.vu7.b(r13)     // Catch: all -> 0x0089
            if (r2 == 0) goto L_0x0048
            r13 = 4
            goto L_0x0080
        L_0x0048:
            com.oplus.gallery.business_lib.model.data.fastcapture.FastCaptureType r0 = r0.h     // Catch: all -> 0x0089
            com.oplus.gallery.business_lib.model.data.fastcapture.FastCaptureMode r0 = r0.getCaptureMode()     // Catch: all -> 0x0089
            boolean r0 = r0.isSuperClear()     // Catch: all -> 0x0089
            if (r0 == 0) goto L_0x0063
            boolean r0 = com.oplus.aiunit.vision.vu7.b(r13)     // Catch: all -> 0x0089
            if (r0 != 0) goto L_0x0060
            boolean r0 = com.oplus.aiunit.vision.vu7.a(r13)     // Catch: all -> 0x0089
            if (r0 == 0) goto L_0x0063
        L_0x0060:
            r13 = 8
            goto L_0x0080
        L_0x0063:
            boolean r0 = com.oplus.aiunit.vision.vu7.b(r13)     // Catch: all -> 0x0089
            if (r0 != 0) goto L_0x007f
            boolean r0 = com.oplus.aiunit.vision.vu7.a(r13)     // Catch: all -> 0x0089
            if (r0 != 0) goto L_0x007f
            java.lang.String r0 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)     // Catch: all -> 0x0089
            java.lang.String r0 = "dng"
            boolean r13 = kotlin.text.StringsKt.i(r13, r0)     // Catch: all -> 0x0089
            if (r13 == 0) goto L_0x007d
            goto L_0x007f
        L_0x007d:
            r13 = r1
            goto L_0x0080
        L_0x007f:
            r13 = 1
        L_0x0080:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: all -> 0x0087
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)     // Catch: all -> 0x0087
            goto L_0x0096
        L_0x0087:
            r0 = move-exception
            goto L_0x008c
        L_0x0089:
            r13 = move-exception
            r0 = r13
            r13 = r1
        L_0x008c:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
        L_0x0096:
            java.lang.Throwable r0 = kotlin.Result.m102exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x00a4
            java.lang.String r13 = "ImageFormatUtils"
            java.lang.String r2 = "checkTemporaryImageFormat, failed! error="
            com.oplus.aiunit.vision.kg8.o(r13, r2, r0)
            goto L_0x00a5
        L_0x00a4:
            r1 = r13
        L_0x00a5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.kta.a(java.lang.String):int");
    }
}
