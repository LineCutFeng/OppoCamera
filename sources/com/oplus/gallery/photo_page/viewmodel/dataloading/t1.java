package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.m55;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class t1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ m55<j.c, PhotoItemViewData> $result;
    final /* synthetic */ j this$0;

    /* compiled from: PhotoDataLoadingViewModel.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ m55<j.c, PhotoItemViewData> $result;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(m55<j.c, PhotoItemViewData> m55) {
            super(0);
            this.$result = m55;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[dispatchPhotoViewDataSet] update diffedPhotoViewDataSet " + this.$result;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t1(m55<j.c, PhotoItemViewData> m55, j jVar) {
        super(0);
        this.$result = m55;
        this.this$0 = jVar;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x008f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r1v7. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // kotlin.jvm.functions.Function0
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke() {
        /*
            r14 = this;
            com.oplus.gallery.photo_page.viewmodel.dataloading.t1$a r0 = new com.oplus.gallery.photo_page.viewmodel.dataloading.t1$a
            com.oplus.aiunit.vision.m55<com.oplus.gallery.photo_page.viewmodel.dataloading.j$c, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData> r1 = r14.$result
            r0.<init>(r1)
            java.lang.String r1 = "PhotoDataLoadingViewModel"
            r2 = 7
            com.oplus.aiunit.vision.kg8.x(r1, r2, r0)
            com.oplus.aiunit.vision.m55<com.oplus.gallery.photo_page.viewmodel.dataloading.j$c, com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData> r0 = r14.$result
            com.oplus.aiunit.vision.z55 r7 = new com.oplus.aiunit.vision.z55
            com.oplus.aiunit.vision.y55<DATA> r1 = r0.c
            long r2 = r1.f12411a
            int r4 = r1.b
            kotlin.ranges.IntRange r5 = r1.c
            java.util.List<DATA> r6 = r1.d
            r1 = r7
            r1.<init>(r2, r4, r5, r6)
            com.oplus.aiunit.vision.li5 r0 = r0.d
            if (r0 == 0) goto L_0x008b
            java.util.List<com.oplus.aiunit.vision.ki5> r1 = r0.c
            if (r1 == 0) goto L_0x008b
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = kotlin.collections.CollectionsKt.h(r1)
            r2.<init>(r3)
            java.util.Iterator r1 = r1.iterator()
        L_0x0036:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x008f
            java.lang.Object r3 = r1.next()
            com.oplus.aiunit.vision.ki5 r3 = (com.oplus.aiunit.vision.ki5) r3
            boolean r4 = r3 instanceof com.oplus.aiunit.vision.ki5.a
            if (r4 == 0) goto L_0x0052
            com.oplus.gallery.photo_page.viewmodel.dataloading.i$b r4 = new com.oplus.gallery.photo_page.viewmodel.dataloading.i$b
            com.oplus.aiunit.vision.ki5$a r3 = (com.oplus.aiunit.vision.ki5.a) r3
            int r5 = r3.f6327a
            int r3 = r3.b
            r4.<init>(r5, r3)
            goto L_0x0081
        L_0x0052:
            boolean r4 = r3 instanceof com.oplus.aiunit.vision.ki5.d
            if (r4 == 0) goto L_0x0062
            com.oplus.gallery.photo_page.viewmodel.dataloading.i$d r4 = new com.oplus.gallery.photo_page.viewmodel.dataloading.i$d
            com.oplus.aiunit.vision.ki5$d r3 = (com.oplus.aiunit.vision.ki5.d) r3
            int r5 = r3.f6330a
            int r3 = r3.b
            r4.<init>(r5, r3)
            goto L_0x0081
        L_0x0062:
            boolean r4 = r3 instanceof com.oplus.aiunit.vision.ki5.c
            if (r4 == 0) goto L_0x0072
            com.oplus.gallery.photo_page.viewmodel.dataloading.i$c r4 = new com.oplus.gallery.photo_page.viewmodel.dataloading.i$c
            com.oplus.aiunit.vision.ki5$c r3 = (com.oplus.aiunit.vision.ki5.c) r3
            int r5 = r3.f6329a
            int r3 = r3.b
            r4.<init>(r5, r3)
            goto L_0x0081
        L_0x0072:
            boolean r4 = r3 instanceof com.oplus.aiunit.vision.ki5.b
            if (r4 == 0) goto L_0x0085
            com.oplus.gallery.photo_page.viewmodel.dataloading.i$a r4 = new com.oplus.gallery.photo_page.viewmodel.dataloading.i$a
            com.oplus.aiunit.vision.ki5$b r3 = (com.oplus.aiunit.vision.ki5.b) r3
            int r5 = r3.f6328a
            int r3 = r3.b
            r4.<init>(r5, r3)
        L_0x0081:
            r2.add(r4)
            goto L_0x0036
        L_0x0085:
            kotlin.NoWhenBranchMatchedException r14 = new kotlin.NoWhenBranchMatchedException
            r14.<init>()
            throw r14
        L_0x008b:
            java.util.List r2 = java.util.Collections.emptyList()
        L_0x008f:
            r13 = r2
            com.oplus.gallery.photo_page.viewmodel.dataloading.d2 r1 = new com.oplus.gallery.photo_page.viewmodel.dataloading.d2
            r2 = -1
            if (r0 == 0) goto L_0x009a
            long r4 = r0.f6778a
            r9 = r4
            goto L_0x009b
        L_0x009a:
            r9 = r2
        L_0x009b:
            if (r0 == 0) goto L_0x009f
            long r2 = r0.b
        L_0x009f:
            r11 = r2
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            r8 = r1
            r8.<init>(r9, r11, r13)
            com.oplus.aiunit.vision.lj5 r0 = new com.oplus.aiunit.vision.lj5
            com.oplus.aiunit.vision.v2h r2 = new com.oplus.aiunit.vision.v2h
            r2.<init>(r7)
            long r3 = r1.f14581a
            r0.<init>(r3, r1, r2)
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r14 = r14.this$0
            androidx.lifecycle.MutableLiveData<com.oplus.aiunit.vision.lj5> r14 = r14.g
            com.oplus.aiunit.vision.bd2.f(r14, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.dataloading.t1.invoke():void");
    }
}
