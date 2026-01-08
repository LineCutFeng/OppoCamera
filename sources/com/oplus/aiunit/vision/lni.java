package com.oplus.aiunit.vision;

import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RegionGainmapHelper.kt */
@SourceDebugExtension({"SMAP\nRegionGainmapHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegionGainmapHelper.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/regiondecoder/RegionGainmapHelperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Bitmap.kt\nandroidx/core/graphics/BitmapKt\n*L\n1#1,56:1\n1#2:57\n95#3:58\n*S KotlinDebug\n*F\n+ 1 RegionGainmapHelper.kt\ncom/oplus/gallery/framework/abilities/resourcing/requester/regiondecoder/RegionGainmapHelperKt\n*L\n50#1:58\n*E\n"})
/* loaded from: classes9.dex */
public final class lni {
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x005f, code lost:
        if (r4 == null) goto L_0x0061;
     */
    @android.annotation.SuppressLint({"CheckResult"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.graphics.Bitmap a(android.graphics.Bitmap r3, android.graphics.Bitmap r4, android.graphics.Rect r5, android.graphics.Rect r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "imageRegion"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "decodeRegion"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r5)
            r0.intersect(r6)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r5 == 0) goto L_0x001e
            goto L_0x007f
        L_0x001e:
            int r5 = r0.width()
            float r5 = (float) r5
            int r1 = r6.width()
            float r1 = (float) r1
            float r5 = r5 / r1
            int r0 = r0.height()
            float r0 = (float) r0
            int r6 = r6.height()
            float r6 = (float) r6
            float r0 = r0 / r6
            android.graphics.RectF r6 = new android.graphics.RectF
            r1 = 512(0x200, float:7.17E-43)
            float r2 = (float) r1
            float r5 = r5 * r2
            float r0 = r0 * r2
            r2 = 0
            r6.<init>(r2, r2, r5, r0)
            r5 = 0
            if (r4 == 0) goto L_0x0061
            int r0 = r4.getWidth()
            if (r0 != r1) goto L_0x005a
            int r0 = r4.getHeight()
            if (r0 != r1) goto L_0x005a
            android.graphics.Bitmap$Config r0 = r4.getConfig()
            android.graphics.Bitmap$Config r2 = com.oplus.aiunit.vision.a42.f(r3)
            if (r0 != r2) goto L_0x005a
            r0 = 1
            goto L_0x005b
        L_0x005a:
            r0 = 0
        L_0x005b:
            if (r0 == 0) goto L_0x005e
            goto L_0x005f
        L_0x005e:
            r4 = r5
        L_0x005f:
            if (r4 != 0) goto L_0x0073
        L_0x0061:
            android.graphics.Bitmap$Config r4 = com.oplus.aiunit.vision.a42.f(r3)
            android.graphics.Bitmap r4 = com.oplus.aiunit.vision.w42.f(r1, r1, r4)
            if (r4 != 0) goto L_0x0073
            android.graphics.Bitmap$Config r4 = com.oplus.aiunit.vision.a42.f(r3)
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r1, r1, r4)
        L_0x0073:
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r4)
            r0.drawBitmap(r3, r5, r6, r5)
            r0.setBitmap(r5)
            r3 = r4
        L_0x007f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.lni.a(android.graphics.Bitmap, android.graphics.Bitmap, android.graphics.Rect, android.graphics.Rect):android.graphics.Bitmap");
    }
}
