package com.oplus.gallery.collagepage.ui.details.bounds;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.br6;
import com.oplus.aiunit.vision.oj1;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.collagepage.R$id;
import com.oplus.gallery.collagepage.R$layout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CollageColorListAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/collagepage/ui/details/bounds/CollageColorListAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/oj1;", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class CollageColorListAdapter extends BaseRecyclerAdapter<oj1> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CollageColorListAdapter(Context context, List<oj1> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorAnimViewHolder collageColorListAdapter$createViewHolder$1 = new EditorAnimViewHolder(view, new br6()) { // from class: com.oplus.gallery.collagepage.ui.details.bounds.CollageColorListAdapter$createViewHolder$1
            public final Lazy d;

            /* compiled from: CollageColorListAdapter.kt */
            /* loaded from: classes8.dex */
            public static final class a extends Lambda implements Function0<View> {
                final /* synthetic */ View $itemView;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(View view) {
                    super(0);
                    this.$itemView = view;
                }

                @Override // kotlin.jvm.functions.Function0
                public final View invoke() {
                    return this.$itemView.findViewById(R$id.view_selected_border);
                }
            }

            {
                this.d = LazyKt.lazy(new a(r2));
            }

            @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
            public final void z(Object obj) {
                Float f;
                Intrinsics.checkNotNullParameter(obj, "value");
                if (obj instanceof Float) {
                    f = (Float) obj;
                } else {
                    f = null;
                }
                if (f != null) {
                    float floatValue = f.floatValue();
                    View view2 = (View) this.d.getValue();
                    if (view2 != null) {
                        view2.setAlpha(floatValue);
                    }
                }
            }
        };
        collageColorListAdapter$createViewHolder$1.v(true);
        collageColorListAdapter$createViewHolder$1.i(collageColorListAdapter$createViewHolder$1);
        return collageColorListAdapter$createViewHolder$1;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.details_menu_color_image_item_layout;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, oj1 oj1) {
        ImageView imageView;
        int i2;
        oj1 oj12 = oj1;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(oj12, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        view.setId(View.generateViewId());
        Drawable drawable = ContextCompat.getDrawable(view.getContext(), oj12.getIconResId());
        View findViewById = baseRecycleViewHolder.findViewById(R$id.image);
        if (findViewById instanceof ImageView) {
            imageView = (ImageView) findViewById;
        } else {
            imageView = null;
        }
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
        if (view.isSelected()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        zt1.b(baseRecycleViewHolder, i2);
    }
}
