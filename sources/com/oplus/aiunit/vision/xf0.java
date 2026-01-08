package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.AlbumGroupSortFragment;
import com.oplus.gallery.basebiz.widget.AlbumRecycleView;
import com.oplus.gallery.business_lib.drag.DragItemTouchHelperCallback;
import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumGroupSortFragment.kt */
@SourceDebugExtension({"SMAP\nAlbumGroupSortFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumGroupSortFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortFragment$initView$1\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,218:1\n315#2:219\n329#2,4:220\n316#2:224\n*S KotlinDebug\n*F\n+ 1 AlbumGroupSortFragment.kt\ncom/oplus/gallery/albumsetpage/allalbum/ui/albumgroupsort/AlbumGroupSortFragment$initView$1\n*L\n190#1:219\n190#1:220,4\n190#1:224\n*E\n"})
/* loaded from: classes8.dex */
public final class xf0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ View $view;
    final /* synthetic */ AlbumGroupSortFragment this$0;

    /* compiled from: AlbumGroupSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ AlbumGroupSortFragment this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AlbumGroupSortFragment albumGroupSortFragment) {
            super(0);
            this.this$0 = albumGroupSortFragment;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "albumGroupSortList initView  " + ydb.h(this.this$0.O);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xf0(View view, AlbumGroupSortFragment albumGroupSortFragment) {
        super(0);
        this.$view = view;
        this.this$0 = albumGroupSortFragment;
    }

    public static final void invoke$lambda$0(AlbumGroupSortFragment albumGroupSortFragment, View view) {
        Intrinsics.checkNotNullParameter(albumGroupSortFragment, "this$0");
        PanelDialog.g gVar = albumGroupSortFragment.D;
        if (gVar != null) {
            gVar.t0();
        }
    }

    public static final void invoke$lambda$2(AlbumGroupSortFragment albumGroupSortFragment, View view) {
        List<? extends kg0> list;
        List<kg0> filterNotNull;
        Intrinsics.checkNotNullParameter(albumGroupSortFragment, "this$0");
        kg8.c("AlbumGroupSortFragment", 3, new a(albumGroupSortFragment));
        if (albumGroupSortFragment.O.size() == 0) {
            DraggableListAdapter<kg0> draggableListAdapter = albumGroupSortFragment.C;
            if (!(draggableListAdapter == null || (list = draggableListAdapter.d) == null || (filterNotNull = CollectionsKt.filterNotNull(list)) == null)) {
                albumGroupSortFragment.G2().C(filterNotNull);
            }
        } else {
            albumGroupSortFragment.G2().C(albumGroupSortFragment.O);
        }
        PanelDialog.g gVar = albumGroupSortFragment.D;
        if (gVar != null) {
            gVar.t0();
        }
    }

    public static final void invoke$lambda$9$lambda$5$lambda$4(AlbumRecycleView albumRecycleView) {
        Intrinsics.checkNotNull(albumRecycleView);
        ViewGroup.LayoutParams layoutParams = albumRecycleView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = albumRecycleView.computeVerticalScrollRange();
            albumRecycleView.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.$view.findViewById(R$id.iv_cancel).setOnClickListener(new em2(this.this$0, 1));
        this.$view.findViewById(R$id.iv_save).setOnClickListener(new gm2(this.this$0, 1));
        Context context = this.this$0.getContext();
        if (context == null) {
            return null;
        }
        AlbumGroupSortFragment albumGroupSortFragment = this.this$0;
        View view = this.$view;
        int i = AlbumGroupSortFragment.P;
        albumGroupSortFragment.getClass();
        DraggableListAdapter<kg0> draggableListAdapter = new DraggableListAdapter<>(new jlb(), new yf0(albumGroupSortFragment), null);
        draggableListAdapter.C = albumGroupSortFragment;
        albumGroupSortFragment.C = draggableListAdapter;
        AlbumRecycleView albumRecycleView = (AlbumRecycleView) view.findViewById(R$id.recycler_view);
        albumRecycleView.setAdapter(albumGroupSortFragment.C);
        albumRecycleView.setLayoutManager(new LinearLayoutManager(context));
        albumRecycleView.post(new s3o(albumRecycleView, 2));
        albumGroupSortFragment.E = albumRecycleView;
        DraggableListAdapter<kg0> draggableListAdapter2 = albumGroupSortFragment.C;
        if (draggableListAdapter2 == null) {
            return null;
        }
        albumGroupSortFragment.G2().getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new kg0(1));
        arrayList.add(new kg0(2));
        arrayList.add(new kg0(3));
        arrayList.add(new kg0(4));
        draggableListAdapter2.T(arrayList.size());
        MultiTypeListAdapter.S(draggableListAdapter2, arrayList, false, 2);
        ItemTouchHelper itemTouchHelper = new ItemTouchHelper(new DragItemTouchHelperCallback(draggableListAdapter2, albumGroupSortFragment.F));
        itemTouchHelper.attachToRecyclerView(albumGroupSortFragment.E);
        albumGroupSortFragment.G = itemTouchHelper;
        return Unit.INSTANCE;
    }
}
