package com.oplus.gallery.standard_lib.baselist.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l99;
import com.oplus.aiunit.vision.yge;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GridItemGapDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/standard_lib/baselist/view/GridItemGapDecoration;", "Lcom/oplus/gallery/standard_lib/baselist/view/ItemGapDecoration;", "libui_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class GridItemGapDecoration extends ItemGapDecoration {
    public final l99 b;
    public GridLayoutManager.SpanSizeLookup c;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GridItemGapDecoration(l99 l99) {
        super(l99);
        Intrinsics.checkNotNullParameter(l99, "detail");
        this.b = l99;
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration
    public final void a(Rect rect, View view, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        l99 l99 = this.b;
        boolean z2 = false;
        if (l99.b == 1) {
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.c;
            if (spanSizeLookup == null || spanSizeLookup.getSpanSize(i) != 1) {
                z = false;
            } else {
                z = true;
            }
            if (z && l99.c > 1) {
                z2 = true;
            }
        }
        if (!z2) {
            kg8.K("GridItemGapDecoration", yge.a(new StringBuilder("resetFooterOffsets return, count="), l99.b, " itemPosition=", i), null);
        } else {
            d(view, i, rect);
        }
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration
    public void b(Rect rect, View view, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        if (!e()) {
            kg8.K("GridItemGapDecoration", yge.a(new StringBuilder("getHeaderItemOffsets return, count="), this.b.f5942a, " itemPosition=", i), null);
        } else {
            d(view, i, rect);
        }
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration
    public void c(Rect rect, View view, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        d(view, i, rect);
    }

    public final void d(View view, int i, Rect rect) {
        int i2;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        l99 l99 = this.b;
        float[] fArr = l99.i;
        if (fArr != null && fArr.length >= l99.c * 2) {
            if (e()) {
                i2 = i % l99.c;
            } else {
                i2 = (i - l99.f5942a) % l99.c;
            }
            int i3 = i2 * 2;
            int i4 = (int) fArr[i3];
            int i5 = (int) fArr[i3 + 1];
            if (ResourceUtils.e(view.getContext())) {
                rect.right = i4;
                rect.left = i5;
                return;
            }
            rect.left = i4;
            rect.right = i5;
        }
    }

    public final boolean e() {
        boolean z;
        l99 l99 = this.b;
        if (l99.f5942a != 1) {
            return false;
        }
        GridLayoutManager.SpanSizeLookup spanSizeLookup = this.c;
        if (spanSizeLookup == null || spanSizeLookup.getSpanSize(0) != 1) {
            z = false;
        } else {
            z = true;
        }
        if (!z || l99.c <= 1) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        GridLayoutManager gridLayoutManager;
        GridLayoutManager.SpanSizeLookup spanSizeLookup;
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) layoutManager;
        } else {
            gridLayoutManager = null;
        }
        if (gridLayoutManager != null && (spanSizeLookup = gridLayoutManager.getSpanSizeLookup()) != null) {
            this.c = spanSizeLookup;
            super.getItemOffsets(rect, view, recyclerView, state);
        }
    }
}
