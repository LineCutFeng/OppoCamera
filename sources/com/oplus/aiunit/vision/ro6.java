package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.videoeditorpage.R$array;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.memories.app.ControlBarView;
import java.util.ArrayList;

/* compiled from: EditorPreviewUIController.java */
/* loaded from: classes11.dex */
public final class ro6 extends ml6 {
    public boolean Z = true;

    /* compiled from: EditorPreviewUIController.java */
    /* loaded from: classes11.dex */
    public class a extends EditorMenuAdapter {
        public final int q = this.d.getColor(R$color.base_editor_menu_item_mask);

        public a(Context context, ArrayList arrayList) {
            super(context, arrayList);
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final BaseRecycleViewHolder C(int i, View view) {
            BaseRecycleViewHolder C = super.C(i, view);
            ((zia) C).f(new qo6(this, (EditorAnimViewHolder) C));
            return C;
        }
    }

    public ro6(Context context, ControlBarView controlBarView, ae6 ae6) {
        super(context, controlBarView, ae6);
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int b() {
        return R$layout.videoeditor_memories_editor_preview_bottom_action_bar_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int d() {
        return R$layout.videoeditor_video_editor_menu_list_layout;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final int g() {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.te6
    public final void p() {
        k();
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.e.findViewById(R$id.horizontal_list);
        this.U = editorLinearListView;
        editorLinearListView.s = true;
        int i = R$array.videoeditor_memories_editor_preview_state_id_array;
        int i2 = R$array.videoeditor_memories_editor_preview_state_icon_array;
        int i3 = R$array.videoeditor_memories_editor_preview_state_text_array;
        ArrayList arrayList = new ArrayList();
        Context context = this.d;
        int[] f = te6.f(i, context);
        int[] f2 = te6.f(i2, context);
        int[] f3 = te6.f(i3, context);
        int min = Math.min(Math.min(f.length, f2.length), f3.length);
        for (int i4 = 0; i4 < min; i4++) {
            arrayList.add(new sl6(f[i4], true, true, false, f2[i4], null, f3[i4], -1, null, "", 0, false, false, false));
        }
        a aVar = new a(context, arrayList);
        this.f = aVar;
        aVar.l = false;
        aVar.f = this;
        this.U.setAdapter(aVar);
        super.p();
    }

    @Override // com.oplus.aiunit.vision.ml6
    public final void s(int i, @NonNull ViewGroup viewGroup, @NonNull AppUiResponder.b bVar, @NonNull BaseActivity baseActivity) {
        if (!this.Z) {
            super.s(i, viewGroup, bVar, baseActivity);
        }
    }

    @Override // com.oplus.aiunit.vision.ml6
    public final void v(int i, ViewGroup viewGroup, AppUiResponder.b bVar, BaseActivity baseActivity) {
        if (!this.Z) {
            super.v(i, viewGroup, bVar, baseActivity);
        }
    }
}
