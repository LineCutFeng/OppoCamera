package com.oplus.gallery.photopagerindicator;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.gallery.photopagerindicator.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPagerIndicatorAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photopagerindicator/IndicatorInnerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photopagerindicator/IndicatorInnerAdapter$ViewHolder;", "ViewHolder", "photopager_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes10.dex */
public final class IndicatorInnerAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final a<a.AbstractC0978a> f15228a;

    /* compiled from: PhotoPagerIndicatorAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photopagerindicator/IndicatorInnerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photopager_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes10.dex */
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final a.AbstractC0978a f15229a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(a.AbstractC0978a aVar) {
            super(aVar.f15238a);
            Intrinsics.checkNotNullParameter(aVar, "indicatorViewHolder");
            this.f15229a = aVar;
        }
    }

    /* compiled from: PhotoPagerIndicatorAdapter.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ IndicatorInnerAdapter this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(IndicatorInnerAdapter indicatorInnerAdapter) {
            super(1);
            this.this$0 = indicatorInnerAdapter;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            this.this$0.notifyItemChanged(i);
        }
    }

    public IndicatorInnerAdapter(a<a.AbstractC0978a> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "indicatorAdapter");
        this.f15228a = aVar;
        a aVar2 = new a(this);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
        aVar.f15237a = aVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f15228a.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        this.f15228a.getClass();
        return 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        ViewHolder viewHolder2 = viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "holder");
        a.AbstractC0978a aVar = viewHolder2.f15229a;
        aVar.b = i;
        this.f15228a.b(aVar, i);
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        return new ViewHolder(this.f15228a.c(viewGroup));
    }
}
