package com.oplus.gallery.videoeditorpage.widget;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpacingItemDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/SpacingItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class SpacingItemDecoration extends RecyclerView.ItemDecoration {

    /* renamed from: a  reason: collision with root package name */
    public final int f15900a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public SpacingItemDecoration(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.f15900a = i;
        this.b = z;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        int i4 = 0;
        if (adapter != null) {
            i = adapter.getItemCount();
        } else {
            i = 0;
        }
        boolean z3 = true;
        if (ViewCompat.getLayoutDirection(recyclerView) == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = this.b;
        int i5 = this.f;
        int i6 = this.d;
        int i7 = this.f15900a;
        int i8 = this.e;
        int i9 = this.c;
        if (z4) {
            if (i == 1) {
                if (z) {
                    i3 = i8;
                } else {
                    i3 = i9;
                }
                rect.left = i3;
                if (z) {
                    i8 = i9;
                }
                rect.right = i8;
            } else {
                if (childAdapterPosition == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (childAdapterPosition != i - 1) {
                    z3 = false;
                }
                if (z2) {
                    if (!z) {
                        i4 = i9;
                    }
                } else if (z3 && z) {
                    i4 = i8;
                }
                rect.left = i4;
                if (z2) {
                    if (z) {
                        i7 = i9;
                    }
                } else if (z3 && !z) {
                    i7 = i8;
                }
                rect.right = i7;
            }
            rect.top = i6;
            rect.bottom = i5;
            return;
        }
        if (childAdapterPosition == 0) {
            i4 = i6;
        }
        rect.top = i4;
        if (childAdapterPosition != i - 1) {
            i5 = i7;
        }
        rect.bottom = i5;
        if (z) {
            i2 = i8;
        } else {
            i2 = i9;
        }
        rect.left = i2;
        if (z) {
            i8 = i9;
        }
        rect.right = i8;
    }
}
