package com.oplus.aiunit.vision;

import android.graphics.Rect;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FaceClusterUtil.kt */
@SourceDebugExtension({"SMAP\nFaceClusterUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceClusterUtil.kt\ncom/oplus/gallery/framework/abilities/scan/utils/FaceClusterUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n1855#2:119\n1855#2,2:120\n1856#2:122\n*S KotlinDebug\n*F\n+ 1 FaceClusterUtil.kt\ncom/oplus/gallery/framework/abilities/scan/utils/FaceClusterUtil\n*L\n39#1:119\n43#1:120,2\n39#1:122\n*E\n"})
/* loaded from: classes9.dex */
public final class fn7 {
    @JvmStatic
    public static final int a(Rect rect, Rect rect2) {
        Rect rect3 = new Rect();
        if (!rect3.setIntersect(rect, rect2)) {
            return 0;
        }
        int height = rect3.height() * rect3.width();
        int height2 = rect.height() * rect.width();
        if ((((float) Math.abs(height - height2)) * 1.0f) / ((float) height2) < 0.3f) {
            return height;
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0047, code lost:
        if (r7.equals(r6.i) == true) goto L_0x004b;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.ArrayList b(java.util.List r13, java.util.ArrayList r14) {
        /*
            java.lang.String r0 = "queryFaceInfoList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "newCvFaceClusters"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            kotlin.jvm.internal.Ref$IntRef r1 = new kotlin.jvm.internal.Ref$IntRef
            r1.<init>()
            java.util.Iterator r14 = r14.iterator()
        L_0x0019:
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto L_0x009f
            java.lang.Object r2 = r14.next()
            com.oplus.aiunit.vision.w15 r2 = (com.oplus.aiunit.vision.w15) r2
            r3 = 0
            r1.element = r3
            r4 = r13
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
            r5 = 0
        L_0x0030:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L_0x008a
            java.lang.Object r6 = r4.next()
            com.oplus.aiunit.vision.w15 r6 = (com.oplus.aiunit.vision.w15) r6
            java.lang.String r7 = r2.i
            if (r7 == 0) goto L_0x004a
            java.lang.String r8 = r6.i
            boolean r7 = r7.equals(r8)
            r8 = 1
            if (r7 != r8) goto L_0x004a
            goto L_0x004b
        L_0x004a:
            r8 = r3
        L_0x004b:
            if (r8 == 0) goto L_0x0030
            int r7 = r2.g
            int r8 = r6.g
            if (r7 <= r8) goto L_0x0030
            float r7 = (float) r7
            r9 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7 * r9
            float r8 = (float) r8
            float r7 = r7 / r8
            android.graphics.Rect r8 = new android.graphics.Rect
            int r9 = r6.O
            float r9 = (float) r9
            float r9 = r9 * r7
            int r9 = (int) r9
            int r10 = r6.P
            float r10 = (float) r10
            float r10 = r10 * r7
            int r10 = (int) r10
            int r11 = r6.Q
            float r11 = (float) r11
            float r11 = r11 * r7
            int r11 = (int) r11
            int r12 = r6.R
            float r12 = (float) r12
            float r12 = r12 * r7
            int r7 = (int) r12
            r8.<init>(r9, r10, r11, r7)
            android.graphics.Rect r7 = r2.b
            android.graphics.Rect r9 = r2.c
            int r7 = a(r7, r8)
            int r8 = a(r9, r8)
            int r7 = kotlin.ranges.RangesKt.coerceAtLeast(r7, r8)
            int r8 = r1.element
            if (r7 <= r8) goto L_0x0030
            r1.element = r7
            r5 = r6
            goto L_0x0030
        L_0x008a:
            if (r5 == 0) goto L_0x0019
            com.oplus.aiunit.vision.en7 r3 = new com.oplus.aiunit.vision.en7
            r3.<init>(r1)
            java.lang.String r4 = "FaceClusterUtil"
            r6 = 3
            com.oplus.aiunit.vision.kg8.c(r4, r6, r3)
            c(r5, r2)
            r0.add(r5)
            goto L_0x0019
        L_0x009f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fn7.b(java.util.List, java.util.ArrayList):java.util.ArrayList");
    }

    @JvmStatic
    public static final void c(w15 w15, w15 w152) {
        Intrinsics.checkNotNullParameter(w15, "oldCvFaceCluster");
        Intrinsics.checkNotNullParameter(w152, "newCvFaceCluster");
        hta hta = w152.b0;
        if (hta != null) {
            w15.c(hta);
            w15.S = w152.S;
            w15.j = w152.j;
            w15.D = w152.D;
            w15.b(hta.i);
        }
    }
}
