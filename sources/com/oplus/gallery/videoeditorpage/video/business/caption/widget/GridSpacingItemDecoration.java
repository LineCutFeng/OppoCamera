package com.oplus.gallery.videoeditorpage.video.business.caption.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GridSpacingItemDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/caption/widget/GridSpacingItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class GridSpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public int f15726a;
    public final int b;
    public final int c;
    public final boolean d = false;

    public GridSpacingItemDecoration(int i, int i2, int i3) {
        this.f15726a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f15726a;
        int i2 = childAdapterPosition % i;
        boolean z = this.d;
        int i3 = 0;
        int i4 = this.b;
        int i5 = this.c;
        if (z) {
            rect.left = i4 - ((i2 * i4) / i);
            rect.right = ((i2 + 1) * i4) / i;
            if (childAdapterPosition >= i) {
                i3 = i5;
            }
            rect.top = i3;
            rect.bottom = i5;
            return;
        }
        int i6 = (i2 * i4) / i;
        int i7 = i4 - (((i2 + 1) * i4) / i);
        if (ResourceUtils.e(view.getContext())) {
            rect.left = i7;
            rect.right = i6;
        } else {
            rect.left = i6;
            rect.right = i7;
        }
        if (childAdapterPosition >= this.f15726a) {
            i3 = i5;
        }
        rect.top = i3;
    }
}
