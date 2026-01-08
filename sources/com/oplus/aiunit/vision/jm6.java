package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import java.util.ArrayList;

/* compiled from: EditorMosaicUIController.java */
/* loaded from: classes10.dex */
public final class jm6 extends EditorMenuAdapter<sl6> {
    public final float q = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / 255.0f;
    public final int r = this.d.getColor(R$color.base_editor_menu_item_mask);
    public final /* synthetic */ fm6 s;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jm6(fm6 fm6, Context context, ArrayList arrayList) {
        super(context, arrayList);
        this.s = fm6;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(view, new rl6(), new go6());
        V(editorMenuItemBorderAnimViewHolder);
        ((TextView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_name)).setVisibility(8);
        editorMenuItemBorderAnimViewHolder.v(true);
        editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.m(0.0f);
        editorMenuItemBorderAnimViewHolder.C(0.0f);
        editorMenuItemBorderAnimViewHolder.s(this.q);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        if (editorMenuItemView != null) {
            editorMenuItemView.setForceDrawOutBorder(true);
        }
        editorMenuItemBorderAnimViewHolder.f(new ry0(editorMenuItemView) { // from class: com.oplus.aiunit.vision.im6
            public final /* synthetic */ EditorMenuItemView b;

            {
                this.b = r2;
            }

            @Override // com.oplus.aiunit.vision.ry0
            public final void a(float f) {
                jm6 jm6 = jm6.this;
                EditorMenuItemView editorMenuItemView2 = this.b;
                if (editorMenuItemView2 != null) {
                    int i2 = jm6.r;
                    if (i2 != 0) {
                        editorMenuItemView2.setItemBackgroundColor(kw6.d(f, i2));
                        return;
                    }
                    return;
                }
                jm6.getClass();
            }
        });
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        if (sl6.isEnable()) {
            baseRecycleViewHolder.itemView.setVisibility(0);
        } else {
            baseRecycleViewHolder.itemView.setVisibility(4);
        }
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setSelectedDrawFlag(119);
        fm6 fm6 = this.s;
        int i2 = 2;
        if (fm6.p0 == i) {
            EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = (EditorMenuItemBorderAnimViewHolder) baseRecycleViewHolder;
            lla lla = editorMenuItemBorderAnimViewHolder.e;
            if (lla instanceof rl6) {
                ((rl6) lla).f9526a = true;
            }
            if (editorMenuItemView.isSelected()) {
                i2 = 1;
            }
            zt1.b(baseRecycleViewHolder, i2);
            lla lla2 = editorMenuItemBorderAnimViewHolder.e;
            if (lla2 instanceof rl6) {
                ((rl6) lla2).f9526a = false;
            }
            fm6.p0 = -1;
            return;
        }
        if (editorMenuItemView.isSelected()) {
            i2 = 1;
        }
        zt1.b(baseRecycleViewHolder, i2);
    }
}
