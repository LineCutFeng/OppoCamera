package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.filter.processor.FilterLoader;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* compiled from: EditorFilterUIController.java */
/* loaded from: classes10.dex */
public final class ii6 extends pe6 implements EditorLinearListView.d, EditorLinearListView.e, COUISeekBar.OnSeekBarChangeListener {
    public int A;
    public a B = null;
    public ArrayList C;
    public COUISeekBar D;

    /* compiled from: EditorFilterUIController.java */
    /* loaded from: classes10.dex */
    public class a extends EditorMenuAdapter<sl6> {
        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
        public final int D(int i) {
            return R$layout.picture3d_editor_filter_menu_item_layout;
        }

        @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
        /* renamed from: R */
        public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
            super.z(baseRecycleViewHolder, i, sl6);
            EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
            editorMenuItemView.setNormalDrawFlag(40);
            editorMenuItemView.setSelectedDrawFlag(60);
            editorMenuItemView.setDrawForegroundColor(!TextUtils.isEmpty(sl6.getCenterText()));
            editorMenuItemView.setDrawCenterIcon(false);
            TextView textView = (TextView) baseRecycleViewHolder.findViewById(com.oplus.gallery.photoeditor.R$id.item_tips);
            if (textView == null) {
                return;
            }
            if (sl6.isCornerTipsShow()) {
                textView.setVisibility(0);
            } else {
                textView.setVisibility(4);
            }
        }
    }

    public ii6(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(com.oplus.gallery.photoeditor.R$id.toolbar_layout), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.filter_horizontal_list), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.choose), Integer.valueOf(com.oplus.gallery.photoeditor.R$id.scroller_view)});
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        super.G();
        VibratorUtils.c();
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void H(View view, int i, Object obj) {
        sl6 sl6 = (sl6) this.C.get(i);
        if (sl6 != null && !TextUtils.isEmpty(sl6.getCenterText())) {
            sl6.setCenterText("");
            this.B.Q(i);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_editor_text_filter;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int R() {
        return R$dimen.picture3d_aiFilter_container_bar_height;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int T() {
        return R$dimen.picture3d_editor_filter_toolbar_width_landscape;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        if (kw6.t(bVar)) {
            return R$layout.picture3d_editor_filter_toolbar_landscape;
        }
        return R$layout.picture3d_editor_filter_toolbar;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.d
    public final void a0(int i, View view) {
        if (i != this.B.F()) {
            view.performClick();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(@NonNull BaseActivity baseActivity, int i, @NonNull pd6 pd6) {
        super.b0(baseActivity, i, pd6);
        boolean t = kw6.t(pd6.f8441a);
        Resources resources = this.q;
        if (t) {
            this.o.setCenterPaddingCompensation(resources.getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.base_editor_menu_item_icon_height_landscape) % 2);
        } else {
            this.o.setCenterPaddingCompensation(resources.getDimensionPixelOffset(com.oplus.gallery.basebiz.R$dimen.base_editor_menu_item_icon_width) % 2);
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        COUISeekBar cOUISeekBar = (COUISeekBar) this.g.findViewById(com.oplus.gallery.photoeditor.R$id.filter_seek_bar);
        this.D = cOUISeekBar;
        cOUISeekBar.setVisibility(4);
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(com.oplus.gallery.photoeditor.R$id.filter_horizontal_list);
        this.o = editorLinearListView;
        editorLinearListView.setHorizontalFlingFriction(EditorLinearListView.E);
        ((EditorMenuItemView) this.g.findViewById(com.oplus.gallery.photoeditor.R$id.choose)).setNormalDrawFlag(64);
        this.C = kw6.r(FilterLoader.Filter.getFilterIdArray(), FilterLoader.Filter.getFilterTextArray());
        for (int i = 0; i < this.C.size(); i++) {
            sl6 sl6 = (sl6) this.C.get(i);
            if ((sl6.getViewId() == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_filter_jiangwen_1 && x8n.a("first_using_filter_jiangwen_number_one")) || (sl6.getViewId() == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_filter_jiangwen_2 && x8n.a("first_using_filter_jiangwen_number_two"))) {
                sl6.setCornerTipsShow(true);
            }
        }
        this.B = new a(this.c, this.C);
        this.A = 0;
        EditorLinearListView editorLinearListView2 = this.o;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setKeepFocusItemPosition(0);
        }
        this.B.L(this.A);
        a aVar = this.B;
        aVar.m = true;
        aVar.f13607a = true;
        aVar.l = false;
        aVar.f = this;
        this.o.setAdapter(aVar);
        this.o.setDisplayInCenter(true);
        this.D.setOnSeekBarChangeListener(this);
        this.o.setOnAdsorptionChangeListener(this);
        this.o.setOnCenterViewChangedListener(this);
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter.a
    public final void i(View view, int i, Object obj) {
        boolean z;
        if (view.getId() == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_filter_jiangwen_1 && x8n.a("first_using_filter_jiangwen_number_one")) {
            x8n.c("first_using_filter_jiangwen_number_one", false);
        } else if (view.getId() == com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_filter_jiangwen_2 && x8n.a("first_using_filter_jiangwen_number_two")) {
            x8n.c("first_using_filter_jiangwen_number_two", false);
        }
        if (x8n.a("first_using_filter_jiangwen_number_one") || x8n.a("first_using_filter_jiangwen_number_two")) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            x8n.c("need_update_filter_tips", true);
        }
        sl6 sl6 = (sl6) this.C.get(i);
        if (sl6 != null && sl6.isCornerTipsShow()) {
            sl6.setCornerTipsShow(false);
            this.B.Q(i);
        }
        COUISeekBar cOUISeekBar = this.D;
        if (cOUISeekBar != null) {
            cOUISeekBar.setVisibility(4);
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(COUISeekBar cOUISeekBar) {
        this.o.setTouchable(false);
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(COUISeekBar cOUISeekBar) {
        this.o.setTouchable(true);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView.e
    public final void w(int i, int i2, View view) {
        if (this.o.p) {
            g0(new hi6(this, view, i2));
        }
    }

    @Override // com.coui.appcompat.seekbar.COUISeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(COUISeekBar cOUISeekBar, int i, boolean z) {
    }
}
