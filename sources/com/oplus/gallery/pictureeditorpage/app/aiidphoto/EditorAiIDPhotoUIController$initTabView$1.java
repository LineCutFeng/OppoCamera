package com.oplus.gallery.pictureeditorpage.app.aiidphoto;

import android.content.Context;
import android.view.View;
import com.oplus.aiunit.vision.vc6;
import com.oplus.aiunit.vision.zia;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.photoeditor.editingvvm.menu.EditingMenuAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAiIDPhotoUIController.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/aiidphoto/EditorAiIDPhotoUIController$initTabView$1", "Lcom/oplus/gallery/photoeditor/editingvvm/menu/EditingMenuAdapter;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorAiIDPhotoUIController$initTabView$1 extends EditingMenuAdapter {
    public final int v = this.d.getColor(R$color.base_editor_menu_item_mask);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAiIDPhotoUIController$initTabView$1(Context context, List list) {
        super(context, list);
        Intrinsics.checkNotNull(context);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.menu.EditingMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        BaseRecycleViewHolder C = super.C(i, view);
        ((zia) C).f(new vc6((EditorViewAlphaAnimViewHolder) C, this));
        return C;
    }
}
