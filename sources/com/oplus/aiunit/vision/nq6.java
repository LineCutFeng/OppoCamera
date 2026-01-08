package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import com.coui.appcompat.chip.COUIChip;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.photoeditor.R$layout;
import java.util.ArrayList;

/* compiled from: EditorRotateClipUIController.java */
/* loaded from: classes10.dex */
public final class nq6 extends BaseRecyclerAdapter<tyl> {
    public nq6(Context context, ArrayList arrayList) {
        super(context, arrayList);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.picture3d_editor_rotate_clip_ratio_menu_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: J */
    public final void onBindViewHolder(@NonNull BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        super.onBindViewHolder(baseRecycleViewHolder, i);
        COUIChip cOUIChip = (COUIChip) baseRecycleViewHolder.itemView;
        cOUIChip.setChecked(cOUIChip.isSelected());
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder, int, com.oplus.aiunit.vision.fy1] */
    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final void z(@NonNull BaseRecycleViewHolder baseRecycleViewHolder, int i, @NonNull tyl tyl) {
        tyl tyl2 = tyl;
        COUIChip cOUIChip = (COUIChip) baseRecycleViewHolder.itemView;
        if (tyl2.getTextId() != 0) {
            cOUIChip.setText(tyl2.getTextId());
        } else {
            cOUIChip.setText(tyl2.getText());
        }
        cOUIChip.setId(tyl2.getViewId());
    }
}
