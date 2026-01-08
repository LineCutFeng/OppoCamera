package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RecyclerViewLayoutManagerExt.kt */
@SourceDebugExtension({"SMAP\nRecyclerViewLayoutManagerExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecyclerViewLayoutManagerExt.kt\ncom/oplus/gallery/foundation/util/ext/RecyclerViewLayoutManagerExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
/* loaded from: classes9.dex */
public final class qmi {
    public static final int a(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "<this>");
        View childAt = layoutManager.getChildAt(0);
        if (childAt != null) {
            return layoutManager.getPosition(childAt);
        }
        return -1;
    }

    public static final int b(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "<this>");
        View childAt = layoutManager.getChildAt(layoutManager.getChildCount() - 1);
        if (childAt != null) {
            return layoutManager.getPosition(childAt);
        }
        return -1;
    }

    public static final void c(RecyclerView recyclerView) {
        boolean z;
        if (recyclerView.getScrollState() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            recyclerView.stopScroll();
            recyclerView.stopNestedScroll();
        }
    }
}
