package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.photoeditor.R$drawable;
import java.util.List;

/* compiled from: EditorBeautyUIController.java */
/* loaded from: classes10.dex */
public final class we6 extends EditorMenuAdapter {
    public final float q;
    public final float r;
    public final float s;
    public final /* synthetic */ xe6 t;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public we6(xe6 xe6, Context context, List list) {
        super(context, list);
        this.t = xe6;
        this.q = xe6.q.getFloat(R$dimen.base_editor_menu_state_disable_gone_alpha);
        this.r = xe6.q.getFloat(R$dimen.base_editor_menu_state_disable_alpha);
        this.s = xe6.q.getFloat(R$dimen.base_editor_menu_state_default_alpha);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        if (i == 2 || i == 3) {
            EditorColorAnimViewHolder editorColorAnimViewHolder = new EditorColorAnimViewHolder(view, new vf6(), new go6());
            V(editorColorAnimViewHolder);
            editorColorAnimViewHolder.v(true);
            editorColorAnimViewHolder.i(editorColorAnimViewHolder);
            int i2 = R$color.base_editor_menu_item_mask;
            Context context = this.d;
            editorColorAnimViewHolder.w(context.getColor(i2));
            editorColorAnimViewHolder.B(context.getColor(i2));
            editorColorAnimViewHolder.h(context.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_editor_menu_bounder_color));
            return editorColorAnimViewHolder;
        }
        EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder = new EditorViewAlphaAnimViewHolder(view, new rw6(), new go6());
        V(editorViewAlphaAnimViewHolder);
        editorViewAlphaAnimViewHolder.v(true);
        editorViewAlphaAnimViewHolder.i(editorViewAlphaAnimViewHolder);
        editorViewAlphaAnimViewHolder.m(this.q);
        editorViewAlphaAnimViewHolder.C(this.r);
        editorViewAlphaAnimViewHolder.s(this.s);
        return editorViewAlphaAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        if (i == 0 || i == 2) {
            return R$layout.base_editor_menu_adjust_item_layout_vertical;
        }
        return R$layout.base_editor_menu_adjust_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    public final void R(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(3);
        editorMenuItemView.setSelectedDrawFlag(19);
        int viewId = sl6.getViewId();
        int i2 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_beauty_one_key_beauty;
        int i3 = 1;
        xe6 xe6 = this.t;
        Context context = this.d;
        if (viewId == i2) {
            baseRecycleViewHolder.findViewById(R$id.base_color_dot).setVisibility(4);
            if (sl6.isDisableStyle()) {
                i3 = 2;
            }
            zt1.b(baseRecycleViewHolder, i3);
            if (sl6.isDisableStyle()) {
                editorMenuItemView.setTextColor(context.getColor(R$color.base_editor_menu_item_text_color));
                editorMenuItemView.setIconResource(R$drawable.picture3d_editor_ic_beauty_one_key_beauty_selector);
            } else {
                editorMenuItemView.setIconResource(R$drawable.picture3d_editor_ic_beauty_one_key_beauty_state_on);
                editorMenuItemView.setTextColor(context.getColor(R$color.base_black));
            }
        } else {
            editorMenuItemView.setItemBackgroundColor(context.getColor(R$color.base_editor_menu_item_mask));
            editorMenuItemView.setTextColor(context.getColor(R$color.base_editor_menu_item_text_color));
            if (!sl6.isDisableStyle()) {
                zt1.b(baseRecycleViewHolder, 1);
            } else if (xe6.S == i && xe6.T == 2) {
                zt1.b(baseRecycleViewHolder, 2);
            } else {
                zt1.b(baseRecycleViewHolder, 3);
            }
        }
        if (xe6.S == i) {
            xe6.T = -1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2;
        if (this.n == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (i != 0) {
            return i2 ^ 1;
        }
        if (i2 != 0) {
            return 2;
        }
        return 3;
    }
}
