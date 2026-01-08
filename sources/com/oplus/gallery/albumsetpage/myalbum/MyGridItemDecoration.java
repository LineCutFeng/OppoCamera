package com.oplus.gallery.albumsetpage.myalbum;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MyGridItemDecoration.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/albumsetpage/myalbum/MyGridItemDecoration;", "Lcom/oplus/gallery/standard_lib/baselist/view/GridItemGapDecoration;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMyGridItemDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyGridItemDecoration.kt\ncom/oplus/gallery/albumsetpage/myalbum/MyGridItemDecoration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
/* loaded from: classes8.dex */
public final class MyGridItemDecoration extends GridItemGapDecoration {
    @Override // com.oplus.gallery.standard_lib.baselist.view.GridItemGapDecoration, com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration, androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        super.getItemOffsets(rect, view, recyclerView, state);
        throw null;
    }
}
