package com.oplus.gallery.albumsetpage.allalbum.ui;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainTabAlbumSetFragment.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/albumsetpage/allalbum/ui/MainTabAlbumSetFragment$addItemDecoration$2$1", "Lcom/oplus/gallery/standard_lib/baselist/view/ItemGapDecoration;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class MainTabAlbumSetFragment$addItemDecoration$2$1 extends ItemGapDecoration {
    @Override // com.oplus.gallery.standard_lib.baselist.view.ItemGapDecoration
    public final void c(Rect rect, View view, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(rect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(recyclerView, "parent");
        if (i > 0) {
            rect.top = (int) this.f15518a.g.top;
        }
    }
}
