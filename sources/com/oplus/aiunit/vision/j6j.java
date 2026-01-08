package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RoundRectUtil.kt */
@SourceDebugExtension({"SMAP\nRoundRectUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoundRectUtil.kt\ncom/oplus/gallery/standard_lib/graphics/RoundRectUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,64:1\n13309#2,2:65\n*S KotlinDebug\n*F\n+ 1 RoundRectUtil.kt\ncom/oplus/gallery/standard_lib/graphics/RoundRectUtil\n*L\n54#1:65,2\n*E\n"})
/* loaded from: classes10.dex */
public final class j6j {

    /* renamed from: a  reason: collision with root package name */
    public static final nve[] f5780a;
    public static int b;

    static {
        nve[] nveArr = new nve[5];
        for (int i = 0; i < 5; i++) {
            nveArr[i] = new nve();
        }
        f5780a = nveArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0052, code lost:
        if (r5 == false) goto L_0x0054;
     */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final synchronized android.graphics.Path a(android.graphics.RectF r15, float r16, boolean r17, boolean r18, boolean r19, boolean r20) {
        /*
            r0 = r15
            r1 = r16
            java.lang.Class<com.oplus.aiunit.vision.j6j> r2 = com.oplus.aiunit.vision.j6j.class
            monitor-enter(r2)
            java.lang.String r3 = "rect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r3)     // Catch: all -> 0x0071
            com.oplus.aiunit.vision.nve[] r3 = com.oplus.aiunit.vision.j6j.f5780a     // Catch: all -> 0x0071
            int r4 = r3.length     // Catch: all -> 0x0071
            r5 = 0
            r6 = r5
        L_0x0010:
            r7 = 1
            if (r6 >= r4) goto L_0x002e
            r8 = r3[r6]     // Catch: all -> 0x0071
            android.graphics.RectF r9 = r8.f7793a     // Catch: all -> 0x0071
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r15)     // Catch: all -> 0x0071
            if (r9 == 0) goto L_0x002b
            float r9 = r8.b     // Catch: all -> 0x0071
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 != 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r7 = r5
        L_0x0025:
            if (r7 == 0) goto L_0x002b
            android.graphics.Path r0 = r8.c     // Catch: all -> 0x0071
            monitor-exit(r2)
            return r0
        L_0x002b:
            int r6 = r6 + 1
            goto L_0x0010
        L_0x002e:
            int r3 = com.oplus.aiunit.vision.j6j.b     // Catch: all -> 0x0071
            int r3 = r3 + r7
            com.oplus.aiunit.vision.j6j.b = r3     // Catch: all -> 0x0071
            int r3 = r3 % 5
            com.oplus.aiunit.vision.j6j.b = r3     // Catch: all -> 0x0071
            com.oplus.aiunit.vision.nve[] r4 = com.oplus.aiunit.vision.j6j.f5780a     // Catch: all -> 0x0071
            r3 = r4[r3]     // Catch: all -> 0x0071
            r3.getClass()     // Catch: all -> 0x0071
            java.lang.String r4 = "rect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r4)     // Catch: all -> 0x0071
            android.graphics.RectF r9 = r3.f7793a     // Catch: all -> 0x0071
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r15)     // Catch: all -> 0x0071
            if (r4 == 0) goto L_0x0054
            float r4 = r3.b     // Catch: all -> 0x0071
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 != 0) goto L_0x0052
            r5 = r7
        L_0x0052:
            if (r5 != 0) goto L_0x006d
        L_0x0054:
            r9.set(r15)     // Catch: all -> 0x0071
            r3.b = r1     // Catch: all -> 0x0071
            android.graphics.Path r8 = new android.graphics.Path     // Catch: all -> 0x0071
            r8.<init>()     // Catch: all -> 0x0071
            r3.c = r8     // Catch: all -> 0x0071
            float r10 = r3.b     // Catch: all -> 0x0071
            r11 = r17
            r12 = r18
            r13 = r19
            r14 = r20
            com.coui.appcompat.roundRect.COUIShapePath.getRoundRectPath(r8, r9, r10, r11, r12, r13, r14)     // Catch: all -> 0x0071
        L_0x006d:
            android.graphics.Path r0 = r3.c     // Catch: all -> 0x0071
            monitor-exit(r2)
            return r0
        L_0x0071:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j6j.a(android.graphics.RectF, float, boolean, boolean, boolean, boolean):android.graphics.Path");
    }

    public static Path b(Rect rect, float f) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return a(new RectF(rect), f, true, true, true, true);
    }
}
