package com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.oplus.aiunit.vision.kg0;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.b;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumGroupSortFragment.kt */
/* loaded from: classes8.dex */
public final class a implements b.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AlbumGroupSortFragment f13329a;

    public a(AlbumGroupSortFragment albumGroupSortFragment) {
        this.f13329a = albumGroupSortFragment;
    }

    @Override // com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.b.a
    public final void a(kg0 kg0, BaseListViewHolder baseListViewHolder) {
        Intrinsics.checkNotNullParameter(kg0, "viewData");
        Intrinsics.checkNotNullParameter(baseListViewHolder, "holder");
        ItemTouchHelper itemTouchHelper = this.f13329a.G;
        if (itemTouchHelper != null) {
            itemTouchHelper.startDrag(baseListViewHolder);
        }
    }
}
