package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrSemanticResponseFilter.kt */
@SourceDebugExtension({"SMAP\nOcrSemanticResponseFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrSemanticResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/OcrSemanticResponseFilter$filterByRecallThreshold$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n766#2:124\n857#2,2:125\n*S KotlinDebug\n*F\n+ 1 OcrSemanticResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/OcrSemanticResponseFilter$filterByRecallThreshold$1\n*L\n76#1:124\n76#1:125,2\n*E\n"})
/* loaded from: classes7.dex */
public final class fvd extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $captionThreshold;
    final /* synthetic */ float $ocrThreshold;
    final /* synthetic */ bbi $parseData;
    final /* synthetic */ dvd $response;
    final /* synthetic */ float $threshold;
    final /* synthetic */ gvd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fvd(dvd dvd, bbi bbi, float f, float f2, gvd gvd, float f3) {
        super(0);
        this.$response = dvd;
        this.$parseData = bbi;
        this.$captionThreshold = f;
        this.$ocrThreshold = f2;
        this.this$0 = gvd;
        this.$threshold = f3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0082, code lost:
        if (r8.h >= r15) goto L_0x0086;
     */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0088 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0019 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r15 = this;
            com.oplus.aiunit.vision.dvd r0 = r15.$response
            java.util.List<T> r1 = r0.d
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            com.oplus.aiunit.vision.bbi r2 = r15.$parseData
            float r3 = r15.$captionThreshold
            float r4 = r15.$ocrThreshold
            com.oplus.aiunit.vision.gvd r5 = r15.this$0
            float r15 = r15.$threshold
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x0019:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L_0x008c
            java.lang.Object r7 = r1.next()
            r8 = r7
            com.oplus.aiunit.vision.xt0 r8 = (com.oplus.aiunit.vision.xt0) r8
            if (r2 == 0) goto L_0x0033
            com.oplus.aiunit.vision.f5l r9 = r2.d
            if (r9 == 0) goto L_0x0033
            int r10 = r8.f12256a
            com.oplus.aiunit.vision.nyc r9 = r9.a(r10)
            goto L_0x0034
        L_0x0033:
            r9 = 0
        L_0x0034:
            r10 = 4096(0x1000, float:5.74E-42)
            r11 = 1
            r12 = 0
            if (r9 == 0) goto L_0x0042
            boolean r13 = r9.c(r10)
            if (r13 != r11) goto L_0x0042
            r13 = r11
            goto L_0x0043
        L_0x0042:
            r13 = r12
        L_0x0043:
            if (r13 == 0) goto L_0x007e
            r13 = 256(0x100, float:3.59E-43)
            boolean r14 = r9.c(r13)
            if (r14 == 0) goto L_0x007e
            r14 = 0
            float r13 = r9.b(r14, r13)
            float r13 = r13 / r3
            float r9 = r9.b(r14, r10)
            float r9 = r9 / r4
            r10 = 1065353216(0x3f800000, float:1.0)
            float r14 = r13 - r10
            float r14 = com.oplus.aiunit.vision.gvd.c(r5, r14)
            float r14 = r14 * r13
            float r10 = r9 - r10
            float r10 = com.oplus.aiunit.vision.gvd.c(r5, r10)
            float r10 = r10 * r9
            float r10 = r10 + r14
            float r8 = r8.h
            int r8 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r8 < 0) goto L_0x0076
            r8 = 1069547520(0x3fc00000, float:1.5)
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 < 0) goto L_0x0085
            goto L_0x0086
        L_0x0076:
            r8 = 1072064102(0x3fe66666, float:1.8)
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 < 0) goto L_0x0085
            goto L_0x0086
        L_0x007e:
            float r8 = r8.h
            int r8 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r8 < 0) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r11 = r12
        L_0x0086:
            if (r11 == 0) goto L_0x0019
            r6.add(r7)
            goto L_0x0019
        L_0x008c:
            java.util.List r15 = kotlin.collections.CollectionsKt.toMutableList(r6)
            r0.d = r15
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.fvd.invoke():void");
    }
}
