package com.oplus.gallery.photoeditor.editingvvm.watermark;

import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.chip.COUIChip;
import com.oplus.aiunit.vision.tyl;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkSection.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/watermark/WatermarkSection$initFontSizeData$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/tyl;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WatermarkSection$initFontSizeData$1 extends BaseRecyclerAdapter<tyl> {
    public WatermarkSection$initFontSizeData$1(ArrayList<tyl> arrayList, BaseActivity baseActivity) {
        super(baseActivity, arrayList);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_watermark_menu_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: J */
    public final void onBindViewHolder(BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        COUIChip cOUIChip;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "holder");
        super.onBindViewHolder(baseRecycleViewHolder, i);
        View view = baseRecycleViewHolder.itemView;
        if (view instanceof COUIChip) {
            cOUIChip = (COUIChip) view;
        } else {
            cOUIChip = null;
        }
        if (cOUIChip != null) {
            boolean z = true;
            if (!cOUIChip.isSelected()) {
                z = false;
            }
            cOUIChip.setChecked(z);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, tyl tyl) {
        COUIChip cOUIChip;
        tyl tyl2 = tyl;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(tyl2, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        if (view instanceof COUIChip) {
            cOUIChip = (COUIChip) view;
        } else {
            cOUIChip = null;
        }
        if (tyl2.getTextId() != 0) {
            if (cOUIChip != null) {
                cOUIChip.setText(tyl2.getTextId());
            }
        } else if (cOUIChip != null) {
            cOUIChip.setText(tyl2.getText());
        }
        if (cOUIChip != null) {
            cOUIChip.setId(tyl2.getViewId());
        }
    }
}
