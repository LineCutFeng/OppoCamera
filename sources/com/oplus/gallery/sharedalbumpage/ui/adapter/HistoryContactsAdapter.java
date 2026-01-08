package com.oplus.gallery.sharedalbumpage.ui.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.hz9;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$id;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$layout;
import com.oplus.gallery.sharedalbumpage.ui.adapter.HistoryContactsAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HistoryContactsAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/adapter/HistoryContactsAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/sharedalbumpage/ui/adapter/HistoryContactsAdapter$HistoryContactsHolder;", "<init>", "()V", "HistoryContactsHolder", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class HistoryContactsAdapter extends RecyclerView.Adapter<HistoryContactsHolder> {

    /* renamed from: a  reason: collision with root package name */
    public List<hz9> f15436a;
    public Function2<? super hz9, ? super Integer, Unit> b;

    /* compiled from: HistoryContactsAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/ui/adapter/HistoryContactsAdapter$HistoryContactsHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class HistoryContactsHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final TextView f15437a;
        public final TextView b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public HistoryContactsHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.f15437a = (TextView) view.findViewById(R$id.tv_name);
            this.b = (TextView) view.findViewById(R$id.tv_number);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<hz9> list = this.f15436a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(HistoryContactsHolder historyContactsHolder, int i) {
        hz9 hz9;
        boolean z;
        HistoryContactsHolder historyContactsHolder2 = historyContactsHolder;
        Intrinsics.checkNotNullParameter(historyContactsHolder2, "holder");
        List<hz9> list = this.f15436a;
        if (list != null) {
            hz9 = list.get(i);
        } else {
            hz9 = null;
        }
        if (hz9 != null) {
            TextView textView = historyContactsHolder2.f15437a;
            String str = hz9.f5287a;
            if (textView != null) {
                String str2 = hz9.b;
                if (str2 == null || str2.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str2 = str;
                }
                textView.setText(str2);
            }
            TextView textView2 = historyContactsHolder2.b;
            if (textView2 != null) {
                textView2.setText(str);
            }
            historyContactsHolder2.itemView.setOnClickListener(new View.OnClickListener(hz9, i) { // from class: com.oplus.aiunit.vision.gz9
                public final /* synthetic */ hz9 b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function2<? super hz9, ? super Integer, Unit> function2;
                    HistoryContactsAdapter historyContactsAdapter = HistoryContactsAdapter.this;
                    Intrinsics.checkNotNullParameter(historyContactsAdapter, "this$0");
                    hz9 hz92 = this.b;
                    Intrinsics.checkNotNullParameter(hz92, "$this_apply");
                    if (bc3.a() && (function2 = historyContactsAdapter.b) != null) {
                        function2.invoke(hz92, Integer.valueOf(this.c));
                    }
                }
            });
            return;
        }
        TextView textView3 = historyContactsHolder2.f15437a;
        if (textView3 != null) {
            textView3.setText("");
        }
        TextView textView4 = historyContactsHolder2.b;
        if (textView4 != null) {
            textView4.setText("");
        }
        historyContactsHolder2.itemView.setOnClickListener(null);
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final HistoryContactsHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = z63.a(viewGroup, "parent").inflate(R$layout.recycler_history_contacts, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new HistoryContactsHolder(inflate);
    }
}
