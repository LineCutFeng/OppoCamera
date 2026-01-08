package com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter;

import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.fxh;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.lla;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PrivacyMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/adapter/PrivacyMenuAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PrivacyMenuAdapter extends EditorMenuAdapter<sl6> {
    public final float q = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / ((float) 255);
    public final int r = this.d.getColor(R$color.base_editor_menu_item_mask);
    public final int s = this.d.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_editor_privacy_watermark_item_enable_color);
    public final int t = this.d.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_editor_privacy_watermark_item_disable_color);

    public PrivacyMenuAdapter(BaseActivity baseActivity, List list) {
        super(baseActivity, list);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(view, new rl6(), new go6());
        V(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.v(true);
        editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.m(0.0f);
        editorMenuItemBorderAnimViewHolder.C(0.0f);
        editorMenuItemBorderAnimViewHolder.s(this.q);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        if (editorMenuItemView != null) {
            editorMenuItemView.setForceDrawOutBorder(true);
        }
        editorMenuItemBorderAnimViewHolder.f(new fxh(this, editorMenuItemView));
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        int i2;
        int i3;
        boolean z;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setSelectedDrawFlag(119);
        if (editorMenuItemView.isSelected()) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        zt1.b(baseRecycleViewHolder, i2);
        if (editorMenuItemView.isEnabled()) {
            i3 = this.s;
        } else {
            i3 = this.t;
        }
        if (sl6.isSelected()) {
            lla lla = ((EditorMenuItemBorderAnimViewHolder) baseRecycleViewHolder).e;
            if (lla != null) {
                z = lla.a();
            } else {
                z = false;
            }
            if (!z) {
                editorMenuItemView.setOutBorderStrokeColor(i3);
            }
        }
        ((TextView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_name)).setTextColor(i3);
    }
}
