package com.oplus.gallery.albumsetpage.picked;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.pressfeedback.COUIPressFeedbackHelper;
import com.oplus.aiunit.vision.bt7;
import com.oplus.aiunit.vision.j4h;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.l3h;
import com.oplus.aiunit.vision.q3h;
import com.oplus.aiunit.vision.w5h;
import com.oplus.aiunit.vision.y5h;
import com.oplus.gallery.albumsetpage.R$id;
import com.oplus.gallery.albumsetpage.R$layout;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedAlbumSetAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/albumsetpage/picked/PickedAlbumSetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/albumsetpage/picked/PickedAlbumSetViewHolder;", "albumsetpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PickedAlbumSetAdapter extends RecyclerView.Adapter<PickedAlbumSetViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13380a;
    public final l3h b;
    public final Function1<j4h, Drawable> c;
    public List<j4h> d = new ArrayList();
    public final Lazy e = LazyKt.lazy(new k3h(this));

    public PickedAlbumSetAdapter(Context context, y5h y5h, w5h.a aVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(y5h, "itemClickCallback");
        Intrinsics.checkNotNullParameter(aVar, "onEmptyDrawableGet");
        this.f13380a = context;
        this.b = y5h;
        this.c = aVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x004c, code lost:
        if (r3 == null) goto L_0x004e;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onBindViewHolder(com.oplus.gallery.albumsetpage.picked.PickedAlbumSetViewHolder r6, int r7) {
        /*
            r5 = this;
            com.oplus.gallery.albumsetpage.picked.PickedAlbumSetViewHolder r6 = (com.oplus.gallery.albumsetpage.picked.PickedAlbumSetViewHolder) r6
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy r1 = r5.e
            java.lang.Object r1 = r1.getValue()
            com.oplus.aiunit.vision.q3h r1 = (com.oplus.aiunit.vision.q3h) r1
            java.util.List<com.oplus.aiunit.vision.j4h> r2 = r5.d
            java.lang.Object r7 = r2.get(r7)
            com.oplus.aiunit.vision.j4h r7 = (com.oplus.aiunit.vision.j4h) r7
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "itemData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.jvm.functions.Function1<com.oplus.aiunit.vision.j4h, android.graphics.drawable.Drawable> r5 = r5.c
            java.lang.String r0 = "onEmptyDrawableGet"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            android.view.View r2 = r6.itemView
            com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType r3 = r7.b
            r2.setTag(r3)
            android.view.View r2 = r6.itemView
            int r3 = com.oplus.gallery.albumsetpage.R$id.albumset_picked_item_view_data_id
            r2.setTag(r3, r7)
            r2 = 0
            android.content.Context r1 = r1.f8799a
            java.lang.CharSequence r3 = r7.f5746a
            if (r3 == 0) goto L_0x004e
            int r4 = r3.length()
            if (r4 <= 0) goto L_0x0047
            r4 = 1
            goto L_0x0048
        L_0x0047:
            r4 = r2
        L_0x0048:
            if (r4 == 0) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r3 = 0
        L_0x004c:
            if (r3 != 0) goto L_0x0058
        L_0x004e:
            android.content.res.Resources r3 = r1.getResources()
            int r4 = com.oplus.gallery.basebiz.R$string.base_back_title_with_no_name
            java.lang.String r3 = r3.getString(r4)
        L_0x0058:
            android.widget.TextView r4 = r6.f13381a
            r4.setText(r3)
            android.content.res.Resources r1 = r1.getResources()
            int r3 = com.oplus.gallery.albumsetpage.R$dimen.picked_album_set_title_text_size
            float r1 = r1.getDimension(r3)
            r4.setTextSize(r2, r1)
            java.lang.String r1 = "bindingData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            android.view.View r1 = r6.itemView
            r0.<init>(r1)
            com.oplus.aiunit.vision.ax1 r1 = r7.c
            if (r1 != 0) goto L_0x007e
            goto L_0x0085
        L_0x007e:
            com.oplus.aiunit.vision.r3h r2 = new com.oplus.aiunit.vision.r3h
            r2.<init>(r7, r0, r6)
            r1.e = r2
        L_0x0085:
            com.oplus.aiunit.vision.ax1 r0 = r7.c
            if (r0 == 0) goto L_0x008f
            android.graphics.drawable.Drawable r0 = r0.d()
            if (r0 != 0) goto L_0x0096
        L_0x008f:
            java.lang.Object r5 = r5.invoke(r7)
            r0 = r5
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
        L_0x0096:
            if (r0 == 0) goto L_0x009d
            com.oplus.gallery.basebiz.widget.SlotView r5 = r6.b
            r5.setImageDrawable(r0)
        L_0x009d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.albumsetpage.picked.PickedAlbumSetAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final PickedAlbumSetViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        q3h q3h = (q3h) this.e.getValue();
        q3h.getClass();
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = ((LayoutInflater) q3h.c.getValue()).inflate(R$layout.item_picked_album_set_layout, viewGroup, false);
        bt7.a(null, inflate, new COUIPressFeedbackHelper(inflate, 0));
        Intrinsics.checkNotNull(inflate);
        PickedAlbumSetViewHolder pickedAlbumSetViewHolder = new PickedAlbumSetViewHolder(inflate);
        pickedAlbumSetViewHolder.itemView.setOnClickListener(new View.OnClickListener(q3h) { // from class: com.oplus.aiunit.vision.n3h
            public final /* synthetic */ q3h b;

            {
                this.b = r2;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j4h j4h;
                PickedAlbumSetViewHolder pickedAlbumSetViewHolder2 = PickedAlbumSetViewHolder.this;
                Intrinsics.checkNotNullParameter(pickedAlbumSetViewHolder2, "$this_apply");
                q3h q3h2 = this.b;
                Intrinsics.checkNotNullParameter(q3h2, "this$0");
                if (e8k.g()) {
                    kg8.c("PickedAlbumSetViewDataBinding", 3, o3h.INSTANCE);
                    return;
                }
                Object tag = pickedAlbumSetViewHolder2.itemView.getTag(R$id.albumset_picked_item_view_data_id);
                if (tag instanceof j4h) {
                    j4h = (j4h) tag;
                } else {
                    j4h = null;
                }
                if (j4h == null) {
                    kg8.c("PickedAlbumSetViewDataBinding", 3, p3h.INSTANCE);
                    return;
                }
                PickedAlbumSetType pickedAlbumSetType = j4h.b;
                if (pickedAlbumSetType != null) {
                    q3h2.b.a(pickedAlbumSetType, pickedAlbumSetViewHolder2.itemView);
                }
            }
        });
        return pickedAlbumSetViewHolder;
    }
}
