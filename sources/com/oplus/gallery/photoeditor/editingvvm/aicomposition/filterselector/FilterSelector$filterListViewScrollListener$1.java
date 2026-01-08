package com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterSelector.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterSelector$filterListViewScrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFilterSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterSelector$filterListViewScrollListener$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,850:1\n55#2,4:851\n*S KotlinDebug\n*F\n+ 1 FilterSelector.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterSelector$filterListViewScrollListener$1\n*L\n180#1:851,4\n*E\n"})
/* loaded from: classes10.dex */
public final class FilterSelector$filterListViewScrollListener$1 extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FilterSelector f14716a;

    public FilterSelector$filterListViewScrollListener$1(FilterSelector filterSelector) {
        this.f14716a = filterSelector;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        FilterSelector.d(this.f14716a, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int childCount = recyclerView.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            recyclerView.getChildAt(i3).invalidate();
        }
    }
}
