package com.oplus.gallery.albumsetpage.base.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LinearItemGapDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/base/widget/LinearItemGapDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class LinearItemGapDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final int f13349a = 0;
    public final boolean b;
    public final int c;
    public final int d;

    public LinearItemGapDecoration(int i, int i2, boolean z) {
        this.b = z;
        this.c = i;
        this.d = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int i = this.c;
        if (i > 0) {
            rect.setEmpty();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            int absoluteAdapterPosition = ((RecyclerView.LayoutParams) layoutParams).getAbsoluteAdapterPosition();
            if (absoluteAdapterPosition >= 0) {
                int i2 = this.f13349a;
                int i3 = this.d;
                boolean z = this.b;
                if (i2 == 1) {
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        int itemCount = adapter.getItemCount();
                        if (z) {
                            if (absoluteAdapterPosition != 0) {
                                rect.bottom = i;
                            } else {
                                rect.bottom = i3;
                            }
                            if (absoluteAdapterPosition == itemCount - 1) {
                                rect.top = i3;
                                return;
                            }
                            return;
                        }
                        if (absoluteAdapterPosition != 0) {
                            rect.top = i;
                        } else {
                            rect.top = i3;
                        }
                        if (absoluteAdapterPosition == itemCount - 1) {
                            rect.bottom = i3;
                            return;
                        }
                        return;
                    }
                    return;
                }
                RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
                if (adapter2 != null) {
                    int itemCount2 = adapter2.getItemCount();
                    if (z) {
                        if (absoluteAdapterPosition != 0) {
                            rect.right = i;
                        } else {
                            rect.right = i3;
                        }
                        if (absoluteAdapterPosition == itemCount2 - 1) {
                            rect.left = i3;
                            return;
                        }
                        return;
                    }
                    if (absoluteAdapterPosition != 0) {
                        rect.left = i;
                    } else {
                        rect.left = i3;
                    }
                    if (absoluteAdapterPosition == itemCount2 - 1) {
                        rect.right = i3;
                    }
                }
            }
        }
    }
}
