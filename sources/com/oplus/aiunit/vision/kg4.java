package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageSolutionRatiosViewBinder.kt */
/* loaded from: classes8.dex */
public final class kg4 extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    public List<cg4> f6294a;
    public final Function1<cg4, Unit> b;

    /* compiled from: CollageSolutionRatiosViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends DiffUtil.Callback {

        /* renamed from: a  reason: collision with root package name */
        public final List<cg4> f6295a;
        public final List<cg4> b;

        public a(List<cg4> list, List<cg4> list2) {
            Intrinsics.checkNotNullParameter(list, "oldList");
            Intrinsics.checkNotNullParameter(list2, "newList");
            this.f6295a = list;
            this.b = list2;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areContentsTheSame(int i, int i2) {
            return Intrinsics.areEqual(this.f6295a.get(i), this.b.get(i2));
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final boolean areItemsTheSame(int i, int i2) {
            return Intrinsics.areEqual(this.f6295a.get(i).c, this.b.get(i2).c);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getNewListSize() {
            return this.b.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public final int getOldListSize() {
            return this.f6295a.size();
        }
    }

    /* compiled from: CollageSolutionRatiosViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final ImageView f6296a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, MapController.ITEM_LAYER_TAG);
            this.f6296a = (ImageView) view.findViewById(R$id.ratio_item_image);
        }
    }

    public kg4(List list, ng4 ng4) {
        Intrinsics.checkNotNullParameter(list, "ratioDataList");
        Intrinsics.checkNotNullParameter(ng4, "onItemClickListener");
        this.f6294a = list;
        this.b = ng4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f6294a.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(b bVar, int i) {
        b bVar2 = bVar;
        Intrinsics.checkNotNullParameter(bVar2, "holder");
        cg4 cg4 = this.f6294a.get(i);
        bVar2.getClass();
        Intrinsics.checkNotNullParameter(cg4, "data");
        int i2 = cg4.f2782a;
        ImageView imageView = bVar2.f6296a;
        imageView.setImageResource(i2);
        imageView.setSelected(cg4.b);
        bVar2.itemView.setOnClickListener(new i1l(1, this, cg4));
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final b onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.item_collage_ratio_view, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new b(inflate);
    }
}
