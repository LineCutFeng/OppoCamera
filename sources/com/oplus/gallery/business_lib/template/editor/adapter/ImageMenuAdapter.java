package com.oplus.gallery.business_lib.template.editor.adapter;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.br6;
import com.oplus.aiunit.vision.pya;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/adapter/ImageMenuAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/pya;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class ImageMenuAdapter extends BaseRecyclerAdapter<pya> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ImageMenuAdapter(Context context, List<? extends pya> list) {
        super(context, list);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "data");
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorAnimViewHolder imageMenuAdapter$createViewHolder$1 = new EditorAnimViewHolder(view, new br6()) { // from class: com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter$createViewHolder$1
            public final Lazy d;

            /* compiled from: ImageMenuAdapter.kt */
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
        imageMenuAdapter$createViewHolder$1.v(true);
        imageMenuAdapter$createViewHolder$1.i(imageMenuAdapter$createViewHolder$1);
        return imageMenuAdapter$createViewHolder$1;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public int D(int i) {
        return R$layout.base_editor_image_item_layout;
    }

    public void R(BaseRecycleViewHolder baseRecycleViewHolder, pya pya) {
        ImageView imageView;
        int i;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(pya, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        view.setId(pya.getViewId());
        View findViewById = baseRecycleViewHolder.findViewById(R$id.image);
        if (findViewById instanceof ImageView) {
            imageView = (ImageView) findViewById;
        } else {
            imageView = null;
        }
        if (imageView != null) {
            imageView.setImageResource(pya.getIconResId());
        }
        if (view.isSelected()) {
            i = 1;
        } else {
            i = 2;
        }
        zt1.b(baseRecycleViewHolder, i);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public /* bridge */ /* synthetic */ void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, pya pya) {
        R(baseRecycleViewHolder, pya);
    }
}
