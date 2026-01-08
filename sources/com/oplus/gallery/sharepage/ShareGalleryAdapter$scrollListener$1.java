package com.oplus.gallery.sharepage;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.qmi;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: ShareGalleryAdapter.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/sharepage/ShareGalleryAdapter$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShareGalleryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter$scrollListener$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,1045:1\n55#2,4:1046\n*S KotlinDebug\n*F\n+ 1 ShareGalleryAdapter.kt\ncom/oplus/gallery/sharepage/ShareGalleryAdapter$scrollListener$1\n*L\n136#1:1046,4\n*E\n"})
/* loaded from: classes10.dex */
public final class ShareGalleryAdapter$scrollListener$1 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareGalleryAdapter f15470a;

    public ShareGalleryAdapter$scrollListener$1(ShareGalleryAdapter shareGalleryAdapter) {
        this.f15470a = shareGalleryAdapter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        ShareGalleryAdapter.ItemViewHolder itemViewHolder;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ShareGalleryAdapter shareGalleryAdapter = this.f15470a;
        ShareGalleryRecyclerView shareGalleryRecyclerView = shareGalleryAdapter.f15505a;
        if (shareGalleryRecyclerView != null) {
            RecyclerView.LayoutManager layoutManager = shareGalleryRecyclerView.getLayoutManager();
            if (layoutManager != null) {
                int coerceAtLeast = RangesKt.coerceAtLeast(shareGalleryAdapter.r.f15469a - 1, 0);
                shareGalleryAdapter.e.invoke(Integer.valueOf(RangesKt.coerceIn(qmi.a(layoutManager), 0, coerceAtLeast)), Integer.valueOf(RangesKt.coerceIn(qmi.b(layoutManager), 0, coerceAtLeast)));
            }
            int childCount = recyclerView.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(recyclerView.getChildAt(i3));
                if (childViewHolder instanceof ShareGalleryAdapter.ItemViewHolder) {
                    itemViewHolder = (ShareGalleryAdapter.ItemViewHolder) childViewHolder;
                } else {
                    itemViewHolder = null;
                }
                if (itemViewHolder != null) {
                    itemViewHolder.D();
                }
            }
        }
    }
}
