package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThumbLineContract.kt */
/* loaded from: classes9.dex */
public final /* synthetic */ class t1m implements ThumbLineLayoutManager.b, FunctionAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r1m f10181a;

    public t1m(r1m r1m) {
        this.f10181a = r1m;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0054  */
    @Override // com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.b
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.a a(int r8) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.r1m r7 = r7.f10181a
            r7.getClass()
            com.oplus.aiunit.vision.x2m r0 = new com.oplus.aiunit.vision.x2m
            r0.<init>(r8)
            java.lang.String r1 = "ThumbLineContract"
            r2 = 2
            com.oplus.aiunit.vision.kg8.i(r1, r0, r2)
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = r7.w(r8)
            r3 = 0
            if (r0 != 0) goto L_0x0021
            com.oplus.aiunit.vision.d3m r7 = new com.oplus.aiunit.vision.d3m
            r7.<init>(r8)
            com.oplus.aiunit.vision.kg8.P(r1, r3, r7, r2)
            goto L_0x00d6
        L_0x0021:
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r4 = r7.w(r8)
            r5 = 0
            if (r4 == 0) goto L_0x0039
            com.oplus.aiunit.vision.r1m$d r6 = r7.c()
            if (r6 == 0) goto L_0x0030
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r3 = r6.f
        L_0x0030:
            boolean r3 = r4.h(r3)
            if (r3 != 0) goto L_0x0037
            goto L_0x0039
        L_0x0037:
            r3 = r5
            goto L_0x003a
        L_0x0039:
            r3 = 1
        L_0x003a:
            if (r3 == 0) goto L_0x0054
            boolean r3 = r7.D()
            if (r3 == 0) goto L_0x0045
            com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$PresentationType r3 = com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail
            goto L_0x0047
        L_0x0045:
            com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$PresentationType r3 = com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager.PresentationType.Preview
        L_0x0047:
            com.oplus.aiunit.vision.y2m r4 = new com.oplus.aiunit.vision.y2m
            r4.<init>(r8, r3)
            com.oplus.aiunit.vision.kg8.i(r1, r4, r2)
            com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a r7 = r7.o(r8, r3, r5, r0)
            goto L_0x008e
        L_0x0054:
            boolean r3 = r7.B()
            if (r3 == 0) goto L_0x0090
            com.oplus.aiunit.vision.z2m r3 = new com.oplus.aiunit.vision.z2m
            r3.<init>(r8)
            com.oplus.aiunit.vision.kg8.i(r1, r3, r2)
            com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$Placement r1 = com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager.Placement.Center
            com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$PresentationType r3 = com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager.PresentationType.Detail
            r4 = 1065353216(0x3f800000, float:1.0)
            com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$g r0 = r7.p(r4, r0, r1, r3)
            com.oplus.gallery.photo_page.ui.section.thumblinesection.b r7 = r7.d
            double r3 = r7.d(r8, r3)
            float r7 = r0.f14518a
            float r1 = (float) r2
            float r1 = r7 / r1
            double r1 = (double) r1
            double r5 = (double) r7
            double r5 = r5 * r3
            double r1 = r1 - r5
            androidx.core.util.Pools$SimplePool<com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a> r7 = com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.a.f
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            kotlin.Pair r7 = kotlin.TuplesKt.to(r7, r0)
            java.util.Map r7 = kotlin.collections.MapsKt.mapOf(r7)
            int r0 = (int) r1
            com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a r7 = com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager.a.C0856a.a(r7, r8, r0)
        L_0x008e:
            r3 = r7
            goto L_0x00d6
        L_0x0090:
            boolean r3 = r7.D()
            if (r3 == 0) goto L_0x00a5
            com.oplus.aiunit.vision.a3m r3 = new com.oplus.aiunit.vision.a3m
            r3.<init>(r8)
            com.oplus.aiunit.vision.kg8.i(r1, r3, r2)
            com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$PresentationType r1 = com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager.PresentationType.Thumbnail
            com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a r7 = r7.o(r8, r1, r5, r0)
            goto L_0x008e
        L_0x00a5:
            boolean r3 = r7.C()
            if (r3 == 0) goto L_0x00c7
            com.oplus.aiunit.vision.b3m r3 = new com.oplus.aiunit.vision.b3m
            r3.<init>(r8)
            com.oplus.aiunit.vision.kg8.i(r1, r3, r2)
            com.oplus.aiunit.vision.eng$a r1 = r7.x()
            if (r1 == 0) goto L_0x00c0
            com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a r3 = r7.r(r1)
            if (r3 == 0) goto L_0x00c0
            goto L_0x00d6
        L_0x00c0:
            com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$PresentationType r1 = com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager.PresentationType.Preview
            com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a r7 = r7.o(r8, r1, r5, r0)
            goto L_0x008e
        L_0x00c7:
            com.oplus.aiunit.vision.c3m r3 = new com.oplus.aiunit.vision.c3m
            r3.<init>(r8)
            com.oplus.aiunit.vision.kg8.i(r1, r3, r2)
            com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager$PresentationType r1 = com.oplus.gallery.photo_page.ui.section.thumblinesection.PhotoCoordinateLayoutInfoManager.PresentationType.Preview
            com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a r7 = r7.o(r8, r1, r5, r0)
            goto L_0x008e
        L_0x00d6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t1m.a(int):com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineLayoutManager$a");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ThumbLineLayoutManager.b) || !(obj instanceof FunctionAdapter)) {
            return false;
        }
        return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f10181a, r1m.class, "onCoordinateSelectionLayoutInfo", "onCoordinateSelectionLayoutInfo(I)Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineLayoutManager$AnchorLayoutInfo;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
