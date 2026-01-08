package com.oplus.gallery.pictureeditorpage.app.enhance.common;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.rga;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.yvl;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class EnhanceMenuDataAdapter extends BaseEditRecycleAdapter<yvl> implements rga {
    public int k = 0;
    public final float l;

    public EnhanceMenuDataAdapter(Context context, ArrayList arrayList) {
        super(context, arrayList);
        this.l = (((float) Color.alpha(context.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / 255.0f;
    }

    @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter
    public final BaseRecycleViewHolder A(int i, View view) {
        EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(view, new rl6(), new go6());
        G(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.v(true);
        editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.m(0.0f);
        editorMenuItemBorderAnimViewHolder.C(0.0f);
        editorMenuItemBorderAnimViewHolder.s(this.l);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) view.findViewById(R$id.base_editorMenuItem_item_icon);
        if (editorMenuItemView != null) {
            editorMenuItemView.setForceDrawOutBorder(true);
        }
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter
    public final int B(int i) {
        return R$layout.picture3d_enhance_menu_item_layout;
    }

    @Override // com.oplus.aiunit.vision.rga
    public final void setOrientation(int i) {
        if (this.k != i) {
            this.k = i;
            notifyDataSetChanged();
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, java.lang.Object] */
    @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, yvl yvl) {
        boolean z;
        int i2;
        yvl yvl2 = yvl;
        View view = baseRecycleViewHolder.itemView;
        TextView textView = (TextView) view.findViewById(com.oplus.gallery.photoeditor.R$id.item_name);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) view.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(41);
        editorMenuItemView.setSelectedDrawFlag(105);
        view.setId(View.generateViewId());
        editorMenuItemView.c(yvl2.d, null);
        textView.setText(yvl2.f12740a);
        int i3 = 1;
        if (i == this.c) {
            z = true;
        } else {
            z = false;
        }
        textView.setSelected(z);
        editorMenuItemView.setSelected(z);
        if (!z) {
            i3 = 2;
        }
        zt1.b(baseRecycleViewHolder, i3);
        if (this.k == 0) {
            i2 = R$dimen.picture3d_enhance_text_menu_item_text_height;
        } else {
            i2 = R$dimen.picture3d_enhance_text_menu_item_text_height_vertical;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.height = this.e.getResources().getDimensionPixelOffset(i2);
        textView.setLayoutParams(layoutParams);
    }

    @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter
    public final void C() {
    }

    @Override // com.oplus.gallery.pictureeditorpage.common.adapter.BaseEditRecycleAdapter
    public final void H() {
    }
}
