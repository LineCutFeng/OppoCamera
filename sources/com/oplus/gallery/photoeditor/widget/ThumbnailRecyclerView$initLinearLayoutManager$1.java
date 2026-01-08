package com.oplus.gallery.photoeditor.widget;

import android.content.Context;
import android.graphics.PointF;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThumbnailRecyclerView.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/widget/ThumbnailRecyclerView$initLinearLayoutManager$1", "Landroidx/recyclerview/widget/LinearLayoutManager;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ThumbnailRecyclerView$initLinearLayoutManager$1 extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ThumbnailRecyclerView f15165a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ThumbnailRecyclerView$initLinearLayoutManager$1(ThumbnailRecyclerView thumbnailRecyclerView, Context context, int i) {
        super(context, i, false);
        this.f15165a = thumbnailRecyclerView;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(state, "state");
        ThumbnailRecyclerView$initLinearLayoutManager$1$smoothScrollToPosition$linearSmoothScroller$1 thumbnailRecyclerView$initLinearLayoutManager$1$smoothScrollToPosition$linearSmoothScroller$1 = new LinearSmoothScroller(this.f15165a, recyclerView.getContext()) { // from class: com.oplus.gallery.photoeditor.widget.ThumbnailRecyclerView$initLinearLayoutManager$1$smoothScrollToPosition$linearSmoothScroller$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ ThumbnailRecyclerView f15166a;

            {
                this.f15166a = r1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i2) {
                return 100;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public final PointF computeScrollVectorForPosition(int i2) {
                ThumbnailRecyclerView$initLinearLayoutManager$1 thumbnailRecyclerView$initLinearLayoutManager$1 = this.f15166a.h;
                if (thumbnailRecyclerView$initLinearLayoutManager$1 != null) {
                    return thumbnailRecyclerView$initLinearLayoutManager$1.computeScrollVectorForPosition(i2);
                }
                return null;
            }
        };
        thumbnailRecyclerView$initLinearLayoutManager$1$smoothScrollToPosition$linearSmoothScroller$1.setTargetPosition(i);
        startSmoothScroll(thumbnailRecyclerView$initLinearLayoutManager$1$smoothScrollToPosition$linearSmoothScroller$1);
    }
}
