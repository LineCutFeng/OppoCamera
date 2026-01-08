package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.hs6;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorNavigateUIController.java */
/* loaded from: classes10.dex */
public abstract class zm6 extends pe6 implements EditorLinearListView.f {
    public w9e A;
    public hs6.b B;

    public zm6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf(Integer.valueOf(R$id.preview_horizontal_list));
    }

    @Override // com.oplus.aiunit.vision.pe6
    public int N() {
        return R$layout.picture3d_editor_preview_bottom_action_bar_layout;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_preview_toolbar_landscape;
        }
        return R$layout.picture3d_editor_preview_toolbar;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.f
    public final void h() {
        hs6.b bVar = this.B;
        if (bVar != null) {
            bVar.c();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public void i(View view, int i, Object obj) {
        w9e w9e = this.A;
        if (w9e != null) {
            w9e.d(i, view);
        }
    }

    public abstract EditorLinearListView z0();
}
