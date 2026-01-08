package com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector;

import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.aiunit.vision.kz4;
import com.oplus.aiunit.vision.r9e;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.z63;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.editingvvm.aicomposition.cropselector.CropListAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CropListAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/cropselector/CropListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/cropselector/CropListAdapter$CropViewHolder;", "CropViewHolder", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CropListAdapter extends RecyclerView.Adapter<CropViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public final List<kz4> f14709a;
    public boolean b;
    public int c;
    public r9e d;

    /* compiled from: CropListAdapter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/cropselector/CropListAdapter$CropViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes10.dex */
    public static final class CropViewHolder extends RecyclerView.ViewHolder {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public CropViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
        }
    }

    public CropListAdapter(List<kz4> list) {
        Intrinsics.checkNotNullParameter(list, "dataList");
        this.f14709a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f14709a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b ? 1 : 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [androidx.recyclerview.widget.RecyclerView$ViewHolder, int] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(CropViewHolder cropViewHolder, int i) {
        float f;
        int i2;
        CropViewHolder cropViewHolder2 = cropViewHolder;
        Intrinsics.checkNotNullParameter(cropViewHolder2, "holder");
        ViewGroup viewGroup = (ViewGroup) cropViewHolder2.itemView.findViewById(R$id.photo_editor_ai_composition_thumbnail_item_root);
        RatioFrameLayout ratioFrameLayout = (RatioFrameLayout) cropViewHolder2.itemView.findViewById(R$id.ai_composition_thumbnail_container);
        ViewGroup viewGroup2 = (ViewGroup) cropViewHolder2.itemView.findViewById(R$id.editor_ai_composition_restore_container);
        kz4 kz4 = this.f14709a.get(i);
        ((ImageView) cropViewHolder2.itemView.findViewById(R$id.editor_ai_composition_thumbnail_item_icon)).setImageDrawable(kz4.b);
        boolean z = this.b;
        float f2 = kz4.g;
        if (z) {
            f = w90.b(f2, 0.46153846f, 2.0f);
        } else {
            f = w90.b(f2, 0.5f, 2.1666667f);
        }
        ratioFrameLayout.setAspectRatio(f);
        ratioFrameLayout.setLandScape(this.b);
        ratioFrameLayout.setBackgroundResource(R$drawable.photo_editor_ai_composition_crop_thumbnail_shape);
        if (this.c == i) {
            viewGroup.setForeground(null);
        } else {
            viewGroup.setForeground(new ColorDrawable(viewGroup.getContext().getColor(R$color.photo_editor_ai_composition_crop_item_fg_color)));
        }
        if (this.c != i || kz4.i.isEmpty()) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        viewGroup2.setVisibility(i2);
        viewGroup.setOnClickListener(new View.OnClickListener(i, viewGroup2, kz4) { // from class: com.oplus.aiunit.vision.qy4
            public final /* synthetic */ int b;
            public final /* synthetic */ ViewGroup c;
            public final /* synthetic */ kz4 d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CropListAdapter cropListAdapter = CropListAdapter.this;
                Intrinsics.checkNotNullParameter(cropListAdapter, "this$0");
                kz4 kz42 = this.d;
                Intrinsics.checkNotNullParameter(kz42, "$this_run");
                int i3 = cropListAdapter.c;
                int i4 = this.b;
                if (i3 == i4) {
                    ViewGroup viewGroup3 = this.c;
                    if (viewGroup3.getVisibility() == 0) {
                        kz42.i.setEmpty();
                        kz42.j.reset();
                        r9e r9e = cropListAdapter.d;
                        if (r9e != null) {
                            r9e.b(i4);
                        }
                        viewGroup3.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (i3 < cropListAdapter.f14709a.size()) {
                    cropListAdapter.notifyItemChanged(i3);
                }
                cropListAdapter.c = i4;
                cropListAdapter.notifyItemChanged(i4);
                r9e r9e2 = cropListAdapter.d;
                if (r9e2 != null) {
                    r9e2.a(i4);
                }
            }
        });
    }

    /* Return type fixed from 'androidx.recyclerview.widget.RecyclerView$ViewHolder' to match base method */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final CropViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view;
        LayoutInflater a2 = z63.a(viewGroup, "parent");
        if (i == 1) {
            view = a2.inflate(R$layout.photoeditorpage_ai_composition_crop_list_item_landscape, viewGroup, false);
        } else {
            view = a2.inflate(R$layout.photoeditorpage_ai_composition_crop_list_item, viewGroup, false);
        }
        Intrinsics.checkNotNull(view);
        return new CropViewHolder(view);
    }

    public final kz4 z() {
        return (kz4) CollectionsKt.getOrNull(this.f14709a, this.c);
    }
}
