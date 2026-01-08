package com.oplus.gallery.photoeditor.editingvvm.blur;

import android.graphics.Paint;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import java.util.List;
import kotlin.Metadata;

/* compiled from: BlurSection.kt */
@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/blur/BlurSection$menuAdapter$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class BlurSection$menuAdapter$1 extends EditorMenuAdapter<sl6> {
    public final int q;
    public final int r;
    public final int s;
    public final int t;

    public BlurSection$menuAdapter$1(BlurSection blurSection, BaseActivity baseActivity, List<? extends sl6> list) {
        super(baseActivity, list);
        doj doj = BlurSection.B;
        this.q = blurSection.f.getColor(R$color.adjust_editor_menu_item_mask);
        int i = R$color.adjust_editor_menu_item_normal_mask;
        BaseActivity baseActivity2 = blurSection.f;
        this.r = baseActivity2.getColor(i);
        this.s = baseActivity2.getColor(R$color.adjust_editor_menu_item_progress_undone_color);
        this.t = baseActivity2.getColor(R$color.adjust_editor_menu_item_normal_progress_undone_color);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.base_editor_menu_adjust_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        int i2;
        int i3;
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL);
        editorMenuItemView.setSelectedDrawFlag(147);
        if (editorMenuItemView.isSelected()) {
            i2 = this.q;
        } else {
            i2 = this.r;
        }
        editorMenuItemView.setItemBackgroundColor(i2);
        if (editorMenuItemView.isSelected()) {
            i3 = this.s;
        } else {
            i3 = this.t;
        }
        editorMenuItemView.setProgressUndoneColor(i3);
        editorMenuItemView.setDrawProgress(true);
        editorMenuItemView.setDrawZeroProgress(false);
        editorMenuItemView.setProgressPaintCap(Paint.Cap.ROUND);
    }
}
