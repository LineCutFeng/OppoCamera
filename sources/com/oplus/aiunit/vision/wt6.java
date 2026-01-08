package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.coui.appcompat.progressbar.COUICircularProgressBar;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.memories.business.data.EditorAssetsMenuAdapter;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.a;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.b;
import com.oplus.gallery.videoeditorpage.resource.room.bean.ThemeItem;
import java.util.List;

/* compiled from: EditorThemeUIController.java */
/* loaded from: classes11.dex */
public final class wt6 extends EditorAssetsMenuAdapter<ThemeItem> {
    public final float r = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / 255.0f;

    public wt6(Context context, List list) {
        super(list, context);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(view, new rl6(), new go6());
        V(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.v(true);
        editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.m(0.0f);
        editorMenuItemBorderAnimViewHolder.C(0.0f);
        editorMenuItemBorderAnimViewHolder.s(this.r);
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.business.data.EditorAssetsMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    public final void R(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        boolean z;
        super.z(baseRecycleViewHolder, i, sl6);
        ThemeItem themeItem = (ThemeItem) sl6;
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_icon);
        COUICircularProgressBar cOUICircularProgressBar = (COUICircularProgressBar) baseRecycleViewHolder.itemView.findViewById(R$id.download_progress_bar);
        boolean isNeedDownloadFile = themeItem.isNeedDownloadFile();
        int f = a.t().f(themeItem.getSongId());
        int f2 = b.v().f(themeItem.getThemeId());
        int i2 = 2;
        int i3 = -1;
        if (f2 != -1) {
            i3 = (f2 / 2) + 50;
        } else if (f != -1) {
            i3 = f / 2;
        }
        boolean h = b.v().h(themeItem.getThemeId());
        boolean z2 = false;
        if (h || !isNeedDownloadFile || i3 < 0 || i3 >= 100) {
            cOUICircularProgressBar.setVisibility(8);
            z = false;
        } else {
            cOUICircularProgressBar.setVisibility(0);
            cOUICircularProgressBar.setProgress(i3);
            z = true;
        }
        editorMenuItemView.setIconResource(R$drawable.videoeditor_ic_downloadable);
        if (h || (isNeedDownloadFile && i3 < 0)) {
            editorMenuItemView.setDrawCenterIcon(true);
            z = true;
        } else {
            editorMenuItemView.setDrawCenterIcon(false);
        }
        editorMenuItemView.setDrawForegroundColor(z);
        if (themeItem.isSelected() && !isNeedDownloadFile) {
            z2 = true;
        }
        editorMenuItemView.setSelected(z2);
        if (z2) {
            i2 = 1;
        }
        zt1.b(baseRecycleViewHolder, i2);
    }
}
