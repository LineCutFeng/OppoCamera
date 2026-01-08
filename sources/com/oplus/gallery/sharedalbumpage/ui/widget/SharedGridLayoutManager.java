package com.oplus.gallery.sharedalbumpage.ui.widget;

import androidx.recyclerview.widget.GalleryGridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.l99;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedGridLayoutManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/widget/SharedGridLayoutManager;", "Landroidx/recyclerview/widget/GalleryGridLayoutManager;", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedGridLayoutManager extends GalleryGridLayoutManager {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SharedGridLayoutManager(RecyclerView recyclerView, l99 l99) {
        super(recyclerView, l99);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(l99, "layoutDetail");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final int computeVerticalScrollExtent(RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int computeVerticalScrollExtent = super.computeVerticalScrollExtent(state);
        return getPaddingTop() + getPaddingBottom() + computeVerticalScrollExtent;
    }
}
