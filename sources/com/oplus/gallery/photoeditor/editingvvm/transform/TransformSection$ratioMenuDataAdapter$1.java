package com.oplus.gallery.photoeditor.editingvvm.transform;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.chip.COUIChip;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.tyl;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformSection.kt */
@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/transform/TransformSection$ratioMenuDataAdapter$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/BaseRecyclerAdapter;", "Lcom/oplus/aiunit/vision/tyl;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class TransformSection$ratioMenuDataAdapter$1 extends BaseRecyclerAdapter<tyl> {
    public final /* synthetic */ TransformSection o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TransformSection$ratioMenuDataAdapter$1(TransformSection transformSection, BaseActivity baseActivity, ArrayList<tyl> arrayList) {
        super(baseActivity, arrayList);
        this.o = transformSection;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_rotate_clip_ratio_menu_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: J */
    public final void onBindViewHolder(BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        String str;
        Resources resources;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "holder");
        super.onBindViewHolder(baseRecycleViewHolder, i);
        View view = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.coui.appcompat.chip.COUIChip");
        COUIChip cOUIChip = (COUIChip) view;
        cOUIChip.setChecked(cOUIChip.isSelected());
        if (cOUIChip.getId() == R$id.picture3d_editor_id_ratio_ratio_9x16) {
            doj doj = TransformSection.g0;
            Context context = this.o.h;
            if (context == null || (resources = context.getResources()) == null) {
                str = null;
            } else {
                str = resources.getString(R$string.talkback_picture_proportion_9_to_16);
            }
            cOUIChip.setContentDescription(str);
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, tyl tyl) {
        tyl tyl2 = tyl;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(tyl2, MapController.ITEM_LAYER_TAG);
        View view = baseRecycleViewHolder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.coui.appcompat.chip.COUIChip");
        COUIChip cOUIChip = (COUIChip) view;
        if (tyl2.getTextId() != 0) {
            cOUIChip.setText(tyl2.getTextId());
        } else {
            cOUIChip.setText(tyl2.getText());
        }
        cOUIChip.setId(tyl2.getViewId());
    }
}
