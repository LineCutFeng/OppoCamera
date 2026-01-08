package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionResponseFilter.kt */
@SourceDebugExtension({"SMAP\nCaptionResponseFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/CaptionResponseFilter$filterByRecallThreshold$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,376:1\n766#2:377\n857#2,2:378\n*S KotlinDebug\n*F\n+ 1 CaptionResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/CaptionResponseFilter$filterByRecallThreshold$1\n*L\n146#1:377\n146#1:378,2\n*E\n"})
/* loaded from: classes7.dex */
public final class u13 extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $captionThreshold;
    final /* synthetic */ float $clipThreshold;
    final /* synthetic */ bbi $parseData;
    final /* synthetic */ p03 $response;
    final /* synthetic */ float $threshold;
    final /* synthetic */ y13 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public u13(p03 p03, bbi bbi, float f, float f2, y13 y13, float f3) {
        super(0);
        this.$response = p03;
        this.$parseData = bbi;
        this.$clipThreshold = f;
        this.$captionThreshold = f2;
        this.this$0 = y13;
        this.$threshold = f3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005a, code lost:
        if (r9.h >= r0) goto L_0x00c3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00c5 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x001b A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r17 = this;
            r0 = r17
            com.oplus.aiunit.vision.p03 r1 = r0.$response
            java.util.List<T> r2 = r1.d
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            com.oplus.aiunit.vision.bbi r3 = r0.$parseData
            float r4 = r0.$clipThreshold
            float r5 = r0.$captionThreshold
            com.oplus.aiunit.vision.y13 r6 = r0.this$0
            float r0 = r0.$threshold
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x001b:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto L_0x00ca
            java.lang.Object r8 = r2.next()
            r9 = r8
            com.oplus.aiunit.vision.xt0 r9 = (com.oplus.aiunit.vision.xt0) r9
            if (r3 == 0) goto L_0x0035
            com.oplus.aiunit.vision.f5l r10 = r3.d
            if (r10 == 0) goto L_0x0035
            int r11 = r9.f12256a
            com.oplus.aiunit.vision.nyc r10 = r10.a(r11)
            goto L_0x0036
        L_0x0035:
            r10 = 0
        L_0x0036:
            r11 = 256(0x100, float:3.59E-43)
            r12 = 1
            if (r10 == 0) goto L_0x0043
            boolean r14 = r10.c(r11)
            if (r14 != r12) goto L_0x0043
            r14 = r12
            goto L_0x0044
        L_0x0043:
            r14 = 0
        L_0x0044:
            r15 = 512(0x200, float:7.17E-43)
            if (r14 != 0) goto L_0x005d
            if (r10 == 0) goto L_0x0052
            boolean r14 = r10.c(r15)
            if (r14 != r12) goto L_0x0052
            r14 = r12
            goto L_0x0053
        L_0x0052:
            r14 = 0
        L_0x0053:
            if (r14 == 0) goto L_0x0056
            goto L_0x005d
        L_0x0056:
            float r9 = r9.h
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 < 0) goto L_0x00c2
            goto L_0x00c3
        L_0x005d:
            r14 = 0
            r12 = 16
            float r12 = r10.b(r14, r12)
            float r12 = r12 / r4
            int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r16 != 0) goto L_0x006c
            r16 = 1
            goto L_0x006e
        L_0x006c:
            r16 = 0
        L_0x006e:
            if (r16 == 0) goto L_0x0074
            r16 = 1067030938(0x3f99999a, float:1.2)
            goto L_0x0077
        L_0x0074:
            r16 = 1065940419(0x3f88f5c3, float:1.07)
        L_0x0077:
            float r16 = r16 * r4
            r13 = 32
            float r13 = r10.b(r14, r13)
            float r13 = r13 / r16
            float r12 = java.lang.Math.max(r12, r13)
            java.lang.String r13 = r1.b
            java.lang.String r11 = "_location_time"
            boolean r11 = kotlin.text.StringsKt.i(r13, r11)
            if (r11 == 0) goto L_0x0094
            float r10 = r10.b(r14, r15)
            goto L_0x009a
        L_0x0094:
            r11 = 256(0x100, float:3.59E-43)
            float r10 = r10.b(r14, r11)
        L_0x009a:
            float r10 = r10 / r5
            r11 = 1065353216(0x3f800000, float:1.0)
            float r13 = r12 - r11
            float r13 = com.oplus.aiunit.vision.y13.c(r6, r13)
            float r13 = r13 * r12
            float r11 = r10 - r11
            float r11 = com.oplus.aiunit.vision.y13.c(r6, r11)
            float r11 = r11 * r10
            float r11 = r11 + r13
            float r9 = r9.h
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 < 0) goto L_0x00b9
            r9 = 1073741824(0x40000000, float:2.0)
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 < 0) goto L_0x00c2
            goto L_0x00c0
        L_0x00b9:
            r9 = 1074161254(0x40066666, float:2.1)
            int r9 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r9 < 0) goto L_0x00c2
        L_0x00c0:
            r12 = 1
            goto L_0x00c3
        L_0x00c2:
            r12 = 0
        L_0x00c3:
            if (r12 == 0) goto L_0x001b
            r7.add(r8)
            goto L_0x001b
        L_0x00ca:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r7)
            r1.d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.u13.invoke():void");
    }
}
