package com.oplus.gallery.sharepage.widget;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kwi;
import com.oplus.aiunit.vision.lca;
import com.oplus.aiunit.vision.rs;
import com.oplus.gallery.sharepage.R$dimen;
import com.oplus.gallery.sharepage.R$id;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HorizontalScrollPageAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/HorizontalScrollPageAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/sharepage/widget/HorizontalScrollPageAdapter$HorizontalScrollPageHolder;", "<init>", "()V", "HorizontalScrollPageHolder", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class HorizontalScrollPageAdapter extends RecyclerView.Adapter<HorizontalScrollPageHolder> {
    public ResolveInfo b;
    public rs c;
    public int d;
    public kwi g;
    public Intent h;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f15500a = new ArrayList();
    public int e = 2;
    public int f = 4;

    /* compiled from: HorizontalScrollPageAdapter.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/sharepage/widget/HorizontalScrollPageAdapter$HorizontalScrollPageHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/oplus/aiunit/vision/lca;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class HorizontalScrollPageHolder extends RecyclerView.ViewHolder implements lca {

        /* renamed from: a  reason: collision with root package name */
        public final GridLayoutManager f15501a;
        public final HorizontalScrollItemAdapter b;
        public final /* synthetic */ HorizontalScrollPageAdapter c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public HorizontalScrollPageHolder(HorizontalScrollPageAdapter horizontalScrollPageAdapter, RecyclerView recyclerView) {
            super(recyclerView);
            Intrinsics.checkNotNullParameter(recyclerView, "itemView");
            this.c = horizontalScrollPageAdapter;
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView.getContext(), horizontalScrollPageAdapter.f, 1, false);
            this.f15501a = gridLayoutManager;
            Intent intent = horizontalScrollPageAdapter.h;
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HorizontalScrollItemAdapter horizontalScrollItemAdapter = new HorizontalScrollItemAdapter(intent, context, new AsyncLayoutInflater(recyclerView.getContext()));
            Intrinsics.checkNotNullParameter(this, "listener");
            horizontalScrollItemAdapter.h = this;
            this.b = horizontalScrollItemAdapter;
            kg8.b("HorizontalScrollPageAdapter", 3, "init: pageColumns:" + horizontalScrollPageAdapter.f);
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.setAdapter(horizontalScrollItemAdapter);
            recyclerView.setHasFixedSize(true);
        }

        @Override // com.oplus.aiunit.vision.lca
        public final void b(int i, View view) {
            ResolveInfo resolveInfo;
            HorizontalScrollItemAdapter horizontalScrollItemAdapter = this.b;
            if (i >= horizontalScrollItemAdapter.getItemCount() || i < 0) {
                resolveInfo = null;
            } else {
                resolveInfo = (ResolveInfo) horizontalScrollItemAdapter.g.get(i);
            }
            HorizontalScrollPageAdapter horizontalScrollPageAdapter = this.c;
            horizontalScrollPageAdapter.b = resolveInfo;
            horizontalScrollPageAdapter.d = i;
            rs rsVar = horizontalScrollPageAdapter.c;
            if (rsVar != null) {
                rsVar.b(i, view);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size = this.f15500a.size();
        if (size <= 0) {
            return 0;
        }
        int i = this.e * this.f;
        int i2 = size / i;
        if (size % i != 0) {
            return i2 + 1;
        }
        return i2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(HorizontalScrollPageHolder horizontalScrollPageHolder, int i) {
        int i2;
        List<? extends ViewGroup> list;
        HorizontalScrollPageHolder horizontalScrollPageHolder2 = horizontalScrollPageHolder;
        Intrinsics.checkNotNullParameter(horizontalScrollPageHolder2, "holder");
        int i3 = this.e * this.f;
        int i4 = i3 * i;
        int i5 = (i + 1) * i3;
        ArrayList arrayList = this.f15500a;
        if (i5 > arrayList.size()) {
            i2 = arrayList.size();
        } else {
            i2 = (this.e * this.f) + i4;
        }
        horizontalScrollPageHolder2.f15501a.setSpanCount(this.f);
        List subList = arrayList.subList(i4, i2);
        kwi kwi = this.g;
        HorizontalScrollItemAdapter horizontalScrollItemAdapter = horizontalScrollPageHolder2.b;
        horizontalScrollItemAdapter.getClass();
        Intrinsics.checkNotNullParameter(subList, "datas");
        if (i == 0) {
            Map<String, String> map = null;
            if (kwi != null) {
                list = kwi.e;
            } else {
                list = null;
            }
            horizontalScrollItemAdapter.j = list;
            if (kwi != null) {
                map = kwi.d;
            }
            horizontalScrollItemAdapter.l = map;
        }
        Intrinsics.checkNotNullParameter(subList, "datas");
        ArrayList arrayList2 = horizontalScrollItemAdapter.g;
        arrayList2.clear();
        arrayList2.addAll(subList);
        horizontalScrollItemAdapter.notifyDataSetChanged();
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final HorizontalScrollPageHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        RecyclerView recyclerView = new RecyclerView(viewGroup.getContext());
        int dimensionPixelSize = recyclerView.getContext().getResources().getDimensionPixelSize(R$dimen.share_app_recycle_margin);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        recyclerView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        recyclerView.setLayoutParams(layoutParams);
        recyclerView.setId(R$id.send_apps_pager_recycleview);
        return new HorizontalScrollPageHolder(this, recyclerView);
    }

    public final void z(List<? extends ResolveInfo> list) {
        Intrinsics.checkNotNullParameter(list, "datas");
        ArrayList arrayList = this.f15500a;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }
}
