package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.albumgroupsort.AlbumGroupSortFragment;
import com.oplus.gallery.business_lib.drag.DraggableListAdapter;
import com.oplus.gallery.standard_lib.baselist.view.MultiTypeListAdapter;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AlbumGroupSortFragment.kt */
/* loaded from: classes8.dex */
public final class ag0 extends Lambda implements Function1<ArrayList<kg0>, Unit> {
    final /* synthetic */ AlbumGroupSortFragment this$0;

    /* compiled from: AlbumGroupSortFragment.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ ArrayList<kg0> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList<kg0> arrayList) {
            super(0);
            this.$it = arrayList;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return z53.b(this.$it, new StringBuilder("observeData observe  "));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ag0(AlbumGroupSortFragment albumGroupSortFragment) {
        super(1);
        this.this$0 = albumGroupSortFragment;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ArrayList<kg0> arrayList) {
        invoke(arrayList);
        return Unit.INSTANCE;
    }

    public final void invoke(ArrayList<kg0> arrayList) {
        kg8.c("AlbumGroupSortFragment", 3, new a(arrayList));
        DraggableListAdapter<kg0> draggableListAdapter = this.this$0.C;
        if (draggableListAdapter != null) {
            draggableListAdapter.T(arrayList.size());
        }
        DraggableListAdapter<kg0> draggableListAdapter2 = this.this$0.C;
        if (draggableListAdapter2 != null) {
            Intrinsics.checkNotNull(arrayList);
            MultiTypeListAdapter.S(draggableListAdapter2, arrayList, false, 2);
        }
        DraggableListAdapter<kg0> draggableListAdapter3 = this.this$0.C;
        if (draggableListAdapter3 != null) {
            draggableListAdapter3.notifyDataSetChanged();
        }
    }
}
