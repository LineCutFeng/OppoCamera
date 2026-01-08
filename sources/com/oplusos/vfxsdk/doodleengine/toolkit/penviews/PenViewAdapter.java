package com.oplusos.vfxsdk.doodleengine.toolkit.penviews;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PenViewAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/PenViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/PenViewAdapter$PenViewHolder;", "PenViewHolder", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PenViewAdapter extends RecyclerView.Adapter<PenViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList<View> f16293a;

    /* compiled from: PenViewAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplusos/vfxsdk/doodleengine/toolkit/penviews/PenViewAdapter$PenViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "paint_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class PenViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final View f16294a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public PenViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.f16294a = view;
        }
    }

    public PenViewAdapter(LinkedList<View> linkedList) {
        Intrinsics.checkNotNullParameter(linkedList, "penViewList");
        this.f16293a = linkedList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f16293a.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(PenViewHolder penViewHolder, int i) {
        Intrinsics.checkNotNullParameter(penViewHolder, "holder");
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final PenViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.f16293a.get(i);
        Intrinsics.checkNotNullExpressionValue(view, "penViewList[viewType]");
        return new PenViewHolder(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i;
    }
}
