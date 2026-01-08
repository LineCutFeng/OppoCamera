package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.coui.appcompat.progressbar.COUICircularProgressBar;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.memories.business.data.EditorAssetsMenuAdapter;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.a;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import java.util.List;

/* compiled from: EditorMusicUIController.java */
/* loaded from: classes11.dex */
public final class um6 extends EditorAssetsMenuAdapter<MusicItem> {
    public final float r = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / 255.0f;
    public final int s = this.d.getColor(R$color.base_editor_menu_item_mask);
    public final /* synthetic */ vm6 t;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public um6(vm6 vm6, Context context, List list) {
        super(list, context);
        this.t = vm6;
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
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.id_editorMenuItem_item_icon);
        if (editorMenuItemView != null && i == 0) {
            editorMenuItemBorderAnimViewHolder.f(new ry0(editorMenuItemView) { // from class: com.oplus.aiunit.vision.tm6
                public final /* synthetic */ EditorMenuItemView b;

                {
                    this.b = r2;
                }

                @Override // com.oplus.aiunit.vision.ry0
                public final void a(float f) {
                    int i2 = um6.this.s;
                    if (i2 != 0) {
                        this.b.setItemBackgroundColor(kw6.d(f, i2));
                    }
                }
            });
        }
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.videoeditorpage.memories.business.data.EditorAssetsMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    public final void R(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        super.z(baseRecycleViewHolder, i, sl6);
        MusicItem musicItem = (MusicItem) sl6;
        TextView textView = (TextView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_name);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.id_editorMenuItem_item_icon);
        String sourcePath = musicItem.getSourcePath();
        boolean z5 = false;
        int i2 = 1;
        if (TextUtils.equals(sourcePath, "None") || TextUtils.equals(sourcePath, "local")) {
            editorMenuItemView.setDrawBorder(false);
        } else {
            editorMenuItemView.setDrawBorder(true);
        }
        COUICircularProgressBar cOUICircularProgressBar = (COUICircularProgressBar) baseRecycleViewHolder.itemView.findViewById(R$id.download_progress_bar);
        vm6 vm6 = this.t;
        if (vm6.B(vm6, i) || !musicItem.isSelected()) {
            z = false;
        } else {
            z = true;
        }
        textView.setSelected(z);
        if (vm6.B(vm6, i) || !musicItem.isSelected()) {
            z2 = false;
        } else {
            z2 = true;
        }
        editorMenuItemView.setSelected(z2);
        textView.setText(musicItem.getName());
        boolean h = a.t().h(musicItem.getMusicId());
        MusicItem v = a.t().v(musicItem.getMusicId());
        if (v != null) {
            z3 = v.isNeedDownloadFile();
        } else {
            z3 = musicItem.isNeedDownloadFile();
        }
        int f = a.t().f(musicItem.getMusicId());
        if (h || !z3 || f < 0 || f >= 100) {
            cOUICircularProgressBar.setVisibility(8);
            z4 = false;
        } else {
            cOUICircularProgressBar.setVisibility(0);
            cOUICircularProgressBar.setProgress(f);
            z4 = true;
        }
        editorMenuItemView.setIconResource(R$drawable.videoeditor_ic_downloadable);
        if (h || (z3 && f < 0)) {
            editorMenuItemView.setDrawCenterIcon(true);
            z4 = true;
        } else {
            editorMenuItemView.setDrawCenterIcon(false);
        }
        editorMenuItemView.setDrawForegroundColor(z4);
        if (musicItem.isSelected() && !z3 && !vm6.B(vm6, i)) {
            z5 = true;
        }
        editorMenuItemView.setSelected(z5);
        if (!z5) {
            i2 = 2;
        }
        zt1.b(baseRecycleViewHolder, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0 || i == getItemCount() - 1) {
            return 0;
        }
        return 1;
    }
}
