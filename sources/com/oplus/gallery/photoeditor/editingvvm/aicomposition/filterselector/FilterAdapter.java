package com.oplus.gallery.photoeditor.editingvvm.aicomposition.filterselector;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.t18;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$color;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FilterAdapter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/t18;", com.baidu.mapauto.auth.net.a.b, "b", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFilterAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilterAdapter.kt\ncom/oplus/gallery/photoeditor/editingvvm/aicomposition/filterselector/FilterAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
/* loaded from: classes10.dex */
public final class FilterAdapter extends BaseRecyclerAdapter<t18> {
    public a o;
    public boolean p;

    /* compiled from: FilterAdapter.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(int i);
    }

    /* compiled from: FilterAdapter.kt */
    /* loaded from: classes10.dex */
    public final class b implements BaseRecyclerAdapter.a<t18> {
        /* JADX WARN: Incorrect args count in method signature: ()V */
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void H(View view, int i, t18 t18) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(t18, MapController.ITEM_LAYER_TAG);
            kg8.c("FilterAdapter", 3, new c(i));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void J(View view, int i, t18 t18) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(t18, MapController.ITEM_LAYER_TAG);
            kg8.c("FilterAdapter", 3, new b(i));
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.view.View, int, java.lang.Object] */
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
        public final void i(View view, int i, t18 t18) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(t18, MapController.ITEM_LAYER_TAG);
            kg8.c("FilterAdapter", 3, new a(i));
            a aVar = FilterAdapter.this.o;
            if (aVar != null) {
                aVar.a(i);
            }
        }
    }

    public FilterAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
        this.m = true;
        this.f13607a = true;
        this.l = false;
        this.f = new b();
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.photoeditorpage_ai_composition_filter_item;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, t18 t18) {
        FilterItemView filterItemView;
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        View view;
        t18 t182 = t18;
        if (baseRecycleViewHolder == null || (view = baseRecycleViewHolder.itemView) == null) {
            filterItemView = null;
        } else {
            filterItemView = (FilterItemView) view.findViewById(R$id.filter_item_view);
        }
        if (filterItemView != null) {
            filterItemView.setIconId(t182.c);
        }
        if (filterItemView != null) {
            ViewGroup.LayoutParams layoutParams = filterItemView.getLayoutParams();
            if (this.p) {
                i2 = filterItemView.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_filter_list_small_landscape_height);
            } else {
                i2 = filterItemView.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_filter_list_height);
            }
            layoutParams.width = i2;
            ViewGroup.LayoutParams layoutParams2 = filterItemView.getLayoutParams();
            if (this.p) {
                i3 = filterItemView.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_filter_list_small_landscape_height);
            } else {
                i3 = filterItemView.getResources().getDimensionPixelSize(R$dimen.photo_editor_ai_composition_filter_list_height);
            }
            layoutParams2.height = i3;
            if (this.p) {
                f = filterItemView.getResources().getDimension(R$dimen.photo_editor_ai_composition_filter_list_item_inner_circle_small_landscape_radius);
            } else {
                f = filterItemView.getResources().getDimension(R$dimen.photo_editor_ai_composition_filter_list_item_inner_circle_radius);
            }
            filterItemView.setInnerCircleRadius(f);
            if (this.p) {
                f2 = filterItemView.getResources().getDimension(R$dimen.photo_editor_ai_composition_filter_list_item_outer_ring_small_landscape_radius);
            } else {
                f2 = filterItemView.getResources().getDimension(R$dimen.photo_editor_ai_composition_filter_list_item_outer_ring_radius);
            }
            filterItemView.setOuterCircleRadius(f2);
            if (this.p) {
                f3 = 2.0f;
            } else {
                f3 = 4.0f;
            }
            filterItemView.getOuterRingPaint().setShadowLayer(8.0f, 0.0f, f3, filterItemView.getContext().getColor(R$color.photo_editor_ai_composition_filter_item_shadow_color));
        }
    }
}
