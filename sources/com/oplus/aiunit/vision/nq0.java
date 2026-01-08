package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class nq0 implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7712a;
    public final /* synthetic */ LifecycleOwner b;

    public /* synthetic */ nq0(LifecycleOwner lifecycleOwner, int i) {
        this.f7712a = i;
        this.b = lifecycleOwner;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0029, code lost:
        if (r3 == false) goto L_0x002b;
     */
    @Override // androidx.lifecycle.Observer
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onChanged(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.f7712a
            r1 = 2
            r2 = 0
            r3 = 1
            java.lang.String r4 = "this$0"
            androidx.lifecycle.LifecycleOwner r9 = r9.b
            switch(r0) {
                case 0: goto L_0x000f;
                default: goto L_0x000d;
            }
        L_0x000d:
            goto L_0x0084
        L_0x000f:
            com.oplus.gallery.photo_page.ui.section.playback.AlterPlaybackThumbProgressController r9 = (com.oplus.gallery.photo_page.ui.section.playback.AlterPlaybackThumbProgressController) r9
            com.oplus.aiunit.vision.qch r10 = (com.oplus.aiunit.vision.qch) r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r4)
            if (r10 != 0) goto L_0x0019
            goto L_0x0083
        L_0x0019:
            boolean r0 = r10.o
            if (r0 != 0) goto L_0x002b
            com.oplus.aiunit.vision.qch r0 = r9.f
            if (r0 == 0) goto L_0x0028
            int r4 = r10.e
            int r0 = r0.e
            if (r4 != r0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r3 = r2
        L_0x0029:
            if (r3 != 0) goto L_0x007e
        L_0x002b:
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r0 = r9.b()
            com.oplus.gallery.photo_page.viewmodel.dataloading.j r0 = r0.H()
            com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = com.oplus.aiunit.vision.e7j.f(r0)
            if (r0 != 0) goto L_0x003a
            goto L_0x007e
        L_0x003a:
            com.oplus.gallery.foundation.util.collections.ExtraMap r3 = r0.k
            java.lang.String r4 = "videoDurationInSec"
            r5 = 0
            r7 = 2
            r8 = 0
            long r3 = com.oplus.gallery.foundation.util.collections.ExtraMap.getLong$default(r3, r4, r5, r7, r8)
            r5 = 1
            long r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r5)
            com.oplus.aiunit.vision.cla<com.oplus.gallery.photo_page.ui.PhotoFragment, com.oplus.gallery.photo_page.viewmodel.PhotoViewModel> r0 = r9.f14453a
            android.content.Context r0 = r0.P()
            if (r0 == 0) goto L_0x005e
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L_0x005e
            r0.getConfiguration()
        L_0x005e:
            double r3 = (double) r3
            double r3 = kotlin.math.MathKt.a(r3)
            r5 = 4614838538166547251(0x400b333333333333, double:3.4)
            double r3 = r3 * r5
            double r0 = (double) r1
            double r3 = r3 + r0
            r0 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r3 = r3 + r0
            int r0 = (int) r3
            r1 = 3
            r3 = 32
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r3)
            com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar r1 = r9.c
            r1.setSliceMaxCount(r0)
            r1.f(r2)
        L_0x007e:
            r9.c(r10)
            r9.f = r10
        L_0x0083:
            return
        L_0x0084:
            com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController r9 = (com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController) r9
            com.oplus.aiunit.vision.vod r10 = (com.oplus.aiunit.vision.vod) r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r4)
            java.lang.String r0 = "originalCoverItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            android.graphics.Bitmap r0 = r10.f11359a
            if (r0 == 0) goto L_0x00ab
            boolean r0 = r0.isRecycled()
            if (r0 != r3) goto L_0x009b
            r2 = r3
        L_0x009b:
            if (r2 == 0) goto L_0x009e
            goto L_0x00ab
        L_0x009e:
            long r0 = r9.b0
            long r2 = r10.b
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x00b6
            android.graphics.Bitmap r10 = r10.f11359a
            r9.c0 = r10
            goto L_0x00b6
        L_0x00ab:
            com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController$k r0 = new com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController$k
            r0.<init>(r9, r10)
            java.lang.String r9 = "EditorOliveUIController"
            r10 = 0
            com.oplus.aiunit.vision.kg8.P(r9, r10, r0, r1)
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.nq0.onChanged(java.lang.Object):void");
    }
}
