package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.z55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class y extends Lambda implements Function0<z55<PhotoItemViewData>> {
    final /* synthetic */ j.c $key;
    final /* synthetic */ j.e $this_runCatching;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y(j.e eVar, j.c cVar) {
        super(0);
        this.$this_runCatching = eVar;
        this.$key = cVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0083  */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.z55<com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData> invoke() {
        /*
            r13 = this;
            com.oplus.gallery.photo_page.viewmodel.dataloading.j$e r0 = r13.$this_runCatching
            com.oplus.gallery.photo_page.viewmodel.dataloading.j$c r2 = r13.$key
            r0.getClass()
            com.oplus.gallery.photo_page.viewmodel.dataloading.a$d r13 = r2.c
            com.oplus.gallery.photo_page.viewmodel.dataloading.a$d$a r1 = com.oplus.gallery.photo_page.viewmodel.dataloading.a.d.C0873a.f14569a
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r1)
            r7 = 0
            if (r13 != 0) goto L_0x0014
            goto L_0x00e4
        L_0x0014:
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r13 = com.oplus.gallery.photo_page.viewmodel.dataloading.j.this
            com.oplus.aiunit.vision.n55<com.oplus.aiunit.vision.qlc> r1 = r13.l
            java.lang.String r8 = "PhotoDataLoadingViewModel"
            r9 = 3
            if (r1 != 0) goto L_0x0027
            com.oplus.gallery.photo_page.viewmodel.dataloading.a1 r13 = new com.oplus.gallery.photo_page.viewmodel.dataloading.a1
            r13.<init>(r2)
            com.oplus.aiunit.vision.kg8.x(r8, r9, r13)
            goto L_0x00e4
        L_0x0027:
            boolean r3 = r1.isClosed()
            if (r3 == 0) goto L_0x0037
            com.oplus.gallery.photo_page.viewmodel.dataloading.s0 r13 = new com.oplus.gallery.photo_page.viewmodel.dataloading.s0
            r13.<init>(r2, r1)
            com.oplus.aiunit.vision.kg8.x(r8, r9, r13)
            goto L_0x00e4
        L_0x0037:
            java.lang.String r4 = r2.f14591a
            int r3 = r4.length()
            r5 = 0
            if (r3 != 0) goto L_0x0042
            r3 = 1
            goto L_0x0043
        L_0x0042:
            r3 = r5
        L_0x0043:
            if (r3 == 0) goto L_0x004f
            com.oplus.gallery.photo_page.viewmodel.dataloading.t0 r13 = new com.oplus.gallery.photo_page.viewmodel.dataloading.t0
            r13.<init>(r2)
            com.oplus.aiunit.vision.kg8.x(r8, r9, r13)
            goto L_0x00e4
        L_0x004f:
            int r3 = r2.b
            int r6 = r3 + -1
            int r5 = kotlin.ranges.RangesKt.coerceAtLeast(r6, r5)
            com.oplus.aiunit.vision.vsb r6 = r13.o
            com.oplus.aiunit.vision.pzk r1 = r1.b(r5, r9, r6)
            kotlin.ranges.IntRange r5 = r1.c
            int r5 = r5.getFirst()
            int r5 = r3 - r5
            if (r5 < 0) goto L_0x0075
            java.util.List<DATA> r6 = r1.d
            int r10 = r6.size()
            if (r5 < r10) goto L_0x0070
            goto L_0x0075
        L_0x0070:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r6, r5)
            goto L_0x0076
        L_0x0075:
            r5 = r7
        L_0x0076:
            com.oplus.aiunit.vision.qlc r5 = (com.oplus.aiunit.vision.qlc) r5
            if (r5 != 0) goto L_0x0083
            com.oplus.gallery.photo_page.viewmodel.dataloading.y0 r13 = new com.oplus.gallery.photo_page.viewmodel.dataloading.y0
            r13.<init>(r2)
            com.oplus.aiunit.vision.kg8.x(r8, r9, r13)
            goto L_0x00e4
        L_0x0083:
            com.oplus.aiunit.vision.qlc r6 = com.oplus.aiunit.vision.vlc.B(r5)
            if (r6 != 0) goto L_0x0092
            com.oplus.gallery.photo_page.viewmodel.dataloading.z0 r13 = new com.oplus.gallery.photo_page.viewmodel.dataloading.z0
            r13.<init>(r2, r5)
            com.oplus.aiunit.vision.kg8.x(r8, r9, r13)
            goto L_0x00e4
        L_0x0092:
            com.oplus.aiunit.vision.fue r10 = r6.b
            java.lang.String r10 = r10.toString()
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r4)
            if (r10 != 0) goto L_0x00a7
            com.oplus.gallery.photo_page.viewmodel.dataloading.u0 r13 = new com.oplus.gallery.photo_page.viewmodel.dataloading.u0
            r13.<init>(r2, r4, r6, r5)
            com.oplus.aiunit.vision.kg8.x(r8, r9, r13)
            goto L_0x00e4
        L_0x00a7:
            com.oplus.aiunit.vision.fue r10 = r5.b
            java.lang.String r10 = r10.toString()
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)
            com.oplus.gallery.photo_page.viewmodel.dataloading.b1 r11 = new com.oplus.gallery.photo_page.viewmodel.dataloading.b1
            r11.<init>(r1)
            java.lang.String r1 = "loadDataFromFocusHintOrigin.toViewDataSnapshot"
            java.lang.Object r1 = com.oplus.gallery.photo_page.viewmodel.dataloading.j.y(r1, r11)
            com.oplus.aiunit.vision.z55 r1 = (com.oplus.aiunit.vision.z55) r1
            java.util.List<? extends DATA> r11 = r1.d
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            com.oplus.gallery.photo_page.viewmodel.dataloading.x0 r12 = new com.oplus.gallery.photo_page.viewmodel.dataloading.x0
            r12.<init>(r10)
            boolean r0 = r0.d(r10, r3, r11, r12)
            if (r0 != 0) goto L_0x00d9
            com.oplus.gallery.photo_page.viewmodel.dataloading.v0 r13 = new com.oplus.gallery.photo_page.viewmodel.dataloading.v0
            r1 = r13
            r3 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            com.oplus.aiunit.vision.kg8.x(r8, r9, r13)
            goto L_0x00e4
        L_0x00d9:
            com.oplus.gallery.photo_page.viewmodel.dataloading.w0 r0 = new com.oplus.gallery.photo_page.viewmodel.dataloading.w0
            r0.<init>(r10, r2)
            com.oplus.aiunit.vision.kg8.x(r8, r9, r0)
            r13.v = r10
            r7 = r1
        L_0x00e4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.dataloading.y.invoke():com.oplus.aiunit.vision.z55");
    }
}
