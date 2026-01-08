package com.oplus.gallery.videoeditorpage.video.business.speeder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.x3l;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.video.business.speeder.CurveSpeedRecyclerViewAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CurveSpeedRecyclerViewAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/speeder/CurveSpeedRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/videoeditorpage/video/business/speeder/CurveSpeedRecyclerViewAdapter$ViewHolder;", "ViewHolder", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCurveSpeedRecyclerViewAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CurveSpeedRecyclerViewAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/speeder/CurveSpeedRecyclerViewAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,100:1\n350#2,7:101\n*S KotlinDebug\n*F\n+ 1 CurveSpeedRecyclerViewAdapter.kt\ncom/oplus/gallery/videoeditorpage/video/business/speeder/CurveSpeedRecyclerViewAdapter\n*L\n42#1:101,7\n*E\n"})
/* loaded from: classes11.dex */
public final class CurveSpeedRecyclerViewAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15798a;
    public final List<x3l> b;
    public Function2<? super View, ? super Integer, Unit> c;

    /* compiled from: CurveSpeedRecyclerViewAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/speeder/CurveSpeedRecyclerViewAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public final class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final ImageView f15799a;
        public final TextView b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.speeder_recycler_item_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f15799a = (ImageView) findViewById;
            View findViewById2 = view.findViewById(R$id.speeder_recycler_item_name_tv);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.b = (TextView) findViewById2;
        }
    }

    public CurveSpeedRecyclerViewAdapter(Context context, List<x3l> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "changeSpeedCurveInfoList");
        this.f15798a = context;
        this.b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(ViewHolder viewHolder, int i) {
        TextView textView;
        ViewHolder viewHolder2 = viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "holder");
        x3l x3l = this.b.get(i);
        viewHolder2.f15799a.setImageDrawable(x3l.e);
        String str = x3l.f11957a;
        TextView textView2 = viewHolder2.b;
        textView2.setText(str);
        CharSequence text = textView2.getText();
        if (text instanceof TextView) {
            textView = (TextView) text;
        } else {
            textView = null;
        }
        if (textView != null) {
            textView.setTextDirection(5);
        }
        boolean z = x3l.f;
        Context context = this.f15798a;
        ImageView imageView = viewHolder2.f15799a;
        if (z) {
            textView2.setTextColor(ContextCompat.getColor(context, R$color.white));
            imageView.setSelected(true);
        } else {
            textView2.setTextColor(ContextCompat.getColor(context, R$color.videoeditor_speed_tv_unselect_color));
            imageView.setSelected(false);
        }
        viewHolder2.itemView.setOnClickListener(new View.OnClickListener(i) { // from class: com.oplus.aiunit.vision.m05
            public final /* synthetic */ int b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CurveSpeedRecyclerViewAdapter curveSpeedRecyclerViewAdapter = CurveSpeedRecyclerViewAdapter.this;
                Intrinsics.checkNotNullParameter(curveSpeedRecyclerViewAdapter, "this$0");
                Function2<? super View, ? super Integer, Unit> function2 = curveSpeedRecyclerViewAdapter.c;
                if (function2 != null) {
                    function2.invoke(view, Integer.valueOf(this.b));
                }
            }
        });
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f15798a).inflate(R$layout.videoeditor_speeder_recycler_view_item_layout, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new ViewHolder(inflate);
    }

    public final int z() {
        int i = 0;
        for (x3l x3l : this.b) {
            if (x3l.f) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
