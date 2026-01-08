package com.oplus.gallery.albumsetpage.base.util;

import android.view.View;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HeadAndTailPagerSnapHelper.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/albumsetpage/base/util/HeadAndTailPagerSnapHelper;", "Landroidx/recyclerview/widget/PagerSnapHelper;", "<init>", "()V", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class HeadAndTailPagerSnapHelper extends PagerSnapHelper {

    /* renamed from: a  reason: collision with root package name */
    public RecyclerView f13347a;

    @Override // androidx.recyclerview.widget.SnapHelper
    public final void attachToRecyclerView(RecyclerView recyclerView) {
        super.attachToRecyclerView(recyclerView);
        if (!Intrinsics.areEqual(this.f13347a, recyclerView)) {
            this.f13347a = recyclerView;
        }
    }

    @Override // androidx.recyclerview.widget.PagerSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int[] calculateDistanceToFinalSnap(RecyclerView.LayoutManager layoutManager, View view) {
        boolean z;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(view, "targetView");
        RecyclerView recyclerView = this.f13347a;
        if (recyclerView != null) {
            boolean canScrollHorizontally = layoutManager.canScrollHorizontally();
            boolean z2 = true;
            if (!canScrollHorizontally ? recyclerView.canScrollVertically(-1) : recyclerView.canScrollHorizontally(-1)) {
                z = false;
            } else {
                z = true;
            }
            if (!canScrollHorizontally ? recyclerView.canScrollVertically(1) : recyclerView.canScrollHorizontally(1)) {
                z2 = false;
            }
            if (z || z2) {
                return new int[]{0, 0};
            }
        }
        return super.calculateDistanceToFinalSnap(layoutManager, view);
    }
}
