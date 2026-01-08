package com.oplus.gallery.photoeditor.widget.adapter;

import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import com.oplus.aiunit.core.protocol.AIProtocol;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.rw6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.photoeditor.R$font;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorSwitchMenuAdapter.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photoeditor/widget/adapter/EditorSwitchMenuAdapter;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class EditorSwitchMenuAdapter extends EditorMenuAdapter<sl6> {
    public final int A;
    public final Typeface B;
    public final Resources q;
    public final float r;
    public final float s;
    public final float t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorSwitchMenuAdapter(BaseActivity baseActivity, List list) {
        super(baseActivity, list);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(list, "menuItemListData");
        Resources resources = baseActivity.getResources();
        this.q = resources;
        int i = R$dimen.base_editor_menu_state_disable_alpha;
        this.r = resources.getFloat(i);
        this.s = resources.getFloat(i);
        this.t = resources.getFloat(R$dimen.base_editor_menu_state_default_alpha);
        this.u = resources.getColor(R$color.adjust_editor_menu_item_mask, null);
        this.v = resources.getColor(R$color.adjust_editor_menu_item_normal_mask, null);
        this.w = e0m.d(baseActivity);
        this.x = e0m.d(baseActivity);
        this.y = e0m.a(baseActivity);
        this.z = e0m.a(baseActivity);
        this.A = e0m.a(baseActivity);
        Typeface font = baseActivity.getResources().getFont(R$font.videoeditor_d_din_pro_700_bold);
        Intrinsics.checkNotNullExpressionValue(font, "getFont(...)");
        this.B = font;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorViewAlphaAnimViewHolder editorViewAlphaAnimViewHolder = new EditorViewAlphaAnimViewHolder(view, new rw6(), new go6());
        V(editorViewAlphaAnimViewHolder);
        editorViewAlphaAnimViewHolder.v(true);
        editorViewAlphaAnimViewHolder.i(editorViewAlphaAnimViewHolder);
        editorViewAlphaAnimViewHolder.m(this.r);
        editorViewAlphaAnimViewHolder.C(this.s);
        editorViewAlphaAnimViewHolder.s(this.t);
        return editorViewAlphaAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public int D(int i) {
        return R$layout.base_editor_menu_adjust_item_layout;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(AIProtocol.PROTOCOL_VERSION_AIGC_LOCAL);
        editorMenuItemView.setSelectedDrawFlag(147);
        editorMenuItemView.setDrawBackgroundColor(true);
        Intrinsics.checkNotNull(editorMenuItemView);
        X(baseRecycleViewHolder, i, sl6, editorMenuItemView);
    }

    public int W(int i, sl6 sl6) {
        boolean z;
        if (!sl6.isDisableStyle()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 1;
        }
        return 2;
    }

    public void X(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6, EditorMenuItemView editorMenuItemView) {
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(editorMenuItemView, "menuItemView");
        if (editorMenuItemView.isSelected()) {
            i2 = this.u;
        } else {
            i2 = this.v;
        }
        editorMenuItemView.setItemBackgroundColor(i2);
        if (editorMenuItemView.isSelected()) {
            i3 = this.w;
        } else {
            i3 = this.x;
        }
        editorMenuItemView.setProgressUndoneColor(i3);
        if (editorMenuItemView.isSelected()) {
            i4 = this.y;
        } else {
            i4 = this.z;
        }
        editorMenuItemView.setProgressDoneColor(i4);
        editorMenuItemView.setDrawProgress(true);
        editorMenuItemView.setDrawZeroProgress(false);
        editorMenuItemView.setProgressPaintCap(Paint.Cap.ROUND);
        editorMenuItemView.setCenterTextTypeface(this.B);
        editorMenuItemView.setTextColor(this.A);
        if (baseRecycleViewHolder != null) {
            zt1.b(baseRecycleViewHolder, W(i, sl6));
        }
    }
}
