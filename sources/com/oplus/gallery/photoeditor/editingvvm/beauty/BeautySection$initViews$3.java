package com.oplus.gallery.photoeditor.editingvvm.beauty;

import android.content.res.Resources;
import android.graphics.Paint;
import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.g5j;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.n4a;
import com.oplus.aiunit.vision.q8j;
import com.oplus.aiunit.vision.rf6;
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
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAndIconAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BeautySection.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/beauty/BeautySection$initViews$3", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class BeautySection$initViews$3 extends EditorMenuAdapter<sl6> {
    public final int A;
    public final int B;
    public final /* synthetic */ BeautySection C;
    public final float q;
    public final float r;
    public final float s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BeautySection$initViews$3(BeautySection beautySection, BaseActivity baseActivity, List<? extends sl6> list) {
        super(baseActivity, list);
        float f;
        float f2;
        this.C = beautySection;
        doj doj = BeautySection.E;
        Resources resources = beautySection.g;
        float f3 = 0.0f;
        if (resources != null) {
            f = resources.getFloat(R$dimen.base_editor_menu_state_disable_gone_alpha);
        } else {
            f = 0.0f;
        }
        this.q = f;
        Resources resources2 = beautySection.g;
        if (resources2 != null) {
            f2 = resources2.getFloat(R$dimen.base_editor_menu_state_disable_alpha);
        } else {
            f2 = 0.0f;
        }
        this.r = f2;
        this.s = resources2 != null ? resources2.getFloat(R$dimen.base_editor_menu_state_default_alpha) : f3;
        int i = R$color.adjust_editor_menu_item_mask;
        BaseActivity baseActivity2 = beautySection.f;
        this.t = baseActivity2.getColor(i);
        int i2 = R$color.adjust_editor_menu_item_normal_mask;
        this.u = baseActivity2.getColor(i2);
        this.v = baseActivity2.getColor(R$color.adjust_editor_menu_item_progress_undone_color);
        this.w = baseActivity2.getColor(R$color.adjust_editor_menu_item_normal_progress_undone_color);
        this.x = baseActivity2.getColor(i);
        this.y = baseActivity2.getColor(i2);
        this.z = baseActivity2.getColor(R$color.adjust_auto_enhance_state_off);
        this.A = baseActivity2.getColor(R$color.adjust_auto_enhance_state_on);
        this.B = baseActivity2.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_editor_menu_bounder_color);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        if (i == 2 || i == 3) {
            EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder = new EditorColorAndIconAnimViewHolder(view, new rf6(), new go6());
            V(editorColorAndIconAnimViewHolder);
            editorColorAndIconAnimViewHolder.v(true);
            editorColorAndIconAnimViewHolder.t(editorColorAndIconAnimViewHolder);
            editorColorAndIconAnimViewHolder.x(this.x);
            int i2 = this.y;
            editorColorAndIconAnimViewHolder.w(i2);
            editorColorAndIconAnimViewHolder.B(i2);
            editorColorAndIconAnimViewHolder.h(this.B);
            int i3 = this.z;
            editorColorAndIconAnimViewHolder.p(i3);
            editorColorAndIconAnimViewHolder.c(i3);
            editorColorAndIconAnimViewHolder.o(this.A);
            return editorColorAndIconAnimViewHolder;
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
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        int i2;
        int i3;
        EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder;
        int i4;
        n4a n4a;
        n4a n4a2;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(163);
        editorMenuItemView.setSelectedDrawFlag(179);
        int i5 = 2;
        boolean z = false;
        if (this.C.D.contains(Integer.valueOf(i))) {
            if (baseRecycleViewHolder instanceof EditorColorAndIconAnimViewHolder) {
                editorColorAndIconAnimViewHolder = (EditorColorAndIconAnimViewHolder) baseRecycleViewHolder;
            } else {
                editorColorAndIconAnimViewHolder = null;
            }
            if (editorColorAndIconAnimViewHolder != null) {
                editorColorAndIconAnimViewHolder.q(sl6.isIconColorAnimEnable());
            }
            if (!sl6.isDisableStyle()) {
                i5 = 1;
            } else {
                if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                    n4a2 = new q8j();
                } else {
                    n4a2 = new g5j();
                }
                if (n4a2.b() != BeautyFeatureType.IPU && sl6.isSelected()) {
                    i5 = 4;
                }
            }
            zt1.b(baseRecycleViewHolder, i5);
            boolean isDisableStyle = sl6.isDisableStyle();
            int i6 = this.z;
            int i7 = this.A;
            if (isDisableStyle) {
                i4 = i6;
            } else {
                i4 = i7;
            }
            editorMenuItemView.setIconDrawableTintColor(i4);
            if (bq4.e("feature_is_support_ipu_beauty", false, 4)) {
                n4a = new q8j();
            } else {
                n4a = new g5j();
            }
            if (n4a.b() == BeautyFeatureType.IPU) {
                if (!sl6.isDisableStyle()) {
                    i6 = i7;
                }
                editorMenuItemView.setPaintColorFilter(i6);
            }
            editorMenuItemView.setDrawProgress(false);
            return;
        }
        if (editorMenuItemView.isSelected()) {
            i2 = this.t;
        } else {
            i2 = this.u;
        }
        editorMenuItemView.setItemBackgroundColor(i2);
        if (editorMenuItemView.isSelected()) {
            i3 = this.v;
        } else {
            i3 = this.w;
        }
        editorMenuItemView.setProgressUndoneColor(i3);
        editorMenuItemView.setDrawProgress(true);
        editorMenuItemView.setDrawZeroProgress(false);
        editorMenuItemView.setProgressPaintCap(Paint.Cap.ROUND);
        String centerText = editorMenuItemView.getCenterText();
        if (centerText == null || centerText.length() == 0) {
            z = true;
        }
        editorMenuItemView.setDrawImage(z);
        editorMenuItemView.setTextColor(this.d.getColor(R$color.base_editor_menu_item_text_color));
        if (!sl6.isDisableStyle()) {
            zt1.b(baseRecycleViewHolder, 1);
        } else if (sl6.isSelected()) {
            zt1.b(baseRecycleViewHolder, 2);
        } else {
            zt1.b(baseRecycleViewHolder, 3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2;
        int i3 = this.n;
        doj doj = BeautySection.E;
        BeautySection beautySection = this.C;
        beautySection.getClass();
        if (i3 == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (!beautySection.D.contains(Integer.valueOf(i))) {
            return i2 ^ 1;
        }
        if (i2 != 0) {
            return 2;
        }
        return 3;
    }
}
