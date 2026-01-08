package com.oplus.gallery.videoeditorpage.widget.ratioselector;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.ffi;
import com.oplus.aiunit.vision.z63;
import com.oplus.aiunit.vision.zbi;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.widget.ratioselector.RatioSelectorView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RatioAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/ratioselector/RatioAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/videoeditorpage/widget/ratioselector/RatioAdapter$RatioViewHolder;", "RatioViewHolder", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRatioAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RatioAdapter.kt\ncom/oplus/gallery/videoeditorpage/widget/ratioselector/RatioAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,163:1\n1#2:164\n350#3,7:165\n*S KotlinDebug\n*F\n+ 1 RatioAdapter.kt\ncom/oplus/gallery/videoeditorpage/widget/ratioselector/RatioAdapter\n*L\n81#1:165,7\n*E\n"})
/* loaded from: classes11.dex */
public final class RatioAdapter extends RecyclerView.Adapter<RatioViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public ffi f15914a;
    public final Function1<dfi, Unit> b;
    public Integer d;
    public final ArrayList c = new ArrayList();
    public boolean e = true;

    /* compiled from: RatioAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/ratioselector/RatioAdapter$RatioViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public final class RatioViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int f = 0;

        /* renamed from: a  reason: collision with root package name */
        public final Function1<dfi, Unit> f15915a;
        public final LinearLayout b;
        public final COUITextView c;
        public final ImageView d;
        public final /* synthetic */ RatioAdapter e;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.aiunit.vision.dfi, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public RatioViewHolder(RatioAdapter ratioAdapter, View view, Function1<? super dfi, Unit> function1) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            Intrinsics.checkNotNullParameter(function1, "onItemClick");
            this.e = ratioAdapter;
            this.f15915a = function1;
            View findViewById = view.findViewById(R$id.ratio_item_container);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.b = (LinearLayout) findViewById;
            View findViewById2 = view.findViewById(R$id.ratio_name);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            this.c = (COUITextView) findViewById2;
            View findViewById3 = view.findViewById(R$id.ratio_icon);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            this.d = (ImageView) findViewById3;
        }

        public final void D(dfi dfi, ffi ffi, Object obj) {
            boolean z;
            Intrinsics.checkNotNullParameter(dfi, "option");
            Intrinsics.checkNotNullParameter(ffi, "config");
            boolean areEqual = Intrinsics.areEqual(obj, (Object) 1);
            LinearLayout linearLayout = this.b;
            ImageView imageView = this.d;
            RatioAdapter ratioAdapter = this.e;
            if (areEqual) {
                boolean z2 = ratioAdapter.e;
                this.itemView.setEnabled(z2);
                linearLayout.setEnabled(z2);
                imageView.setEnabled(z2);
                return;
            }
            COUITextView cOUITextView = this.c;
            ViewGroup.LayoutParams layoutParams = cOUITextView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = ffi.b;
            cOUITextView.setLayoutParams(layoutParams2);
            cOUITextView.setText(dfi.c);
            cOUITextView.setEnabled(cOUITextView.isEnabled());
            imageView.setImageResource(dfi.d);
            Integer num = ratioAdapter.d;
            if (num != null && dfi.f3248a == num.intValue()) {
                z = true;
            } else {
                z = false;
            }
            linearLayout.setSelected(z);
            this.itemView.setSelected(z);
            imageView.setSelected(z);
            boolean z3 = ratioAdapter.e;
            this.itemView.setEnabled(z3);
            linearLayout.setEnabled(z3);
            imageView.setEnabled(z3);
            this.itemView.setOnClickListener(new zbi(1, ratioAdapter, this, dfi));
        }
    }

    public RatioAdapter(ffi ffi, RatioSelectorView.a aVar) {
        Intrinsics.checkNotNullParameter(ffi, "config");
        Intrinsics.checkNotNullParameter(aVar, "onItemClick");
        this.f15914a = ffi;
        this.b = aVar;
    }

    public final void A(Integer num) {
        boolean z;
        Iterator it = this.c.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            int i2 = ((dfi) it.next()).f3248a;
            if (num != null && i2 == num.intValue()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            notifyItemChanged(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RatioViewHolder ratioViewHolder, int i) {
        RatioViewHolder ratioViewHolder2 = ratioViewHolder;
        Intrinsics.checkNotNullParameter(ratioViewHolder2, "holder");
        ffi ffi = this.f15914a;
        int i2 = RatioViewHolder.f;
        ratioViewHolder2.D((dfi) this.c.get(i), ffi, null);
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RatioViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.videoeditor_item_ratio_option, viewGroup, false);
        Intrinsics.checkNotNull(inflate);
        return new RatioViewHolder(this, inflate, this.b);
    }

    public final void z(Integer num) {
        if (!Intrinsics.areEqual(num, this.d)) {
            Integer num2 = this.d;
            this.d = num;
            if (num2 != null) {
                A(Integer.valueOf(num2.intValue()));
            }
            A(num);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int, java.util.List] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RatioViewHolder ratioViewHolder, int i, List list) {
        RatioViewHolder ratioViewHolder2 = ratioViewHolder;
        Intrinsics.checkNotNullParameter(ratioViewHolder2, "holder");
        Intrinsics.checkNotNullParameter(list, "payloads");
        ratioViewHolder2.D((dfi) this.c.get(i), this.f15914a, list.isEmpty() ^ true ? list.get(0) : null);
    }
}
