package com.oplus.gallery.albumsetpage.selection.pictures.preview.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SelectionPreviewTopGapDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/selection/pictures/preview/ui/SelectionPreviewTopGapDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SelectionPreviewTopGapDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final int f13395a;

    public SelectionPreviewTopGapDecoration(int i) {
        this.f13395a = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        boolean z;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(rect, view, recyclerView, state);
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != -1) {
            int itemCount = state.getItemCount();
            int i3 = 0;
            if (recyclerView.getLayoutDirection() == 1) {
                z = true;
            } else {
                z = false;
            }
            int i4 = this.f13395a;
            if (childAdapterPosition == 0) {
                if (z) {
                    i2 = i4;
                } else {
                    i2 = 0;
                }
                rect.left = i2;
                if (!z) {
                    i3 = i4;
                }
                rect.right = i3;
            } else if (childAdapterPosition == itemCount - 1) {
                if (z) {
                    i = 0;
                } else {
                    i = i4;
                }
                rect.left = i;
                if (z) {
                    i3 = i4;
                }
                rect.right = i3;
            } else {
                rect.left = i4;
                rect.right = i4;
            }
        }
    }
}
