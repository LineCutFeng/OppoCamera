package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.chip.COUIChip;
import com.oplus.aiunit.vision.vg4;
import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.collagepage.R$layout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CollageSolutionTypeViewBinder.kt */
/* loaded from: classes8.dex */
public final class sg4 extends RecyclerView.Adapter<a> {

    /* renamed from: a  reason: collision with root package name */
    public List<vg4.a> f9917a;
    public final Function1<SolutionType, Unit> b;

    /* compiled from: CollageSolutionTypeViewBinder.kt */
    /* loaded from: classes8.dex */
    public static final class a extends RecyclerView.ViewHolder {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, MapController.ITEM_LAYER_TAG);
        }
    }

    public sg4(List list, ug4 ug4) {
        Intrinsics.checkNotNullParameter(list, "data");
        Intrinsics.checkNotNullParameter(ug4, "onItemClick");
        this.f9917a = list;
        this.b = ug4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f9917a.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(a aVar, int i) {
        COUIChip cOUIChip;
        a aVar2 = aVar;
        Intrinsics.checkNotNullParameter(aVar2, "holder");
        vg4.a aVar3 = this.f9917a.get(i);
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(aVar3, "solutionTypeViewData");
        View view = aVar2.itemView;
        COUIChip cOUIChip2 = null;
        if (view instanceof COUIChip) {
            cOUIChip = (COUIChip) view;
        } else {
            cOUIChip = null;
        }
        if (cOUIChip != null) {
            cOUIChip.setChecked(aVar3.c);
        }
        View view2 = aVar2.itemView;
        if (view2 instanceof COUIChip) {
            cOUIChip2 = (COUIChip) view2;
        }
        if (cOUIChip2 != null) {
            cOUIChip2.setText(aVar3.b);
        }
        aVar2.itemView.setOnClickListener(new rg4(0, this, aVar3));
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final a onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.item_collage_solution_type_view, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new a(inflate);
    }
}
