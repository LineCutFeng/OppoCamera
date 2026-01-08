package com.oplus.gallery.photoeditor.editingvvm.adjustment;

import android.graphics.Typeface;
import android.view.View;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.kv;
import com.oplus.aiunit.vision.rf6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAndIconAnimViewHolder;
import com.oplus.gallery.photoeditor.R$font;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdjustmentMenuAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/adjustment/AdjustmentMenuAdapter;", "Lcom/oplus/gallery/photoeditor/widget/adapter/EditorSwitchMenuAdapter;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AdjustmentMenuAdapter extends EditorSwitchMenuAdapter {
    public final kv C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final Typeface O;
    public int P = -1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustmentMenuAdapter(BaseActivity baseActivity, List list, kv kvVar) {
        super(baseActivity, list);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(list, "menuItemListData");
        Intrinsics.checkNotNullParameter(kvVar, "adjustUIBean");
        this.C = kvVar;
        this.D = baseActivity.getResources().getColor(R$color.adjust_editor_menu_item_mask, null);
        this.E = baseActivity.getResources().getColor(R$color.adjust_editor_menu_item_normal_mask, null);
        this.F = baseActivity.getResources().getColor(R$color.adjust_auto_enhance_state_off, null);
        this.G = baseActivity.getResources().getColor(R$color.adjust_auto_enhance_state_on, null);
        this.H = e0m.a(baseActivity);
        Typeface font = baseActivity.getResources().getFont(R$font.videoeditor_d_din_pro_700_bold);
        Intrinsics.checkNotNullExpressionValue(font, "getFont(...)");
        this.O = font;
    }

    @Override // com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        if (i != 2 && i != 3) {
            return super.C(i, view);
        }
        EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder = new EditorColorAndIconAnimViewHolder(view, new rf6(), new go6());
        V(editorColorAndIconAnimViewHolder);
        editorColorAndIconAnimViewHolder.v(true);
        editorColorAndIconAnimViewHolder.t(editorColorAndIconAnimViewHolder);
        editorColorAndIconAnimViewHolder.x(this.D);
        int i2 = this.E;
        editorColorAndIconAnimViewHolder.w(i2);
        editorColorAndIconAnimViewHolder.B(i2);
        editorColorAndIconAnimViewHolder.h(this.H);
        int i3 = this.F;
        editorColorAndIconAnimViewHolder.p(i3);
        editorColorAndIconAnimViewHolder.c(i3);
        editorColorAndIconAnimViewHolder.o(this.G);
        return editorColorAndIconAnimViewHolder;
    }

    @Override // com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        if (i == 0 || i == 2) {
            return R$layout.base_editor_menu_adjust_item_layout_vertical;
        }
        return R$layout.base_editor_menu_adjust_item_layout;
    }

    @Override // com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        super.z(baseRecycleViewHolder, i, sl6);
        if (this.C.c == i) {
            this.P = -1;
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter
    public final int W(int i, sl6 sl6) {
        boolean z;
        if (!sl6.isDisableStyle()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 1;
        }
        if (this.C.c == i && this.P == 2) {
            return 2;
        }
        return 3;
    }

    @Override // com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter
    public final void X(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6, EditorMenuItemView editorMenuItemView) {
        boolean z;
        EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(editorMenuItemView, "menuItemView");
        if (sl6.getViewId() == R$id.picture3d_editor_id_adjust_auto_adjust) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (baseRecycleViewHolder instanceof EditorColorAndIconAnimViewHolder) {
                editorColorAndIconAnimViewHolder = (EditorColorAndIconAnimViewHolder) baseRecycleViewHolder;
            } else {
                editorColorAndIconAnimViewHolder = null;
            }
            if (editorColorAndIconAnimViewHolder != null) {
                editorColorAndIconAnimViewHolder.q(sl6.isIconColorAnimEnable());
            }
            editorMenuItemView.setDrawProgress(false);
            editorMenuItemView.setCenterTextTypeface(this.O);
            if (sl6.isDisableStyle()) {
                i2 = R$drawable.picture3d_editor_ic_adjustment_auto_enhance_selector;
            } else {
                i2 = R$drawable.picture3d_editor_ic_adjustment_auto_enhance_state_on;
            }
            editorMenuItemView.setIconResource(i2);
            if (sl6.isDisableStyle()) {
                i3 = this.E;
            } else {
                i3 = this.H;
            }
            editorMenuItemView.setItemBackgroundColor(i3);
            return;
        }
        super.X(baseRecycleViewHolder, i, sl6, editorMenuItemView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        boolean z;
        if (this.n == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i == 0) {
            if (z) {
                return 2;
            }
            return 3;
        } else if (z) {
            return 0;
        } else {
            return 1;
        }
    }
}
