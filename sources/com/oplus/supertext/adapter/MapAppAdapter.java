package com.oplus.supertext.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.oplus.aiunit.vision.fda;
import com.oplus.aiunit.vision.xu;
import com.oplus.supertext.adapter.MapAppAdapter;
import com.oplus.supertext.core.data.MapAppEntity;
import com.oplus.supertext.ostatic.R$id;
import com.oplus.supertext.ostatic.R$layout;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapAppAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/supertext/adapter/MapAppAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/supertext/adapter/MapAppAdapter$MapViewHolder;", "MapViewHolder", "ostatic_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class MapAppAdapter extends RecyclerView.Adapter<MapViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final List<MapAppEntity> f16003a;
    public final fda b;

    /* compiled from: MapAppAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/supertext/adapter/MapAppAdapter$MapViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "ostatic_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes.dex */
    public final class MapViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final ImageView f16004a;
        public final TextView b;
        public final COUIButton c;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public MapViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.img_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f16004a = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.tv_name);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.b = (TextView) findViewById2;
            View findViewById3 = view.findViewById(R$id.btn_install);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.c = (COUIButton) findViewById3;
        }
    }

    public MapAppAdapter(ArrayList arrayList, xu xuVar) {
        Intrinsics.checkNotNullParameter(arrayList, "list");
        Intrinsics.checkNotNullParameter(xuVar, "listener");
        this.f16003a = arrayList;
        this.b = xuVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f16003a.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(MapViewHolder mapViewHolder, int i) {
        MapViewHolder mapViewHolder2 = mapViewHolder;
        Intrinsics.checkNotNullParameter(mapViewHolder2, "holder");
        ImageView imageView = mapViewHolder2.f16004a;
        List<MapAppEntity> list = this.f16003a;
        imageView.setImageDrawable(list.get(i).getIcon());
        mapViewHolder2.b.setText(list.get(i).getName());
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final MapViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.address_item_map, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        MapViewHolder mapViewHolder = new MapViewHolder(inflate);
        mapViewHolder.c.setOnClickListener(new View.OnClickListener(mapViewHolder) { // from class: com.oplus.aiunit.vision.s6c
            public final /* synthetic */ MapAppAdapter.MapViewHolder b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MapAppAdapter mapAppAdapter = MapAppAdapter.this;
                Intrinsics.checkNotNullParameter(mapAppAdapter, "this$0");
                MapAppAdapter.MapViewHolder mapViewHolder2 = this.b;
                Intrinsics.checkNotNullParameter(mapViewHolder2, "$viewHolder");
                mapAppAdapter.b.a(mapAppAdapter.f16003a.get(mapViewHolder2.getLayoutPosition()));
            }
        });
        return mapViewHolder;
    }
}
