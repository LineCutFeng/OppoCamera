package com.oplus.gallery.sharepage.moreshare.adaptor;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.j26;
import com.oplus.aiunit.vision.k26;
import com.oplus.aiunit.vision.l26;
import com.oplus.aiunit.vision.x6k;
import com.oplus.aiunit.vision.ys;
import com.oplus.gallery.sharepage.R$layout;
import com.oplus.gallery.sharepage.moreshare.widget.EmptyPinnedItemViewHolder;
import com.oplus.gallery.sharepage.moreshare.widget.ItemViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: EditItemAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/sharepage/moreshare/adaptor/EditItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditItemAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15473a;
    public final List<l26> b;
    public final x6k c;

    public EditItemAdapter(Context context, ArrayList arrayList, x6k x6k) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "itemDataList");
        Intrinsics.checkNotNullParameter(x6k, "shareData");
        this.f15473a = context;
        this.b = arrayList;
        this.c = x6k;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return RangesKt.coerceAtLeast(this.b.size(), 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.b.isEmpty()) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        k26 k26;
        Intrinsics.checkNotNullParameter(viewHolder, "holder");
        List<l26> list = this.b;
        if (i < list.size()) {
            l26 l26 = list.get(i);
            if (viewHolder instanceof ItemViewHolder) {
                x6k x6k = this.c;
                j26 j26 = new j26(x6k, i);
                if (x6k.g == 1) {
                    k26 = new k26(x6k, viewHolder);
                } else {
                    k26 = null;
                }
                ys ysVar = l26.b;
                int i2 = ItemViewHolder.m;
                ((ItemViewHolder) viewHolder).D(ysVar, j26, k26, null);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        if (i == 1) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.empty_pinned_resolver_item, viewGroup, false);
            Intrinsics.checkNotNull(inflate);
            return new EmptyPinnedItemViewHolder(inflate);
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.resolver_app_item, viewGroup, false);
        Intrinsics.checkNotNull(inflate2);
        return new ItemViewHolder(inflate2, this.f15473a, this, this.c.g);
    }
}
