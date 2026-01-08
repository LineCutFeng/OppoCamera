package com.oplus.gallery.videoeditorpage.video.business.caption.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinearSpacingItemDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/widget/LinearSpacingItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class LinearSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final int f15727a;
    public final boolean b = false;

    public LinearSpacingItemDecoration(int i) {
        this.f15727a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        LinearLayoutManager linearLayoutManager;
        LinearLayoutManager linearLayoutManager2;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int itemCount = state.getItemCount();
        boolean z = this.b;
        int i = 0;
        Integer num = null;
        int i2 = this.f15727a;
        if (z) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                linearLayoutManager2 = (LinearLayoutManager) layoutManager;
            } else {
                linearLayoutManager2 = null;
            }
            if (linearLayoutManager2 != null) {
                num = Integer.valueOf(linearLayoutManager2.getOrientation());
            }
            if (num != null && num.intValue() == 1) {
                if (childAdapterPosition == 0) {
                    i = i2;
                }
                rect.top = i;
                rect.bottom = i2;
            } else if (num != null && num.intValue() == 0) {
                if (childAdapterPosition == 0) {
                    i = i2;
                }
                rect.left = i;
                rect.right = i2;
            }
        } else {
            if (childAdapterPosition < itemCount - 1) {
                i = i2;
            }
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if (layoutManager2 instanceof LinearLayoutManager) {
                linearLayoutManager = (LinearLayoutManager) layoutManager2;
            } else {
                linearLayoutManager = null;
            }
            if (linearLayoutManager != null) {
                num = Integer.valueOf(linearLayoutManager.getOrientation());
            }
            if (num != null && num.intValue() == 1) {
                rect.bottom = i;
            } else if (num == null || num.intValue() != 0) {
            } else {
                if (ResourceUtils.e(view.getContext())) {
                    rect.left = i;
                } else {
                    rect.right = i;
                }
            }
        }
    }
}
