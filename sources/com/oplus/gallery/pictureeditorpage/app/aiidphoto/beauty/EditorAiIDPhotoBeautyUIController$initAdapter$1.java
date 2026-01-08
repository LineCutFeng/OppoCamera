package com.oplus.gallery.pictureeditorpage.app.aiidphoto.beauty;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import com.baidu.platform.comapi.map.MapController;
import com.oplus.aiunit.vision.cc6;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.rw6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.vf6;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.R$layout;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAnimViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder;
import com.oplus.gallery.photoeditor.R$drawable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorAiIDPhotoBeautyUIController.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/aiidphoto/beauty/EditorAiIDPhotoBeautyUIController$initAdapter$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EditorAiIDPhotoBeautyUIController$initAdapter$1 extends EditorMenuAdapter<sl6> {
    public final float q;
    public final float r;
    public final float s;
    public final /* synthetic */ cc6 t;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorAiIDPhotoBeautyUIController$initAdapter$1(cc6 cc6, Context context, ArrayList arrayList) {
        super(context, arrayList);
        this.t = cc6;
        this.q = cc6.q.getFloat(R$dimen.base_editor_menu_state_disable_gone_alpha);
        int i = R$dimen.base_editor_menu_state_disable_alpha;
        Resources resources = cc6.q;
        this.r = resources.getFloat(i);
        this.s = resources.getFloat(R$dimen.base_editor_menu_state_default_alpha);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        if (i == 2 || i == 3) {
            EditorColorAnimViewHolder editorColorAnimViewHolder = new EditorColorAnimViewHolder(view, new vf6(), new go6());
            V(editorColorAnimViewHolder);
            editorColorAnimViewHolder.v(true);
            editorColorAnimViewHolder.i(editorColorAnimViewHolder);
            int i2 = R$color.base_editor_menu_item_mask;
            Context context = this.d;
            editorColorAnimViewHolder.w(context.getColor(i2));
            editorColorAnimViewHolder.B(context.getColor(i2));
            editorColorAnimViewHolder.h(context.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_editor_menu_bounder_color));
            return editorColorAnimViewHolder;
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
        boolean z;
        int i2;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(sl6, MapController.ITEM_LAYER_TAG);
        super.z(baseRecycleViewHolder, i, sl6);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(35);
        editorMenuItemView.setSelectedDrawFlag(51);
        editorMenuItemView.setDrawCenterIcon(TextUtils.isEmpty(sl6.getCenterText()));
        int i3 = 1;
        editorMenuItemView.setDrawBackgroundColor(true);
        int viewId = sl6.getViewId();
        int i4 = com.oplus.gallery.photoeditor.R$id.picture3d_editor_id_beauty_one_key_beauty;
        cc6 cc6 = this.t;
        Context context = this.d;
        if (viewId == i4) {
            baseRecycleViewHolder.findViewById(R$id.base_color_dot).setVisibility(4);
            if (sl6.isDisableStyle()) {
                i3 = 2;
            }
            zt1.b(baseRecycleViewHolder, i3);
            if (sl6.isDisableStyle()) {
                editorMenuItemView.setIconResource(R$drawable.picture3d_editor_ic_beauty_one_key_beauty_selector);
                editorMenuItemView.setTextColor(context.getColor(R$color.base_editor_menu_item_text_color));
            } else {
                editorMenuItemView.setIconResource(R$drawable.picture3d_editor_ic_beauty_one_key_beauty_state_on);
                editorMenuItemView.setTextColor(context.getColor(R$color.base_black));
            }
        } else if (cc6.C0().contains(Integer.valueOf(sl6.getViewId()))) {
            baseRecycleViewHolder.findViewById(R$id.base_color_dot).setVisibility(4);
            if (sl6.isDisableStyle()) {
                i3 = 2;
            }
            zt1.b(baseRecycleViewHolder, i3);
            if (sl6.isDisableStyle()) {
                editorMenuItemView.setIconDrawableTintColor(context.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_editor_menu_bounder_color));
            } else {
                editorMenuItemView.setIconDrawableTintColor(context.getColor(R$color.adjust_auto_enhance_state_on));
            }
            if (sl6.isDisableStyle()) {
                i2 = context.getColor(com.oplus.gallery.photoeditor.R$color.picture3d_editor_menu_bounder_color);
            } else {
                i2 = context.getColor(R$color.adjust_auto_enhance_state_on);
            }
            editorMenuItemView.setPaintColorFilter(i2);
        } else {
            editorMenuItemView.setItemBackgroundColor(context.getColor(R$color.base_editor_menu_item_mask));
            editorMenuItemView.setTextColor(context.getColor(R$color.base_editor_menu_item_text_color));
            String centerText = editorMenuItemView.getCenterText();
            if (centerText == null || centerText.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            editorMenuItemView.setDrawImage(z);
            if (!sl6.isDisableStyle()) {
                zt1.b(baseRecycleViewHolder, 1);
            } else if (cc6.T == i && cc6.U == 2) {
                zt1.b(baseRecycleViewHolder, 2);
            } else {
                zt1.b(baseRecycleViewHolder, 3);
            }
        }
        if (cc6.T == i) {
            cc6.U = -1;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2;
        if (this.n == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (!this.t.B0().contains(Integer.valueOf(i))) {
            return i2 ^ 1;
        }
        if (i2 != 0) {
            return 2;
        }
        return 3;
    }
}
