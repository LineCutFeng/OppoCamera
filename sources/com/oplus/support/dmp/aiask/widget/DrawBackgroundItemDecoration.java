package com.oplus.support.dmp.aiask.widget;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.wr4;
import com.oplus.dmp.sdk.aiask.data.GalleryReference;
import com.oplus.support.dmp.aiask.adapter.PanelEmptyViewHolder;
import com.oplus.support.dmp.aiask.adapter.PanelMoreTextViewHolder;
import com.oplus.support.dmp.aiask.adapter.PanelMoreViewHolder;
import com.oplus.support.dmp.aiask.adapter.PanelResultAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DrawBackgroundItemDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/support/dmp/aiask/widget/DrawBackgroundItemDecoration;", "Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;", "aiaskui_release"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nDrawBackgroundItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawBackgroundItemDecoration.kt\ncom/oplus/support/dmp/aiask/widget/DrawBackgroundItemDecoration\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,159:1\n215#2,2:160\n*S KotlinDebug\n*F\n+ 1 DrawBackgroundItemDecoration.kt\ncom/oplus/support/dmp/aiask/widget/DrawBackgroundItemDecoration\n*L\n84#1:160,2\n*E\n"})
/* loaded from: classes8.dex */
public final class DrawBackgroundItemDecoration extends RecyclerView.ItemDecoration {
    public final int e;
    public final ArrayList<Integer> f = new ArrayList<>();
    public final float[] g = new float[8];

    /* renamed from: a  reason: collision with root package name */
    public final float f16060a = wr4.b(12.0f);
    public final int b = wr4.c(16);
    public final int c = wr4.c(16);
    public final int d = wr4.c(16);

    public DrawBackgroundItemDecoration(int i) {
        this.e = -7829368;
        wr4.c(16);
        this.e = i;
    }

    public final void a(boolean z, boolean z2) {
        int i;
        float f = this.f16060a;
        float[] fArr = {f, f, f, f};
        float[] fArr2 = {0.0f, 0.0f, 0.0f, 0.0f};
        if (!z2) {
            fArr = fArr2;
        }
        if (z) {
            i = 0;
        } else {
            i = fArr.length;
        }
        System.arraycopy(fArr, 0, this.g, i, fArr.length);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        boolean z;
        int i;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.oplus.support.dmp.aiask.adapter.PanelResultAdapter");
        PanelResultAdapter panelResultAdapter = (PanelResultAdapter) adapter;
        int i2 = panelResultAdapter.f16047a[childAdapterPosition];
        Set<String> keySet = panelResultAdapter.i.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        String str = ((String[]) keySet.toArray(new String[0]))[i2];
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        if (Intrinsics.areEqual(str, GalleryReference.class.getName())) {
            z = true;
        } else {
            if (Intrinsics.areEqual(str, PanelMoreViewHolder.class.getName())) {
                z2 = true;
            } else {
                z2 = Intrinsics.areEqual(str, PanelMoreTextViewHolder.class.getName());
            }
            if (z2) {
                z3 = true;
            } else {
                z3 = Intrinsics.areEqual(str, PanelEmptyViewHolder.class.getName());
            }
            if (z3) {
                z = true;
            } else {
                z = true;
            }
        }
        if (z) {
            if (panelResultAdapter.c == null) {
                panelResultAdapter.L();
            }
            if (panelResultAdapter.c[childAdapterPosition]) {
                if (childAdapterPosition == 0) {
                    rect.set(0, 0, 0, wr4.c(14));
                    return;
                } else {
                    rect.set(0, wr4.c(16), 0, wr4.c(14));
                    return;
                }
            }
        }
        if (z) {
            int i3 = childAdapterPosition - 1;
            if (i3 >= 0) {
                if (panelResultAdapter.c == null) {
                    panelResultAdapter.L();
                }
                if (panelResultAdapter.c[childAdapterPosition]) {
                    rect.set(0, wr4.c(16), 0, 0);
                }
                if (panelResultAdapter.getItemViewType(i3) == 7) {
                    rect.set(0, wr4.c(30), 0, 0);
                }
            }
        } else if (z && (i = childAdapterPosition - 1) >= 0 && panelResultAdapter.getItemViewType(i) == 7) {
            rect.set(0, wr4.c(16), 0, 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        GridLayoutManager gridLayoutManager;
        int i;
        Intrinsics.checkNotNullParameter(canvas, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        } else {
            gridLayoutManager = null;
        }
        if (gridLayoutManager != null && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
            int childCount = gridLayoutManager.getChildCount();
            HashMap hashMap = new HashMap();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = gridLayoutManager.getChildAt(i2);
                if (childAt != null) {
                    int childAdapterPosition = recyclerView.getChildAdapterPosition(childAt);
                    RecyclerView.Adapter adapter = recyclerView.getAdapter();
                    if (adapter != null) {
                        i = adapter.getItemViewType(childAdapterPosition);
                    } else {
                        i = -4;
                    }
                    if (this.f.contains(Integer.valueOf(i))) {
                        Rect rect = (Rect) hashMap.get(Integer.valueOf(i));
                        if (rect == null) {
                            rect = new Rect();
                            rect.top = Integer.MAX_VALUE;
                            rect.left = recyclerView.getLeft() + this.d;
                            rect.right = recyclerView.getRight() - this.c;
                            rect.bottom = 0;
                            hashMap.put(Integer.valueOf(i), rect);
                        }
                        rect.top = Math.min(rect.top, childAt.getTop());
                        rect.bottom = Math.max(rect.bottom, childAt.getBottom());
                    }
                }
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                Rect rect2 = (Rect) entry.getValue();
                GradientDrawable gradientDrawable = new GradientDrawable();
                a(true, true);
                a(false, true);
                float[] fArr = this.g;
                gradientDrawable.setCornerRadii(fArr);
                int i3 = this.e;
                gradientDrawable.setColor(i3);
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setColor(i3);
                if (intValue == 7) {
                    int i4 = rect2.left;
                    int i5 = rect2.top;
                    int i6 = this.b;
                    gradientDrawable.setBounds(i4, i5 - i6, rect2.right, rect2.bottom + i6);
                } else {
                    gradientDrawable.setBounds(rect2.left, rect2.top, rect2.right, rect2.bottom);
                }
                gradientDrawable.draw(canvas);
            }
        }
    }
}
