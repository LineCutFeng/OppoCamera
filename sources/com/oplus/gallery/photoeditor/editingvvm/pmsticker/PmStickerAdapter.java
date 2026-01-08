package com.oplus.gallery.photoeditor.editingvvm.pmsticker;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.heh;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PmStickerAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/pmsticker/PmStickerAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/heh;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PmStickerAdapter extends BaseRecyclerAdapter<heh> {
    public PmStickerAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_pm_sticker_item_layout;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, heh heh) {
        EditorMenuItemView editorMenuItemView;
        heh heh2 = heh;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(heh2, MapController.ITEM_LAYER_TAG);
        View findViewById = baseRecycleViewHolder.findViewById(R$id.choose);
        ImageView imageView = null;
        if (findViewById instanceof EditorMenuItemView) {
            editorMenuItemView = (EditorMenuItemView) findViewById;
        } else {
            editorMenuItemView = null;
        }
        if (editorMenuItemView != null) {
            editorMenuItemView.setDrawBorder(false);
        }
        View findViewById2 = baseRecycleViewHolder.findViewById(R$id.image);
        if (findViewById2 instanceof ImageView) {
            imageView = (ImageView) findViewById2;
        }
        if (imageView != null) {
            imageView.setImageBitmap(heh2.b);
        }
    }
}
