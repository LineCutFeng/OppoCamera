package com.oplus.aiunit.vision;

import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EliminateHelper.kt */
@SourceDebugExtension({"SMAP\nEliminateHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/ai/EliminateHelper\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,78:1\n29#2:79\n81#3:80\n*S KotlinDebug\n*F\n+ 1 EliminateHelper.kt\ncom/oplus/gallery/photoeditor/editingvvm/eliminate/engine/ai/EliminateHelper\n*L\n69#1:79\n69#1:80\n*E\n"})
/* loaded from: classes10.dex */
public final class z07 {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f12784a = {"SM8750", "MT6991"};

    @JvmStatic
    public static final Pair<Integer, Integer> a(int i, int i2) {
        float max = 960.0f / ((float) Math.max(i, i2));
        return new Pair<>(Integer.valueOf((int) (((float) i) * max)), Integer.valueOf((int) (max * ((float) i2))));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Throwable, android.os.Bundle, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"ConfigApiCallError"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean b(android.app.Application r8) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.content.Context r1 = r8.getApplicationContext()
            boolean r2 = r1 instanceof com.oplus.gallery.framework.app.GalleryApplication
            r3 = 0
            if (r2 == 0) goto L_0x0011
            com.oplus.gallery.framework.app.GalleryApplication r1 = (com.oplus.gallery.framework.app.GalleryApplication) r1
            goto L_0x0012
        L_0x0011:
            r1 = r3
        L_0x0012:
            if (r1 == 0) goto L_0x001b
            java.lang.Class<com.oplus.aiunit.vision.m7a> r2 = com.oplus.aiunit.vision.m7a.class
            java.lang.AutoCloseable r1 = r1.a(r2)
            goto L_0x001c
        L_0x001b:
            r1 = r3
        L_0x001c:
            com.oplus.aiunit.vision.m7a r1 = (com.oplus.aiunit.vision.m7a) r1
            r2 = 0
            r4 = 1
            if (r1 == 0) goto L_0x004b
            java.lang.String[] r5 = com.oplus.aiunit.vision.z07.f12784a     // Catch: all -> 0x0044
            r6 = 2
            kotlin.jvm.functions.Function0[] r6 = new kotlin.jvm.functions.Function0[r6]     // Catch: all -> 0x0044
            com.oplus.aiunit.vision.x07 r7 = new com.oplus.aiunit.vision.x07     // Catch: all -> 0x0044
            r7.<init>(r1)     // Catch: all -> 0x0044
            r6[r2] = r7     // Catch: all -> 0x0044
            com.oplus.aiunit.vision.y07 r7 = new com.oplus.aiunit.vision.y07     // Catch: all -> 0x0044
            r7.<init>(r1)     // Catch: all -> 0x0044
            r6[r4] = r7     // Catch: all -> 0x0044
            java.lang.String r6 = com.oplus.aiunit.vision.an2.a(r6)     // Catch: all -> 0x0044
            boolean r5 = kotlin.collections.ArraysKt.contains(r5, r6)     // Catch: all -> 0x0044
            kotlin.jdk7.AutoCloseableKt.closeFinally(r1, r3)
            if (r5 != 0) goto L_0x004b
            r1 = r4
            goto L_0x004c
        L_0x0044:
            r8 = move-exception
            throw r8     // Catch: all -> 0x0046
        L_0x0046:
            r0 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r1, r8)
            throw r0
        L_0x004b:
            r1 = r2
        L_0x004c:
            if (r1 == 0) goto L_0x0071
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "aigc_segmentation"
            r1 = 4
            com.oplus.aiunit.core.data.DetectData r0 = com.oplus.aiunit.toolkits.AISettings.getDetectData$default(r8, r0, r3, r1, r3)
            int r0 = r0.getRunType()
            if (r0 == 0) goto L_0x006d
            java.lang.String r0 = "aigc_sdinpainting"
            com.oplus.aiunit.core.data.DetectData r8 = com.oplus.aiunit.toolkits.AISettings.getDetectData$default(r8, r0, r3, r1, r3)
            int r8 = r8.getRunType()
            if (r8 != 0) goto L_0x006b
            goto L_0x006d
        L_0x006b:
            r8 = r2
            goto L_0x006e
        L_0x006d:
            r8 = r4
        L_0x006e:
            if (r8 == 0) goto L_0x0071
            r2 = r4
        L_0x0071:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.z07.b(android.app.Application):boolean");
    }
}
