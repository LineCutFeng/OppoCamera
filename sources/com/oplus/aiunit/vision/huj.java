package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.selection.pictures.viewmodel.SelectionShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import com.oplus.gallery.standard_lib.baselist.view.BaseListViewHolder;
import com.oplus.gallery.standard_lib.baselist.view.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SelectionShortcutAlbumSetDataBinding.kt */
@SourceDebugExtension({"SMAP\nSelectionShortcutAlbumSetDataBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionShortcutAlbumSetDataBinding.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionShortcutAlbumSetDataBinding\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,110:1\n147#2,8:111\n262#2,2:119\n*S KotlinDebug\n*F\n+ 1 SelectionShortcutAlbumSetDataBinding.kt\ncom/oplus/gallery/albumsetpage/selection/pictures/ui/SelectionShortcutAlbumSetDataBinding\n*L\n87#1:111,8\n92#1:119,2\n*E\n"})
/* loaded from: classes8.dex */
public final class huj extends bob<uln> {
    public final iuj f;
    public final a g;
    public final MediatorLiveData h;
    public View i;

    /* compiled from: SelectionShortcutAlbumSetDataBinding.kt */
    /* loaded from: classes8.dex */
    public static final class a extends tv1<SelectionShortcutAlbumSetViewModel> {
        public final /* synthetic */ huj n;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bundle bundle, huj huj, iuj iuj, c9e<AlbumViewData> c9e) {
            super(bundle, iuj, c9e);
            this.n = huj;
        }

        @Override // com.oplus.aiunit.vision.tv1
        public final String e() {
            return "Section_SelectionShortcutAlbumSetDataBinding";
        }

        /* Return type fixed from 'com.oplus.gallery.albumsetpage.shortcutalbum.ShortcutAlbumSetViewModel' to match base method */
        @Override // com.oplus.aiunit.vision.tv1
        public final SelectionShortcutAlbumSetViewModel g() {
            return (SelectionShortcutAlbumSetViewModel) new ViewModelProvider(this.n.f.f.invoke()).get(SelectionShortcutAlbumSetViewModel.class);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public huj(Context context, Bundle bundle, iuj iuj, c9e<AlbumViewData> c9e) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iuj, "onCallbackGetter");
        Intrinsics.checkNotNullParameter(c9e, "shortcutAlbumItemListener");
        this.f = iuj;
        a aVar = new a(bundle, this, iuj, c9e);
        this.g = aVar;
        this.h = aVar.k;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final gy1 c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this;
    }

    @Override // com.oplus.aiunit.vision.gy1
    public final void e(BaseViewHolder baseViewHolder, int i, uln uln) {
        Intrinsics.checkNotNullParameter((BaseListViewHolder) baseViewHolder, "itemViewHolder");
    }

    @Override // com.oplus.aiunit.vision.bob
    public final View j(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.album_selection_shortcut_item, viewGroup, false);
        this.i = inflate;
        COUIRecyclerView cOUIRecyclerView = (COUIRecyclerView) inflate.findViewById(R$id.recycler_view);
        if (cOUIRecyclerView != null) {
            Intrinsics.checkNotNull(cOUIRecyclerView);
            this.g.c(cOUIRecyclerView);
        }
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }
}
