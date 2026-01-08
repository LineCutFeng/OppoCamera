package com.oplus.gallery.pictureeditorpage.app.gifsynthesis;

import android.content.Context;
import android.view.View;
import com.oplus.aiunit.vision.b49;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.zia;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GifSynthesisPreviewUIController.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/gifsynthesis/GifSynthesisPreviewUIController$initTabView$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GifSynthesisPreviewUIController$initTabView$1 extends EditorMenuAdapter<sl6> {
    public final int q = this.d.getColor(R$color.base_editor_menu_item_mask);

    public GifSynthesisPreviewUIController$initTabView$1(Context context, ArrayList<sl6> arrayList) {
        super(context, arrayList);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        BaseRecycleViewHolder C = super.C(i, view);
        ((zia) C).f(new b49((EditorAnimViewHolder) C, this));
        Intrinsics.checkNotNull(C);
        return C;
    }
}
