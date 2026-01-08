package com.oplus.aiunit.vision;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineAdapter;
import com.oplus.gallery.sharepage.ShareGalleryAdapter;
import com.oplus.gallery.sharepage.f;
import com.oplus.gallery.sharepage.widget.ShareGalleryRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class d1m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3088a;
    public final /* synthetic */ RecyclerView.Adapter b;
    public final /* synthetic */ RecyclerView.ViewHolder c;

    public /* synthetic */ d1m(RecyclerView.Adapter adapter, RecyclerView.ViewHolder viewHolder, int i) {
        this.f3088a = i;
        this.b = adapter;
        this.c = viewHolder;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String id;
        boolean z;
        int i = this.f3088a;
        RecyclerView.ViewHolder viewHolder = this.c;
        RecyclerView.Adapter adapter = this.b;
        switch (i) {
            case 0:
                ThumbLineAdapter thumbLineAdapter = (ThumbLineAdapter) adapter;
                ThumbLineAdapter.BaseVH baseVH = (ThumbLineAdapter.BaseVH) viewHolder;
                Lazy<COUILinearInterpolator> lazy = ThumbLineAdapter.m;
                Intrinsics.checkNotNullParameter(thumbLineAdapter, "this$0");
                Intrinsics.checkNotNullParameter(baseVH, "$this_apply");
                int layoutPosition = baseVH.getLayoutPosition();
                Iterator it = thumbLineAdapter.d.iterator();
                while (it.hasNext()) {
                    ((ThumbLineAdapter.b) it.next()).e(layoutPosition);
                }
                return;
            default:
                ShareGalleryAdapter shareGalleryAdapter = (ShareGalleryAdapter) adapter;
                ShareGalleryAdapter.ItemViewHolder itemViewHolder = (ShareGalleryAdapter.ItemViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(shareGalleryAdapter, "this$0");
                Intrinsics.checkNotNullParameter(itemViewHolder, "$holder");
                shareGalleryAdapter.getClass();
                int layoutPosition2 = itemViewHolder.getLayoutPosition();
                ShareGalleryRecyclerView shareGalleryRecyclerView = shareGalleryAdapter.f15505a;
                if (shareGalleryRecyclerView != null) {
                    int i2 = ShareGalleryRecyclerView.f;
                    shareGalleryRecyclerView.e.b(layoutPosition2, true);
                }
                nrj nrj = shareGalleryAdapter.d;
                if (nrj.isItemSelected(layoutPosition2)) {
                    nrj.unselectItem(layoutPosition2, true);
                } else {
                    Lazy lazy2 = l7k.f6653a;
                    if (l7k.d(nrj.getSelectedItemCount() + 1, l7k.c())) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.i(Dispatchers.INSTANCE), null, new q7k(null), 2, null);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        nrj.selectItem(layoutPosition2, true);
                    } else {
                        return;
                    }
                }
                boolean isItemSelected = nrj.isItemSelected(layoutPosition2);
                itemViewHolder.b.setChecked(isItemSelected);
                kg8.i("ShareGalleryAdapter", new f(layoutPosition2, isItemSelected), 2);
                vbb a2 = shareGalleryAdapter.r.a(layoutPosition2);
                if (!(a2 == null || (id = a2.getId()) == null)) {
                    fue.b(id);
                    e01.c().b(new ArrayList());
                }
                ShareGalleryAdapter.c cVar = shareGalleryAdapter.j;
                View view2 = itemViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view2, "itemView");
                cVar.a(view2);
                return;
        }
    }
}
