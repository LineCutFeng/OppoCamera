package com.oplus.aiunit.vision;

import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.business_lib.drag.ItemDragHelper;

/* compiled from: ItemDragHelper.kt */
/* loaded from: classes8.dex */
public final class lbb implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ItemDragHelper f6696a;

    public lbb(ItemDragHelper itemDragHelper) {
        this.f6696a = itemDragHelper;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView.LayoutManager layoutManager;
        int i;
        ItemDragHelper itemDragHelper = this.f6696a;
        if (!itemDragHelper.r.get()) {
            View view = itemDragHelper.p;
            boolean z = false;
            if (!(view == null || (recyclerView2 = itemDragHelper.b) == null || (layoutManager = recyclerView2.getLayoutManager()) == null || !layoutManager.canScrollVertically())) {
                Rect rect = itemDragHelper.u;
                layoutManager.calculateItemDecorationsForChild(view, rect);
                int i2 = (int) (((float) itemDragHelper.d.top) + itemDragHelper.i);
                int paddingTop = (i2 - rect.top) - recyclerView2.getPaddingTop();
                float f = itemDragHelper.i;
                if ((f >= 0.0f || paddingTop >= 0) && (f <= 0.0f || (paddingTop = ((view.getHeight() + i2) + rect.bottom) - (recyclerView2.getHeight() - recyclerView2.getPaddingBottom())) <= 0)) {
                    paddingTop = 0;
                }
                if (paddingTop != 0) {
                    if (paddingTop > 0) {
                        i = 4;
                    } else {
                        i = -4;
                    }
                    RecyclerView recyclerView3 = itemDragHelper.b;
                    if (recyclerView3 != null) {
                        recyclerView3.scrollBy(0, i);
                    }
                    z = true;
                }
            }
            if (z && (recyclerView = itemDragHelper.b) != null) {
                recyclerView.removeCallbacks(this);
                ViewCompat.postOnAnimation(recyclerView, this);
            }
        }
    }
}
