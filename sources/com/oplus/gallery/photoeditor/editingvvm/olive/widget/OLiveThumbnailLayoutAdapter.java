package com.oplus.gallery.photoeditor.editingvvm.olive.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.pqd;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveThumbnailLayoutAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailLayoutAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailLayoutAdapter$CoverHolder;", "CoverHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOLiveThumbnailLayoutAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveThumbnailLayoutAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailLayoutAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,89:1\n1855#2,2:90\n*S KotlinDebug\n*F\n+ 1 OLiveThumbnailLayoutAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailLayoutAdapter\n*L\n76#1:90,2\n*E\n"})
/* loaded from: classes10.dex */
public final class OLiveThumbnailLayoutAdapter extends RecyclerView.Adapter<CoverHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14909a;
    public List<pqd> b = CollectionsKt.emptyList();

    /* compiled from: OLiveThumbnailLayoutAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/widget/OLiveThumbnailLayoutAdapter$CoverHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public final class CoverHolder extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public final AppCompatImageView f14910a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public CoverHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View findViewById = view.findViewById(R$id.oliveedit_thumbnail_item_image_view);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            this.f14910a = (AppCompatImageView) findViewById;
        }
    }

    public OLiveThumbnailLayoutAdapter(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14909a = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(CoverHolder coverHolder, int i) {
        boolean z;
        CoverHolder coverHolder2 = coverHolder;
        Intrinsics.checkNotNullParameter(coverHolder2, "holder");
        if (i < 0 || i >= this.b.size()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Bitmap bitmap = this.b.get(i).f8614a;
            if (bitmap != null) {
                coverHolder2.f14910a.setImageBitmap(bitmap);
                return;
            }
            return;
        }
        kg8.K("OLiveThumbnailLayoutAdapter", "[onBindViewHolder] position: " + i + ", not in list", null);
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final CoverHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View inflate = LayoutInflater.from(this.f14909a).inflate(R$layout.olive_edit_thumbnail_item_view_layout, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new CoverHolder(inflate);
    }

    public final void z() {
        for (pqd pqd : this.b) {
            Bitmap bitmap = pqd.f8614a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.b = CollectionsKt.emptyList();
    }
}
