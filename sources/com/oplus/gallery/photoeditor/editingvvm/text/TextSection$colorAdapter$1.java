package com.oplus.gallery.photoeditor.editingvvm.text;

import android.view.View;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.br6;
import com.oplus.aiunit.vision.pya;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextSection.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/text/TextSection$colorAdapter$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/ImageMenuAdapter;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TextSection$colorAdapter$1 extends ImageMenuAdapter {
    public TextSection$colorAdapter$1(BaseActivity baseActivity, List<? extends pya> list) {
        super(baseActivity, list);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorAnimViewHolder textSection$colorAdapter$1$createViewHolder$1 = new EditorAnimViewHolder(view, new br6()) { // from class: com.oplus.gallery.photoeditor.editingvvm.text.TextSection$colorAdapter$1$createViewHolder$1
            public final Lazy d;

            /* compiled from: TextSection.kt */
            /* loaded from: classes10.dex */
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
        textSection$colorAdapter$1$createViewHolder$1.v(true);
        textSection$colorAdapter$1$createViewHolder$1.i(textSection$colorAdapter$1$createViewHolder$1);
        return textSection$colorAdapter$1$createViewHolder$1;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.base_editor_image_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter
    public final void R(BaseRecycleViewHolder baseRecycleViewHolder, pya pya) {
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
            imageView.setContentDescription(view.getResources().getString(pya.getDescriptionId()));
        }
        if (view.isSelected()) {
            i = 1;
        } else {
            i = 2;
        }
        zt1.b(baseRecycleViewHolder, i);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.ImageMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final /* bridge */ /* synthetic */ void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, pya pya) {
        R(baseRecycleViewHolder, pya);
    }
}
