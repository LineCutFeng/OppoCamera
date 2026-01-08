package com.oplus.gallery.videoeditorpage.video.business.adjust;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.rf6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$drawable;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAndIconAnimViewHolder;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.widget.adapter.EditorSwitchMenuAdapter;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdjustmentMenuAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustmentMenuAdapter;", "Lcom/oplus/gallery/videoeditorpage/widget/adapter/EditorSwitchMenuAdapter;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class AdjustmentMenuAdapter extends EditorSwitchMenuAdapter {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public Typeface G;
    public int z = 0;
    public int H = -1;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustmentMenuAdapter(ArrayList arrayList, Context context) {
        super(context, arrayList);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "menuItemListData");
        Resources resources = context.getResources();
        this.A = resources.getColor(R$color.adjust_editor_menu_item_mask, null);
        this.B = resources.getColor(R$color.adjust_editor_menu_item_normal_mask, null);
        this.C = resources.getColor(R$color.adjust_auto_enhance_state_off, null);
        this.D = resources.getColor(R$color.adjust_auto_enhance_state_on, null);
        this.E = resources.getColor(R$color.base_editor_menu_item_mask, null);
        this.F = e0m.a(context);
        Typeface typeface = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(typeface, "DEFAULT");
        this.G = typeface;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.EditorSwitchMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        if (i != 2 && i != 4) {
            return super.C(i, view);
        }
        EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder = new EditorColorAndIconAnimViewHolder(view, new rf6(), new go6());
        V(editorColorAndIconAnimViewHolder);
        editorColorAndIconAnimViewHolder.v(true);
        editorColorAndIconAnimViewHolder.t(editorColorAndIconAnimViewHolder);
        editorColorAndIconAnimViewHolder.x(this.A);
        int i2 = this.B;
        editorColorAndIconAnimViewHolder.w(i2);
        editorColorAndIconAnimViewHolder.B(i2);
        editorColorAndIconAnimViewHolder.h(this.F);
        int i3 = this.C;
        editorColorAndIconAnimViewHolder.p(i3);
        editorColorAndIconAnimViewHolder.c(i3);
        editorColorAndIconAnimViewHolder.o(this.D);
        return editorColorAndIconAnimViewHolder;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.EditorSwitchMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final int D(int i) {
        return R$layout.videoeditor_menu_adjust_item_layout;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.EditorSwitchMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        super.z(baseRecycleViewHolder, i, sl6);
        if (this.z == i) {
            this.H = -1;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.EditorSwitchMenuAdapter
    public final int W(int i, sl6 sl6) {
        boolean z;
        if (!sl6.isDisableStyle()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 1;
        }
        if (this.z == i && this.H == 2) {
            return 2;
        }
        return 3;
    }

    @Override // com.oplus.gallery.videoeditorpage.widget.adapter.EditorSwitchMenuAdapter
    public final void X(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6, EditorMenuItemView editorMenuItemView) {
        boolean z;
        EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(editorMenuItemView, "menuItemView");
        if (sl6.getViewId() == R$id.picture3d_editor_id_adjust_auto_adjust) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (baseRecycleViewHolder instanceof EditorColorAndIconAnimViewHolder) {
                editorColorAndIconAnimViewHolder = (EditorColorAndIconAnimViewHolder) baseRecycleViewHolder;
            } else {
                editorColorAndIconAnimViewHolder = null;
            }
            if (editorColorAndIconAnimViewHolder != null) {
                editorColorAndIconAnimViewHolder.q(sl6.isIconColorAnimEnable());
            }
            editorMenuItemView.setDrawProgress(false);
            if (sl6.isDisableStyle()) {
                i2 = R$drawable.picture3d_editor_ic_adjustment_auto_enhance_selector;
            } else {
                i2 = R$drawable.picture3d_editor_ic_adjustment_auto_enhance_state_on;
            }
            editorMenuItemView.setIconResource(i2);
            if (sl6.isDisableStyle()) {
                i3 = this.E;
            } else {
                i3 = this.F;
            }
            editorMenuItemView.setItemBackgroundColor(i3);
        } else {
            super.X(baseRecycleViewHolder, i, sl6, editorMenuItemView);
        }
        editorMenuItemView.setCenterTextTypeface(this.G);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        boolean z;
        if (this.n == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i == 0) {
            if (z) {
                return 2;
            }
            return 4;
        } else if (z) {
            return 0;
        } else {
            return 1;
        }
    }
}
