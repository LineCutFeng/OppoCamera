package com.oplus.gallery.photoeditor.editingvvm.transform;

import android.view.View;
import com.oplus.aiunit.vision.e0m;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.rf6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorColorAndIconAnimViewHolder;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformMenuAdapter.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/transform/TransformMenuAdapter;", "Lcom/oplus/gallery/photoeditor/widget/adapter/EditorSwitchMenuAdapter;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class TransformMenuAdapter extends EditorSwitchMenuAdapter {
    public final int C = this.q.getColor(R$color.calibration_auto_icon_state_on, null);
    public final int D = this.q.getColor(R$color.calibration_auto_icon_state_off, null);
    public final int E;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TransformMenuAdapter(BaseActivity baseActivity, List list) {
        super(baseActivity, list);
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(list, "menuItemListData");
        this.E = e0m.a(baseActivity);
    }

    @Override // com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        if (i != 1) {
            return super.C(i, view);
        }
        EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder = new EditorColorAndIconAnimViewHolder(view, new rf6(), new go6());
        V(editorColorAndIconAnimViewHolder);
        editorColorAndIconAnimViewHolder.v(true);
        editorColorAndIconAnimViewHolder.t(editorColorAndIconAnimViewHolder);
        editorColorAndIconAnimViewHolder.x(this.u);
        int i2 = this.v;
        editorColorAndIconAnimViewHolder.w(i2);
        editorColorAndIconAnimViewHolder.B(i2);
        editorColorAndIconAnimViewHolder.h(this.E);
        int i3 = this.D;
        editorColorAndIconAnimViewHolder.p(i3);
        editorColorAndIconAnimViewHolder.c(i3);
        editorColorAndIconAnimViewHolder.o(this.C);
        return editorColorAndIconAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    /* renamed from: J */
    public final void onBindViewHolder(BaseRecycleViewHolder baseRecycleViewHolder, int i) {
        View view;
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "holder");
        super.onBindViewHolder(baseRecycleViewHolder, i);
        if (Y(i) && (view = baseRecycleViewHolder.itemView) != null) {
            BaseRecyclerAdapter.M(view, true);
            view.setEnabled(true);
        }
    }

    @Override // com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter
    public final int W(int i, sl6 sl6) {
        boolean z;
        if (!Y(i)) {
            return super.W(i, sl6);
        }
        boolean z2 = false;
        if (!sl6.isEnable()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return 3;
        }
        if (!sl6.isDisableStyle()) {
            z2 = true;
        }
        if (z2) {
            return 1;
        }
        if (F() == i) {
            return 4;
        }
        return 2;
    }

    @Override // com.oplus.gallery.photoeditor.widget.adapter.EditorSwitchMenuAdapter
    public void X(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6, EditorMenuItemView editorMenuItemView) {
        View view;
        float f;
        Intrinsics.checkNotNullParameter(editorMenuItemView, "menuItemView");
        super.X(baseRecycleViewHolder, i, sl6, editorMenuItemView);
        if (Y(i)) {
            boolean z = false;
            editorMenuItemView.setDrawProgress(false);
            if (baseRecycleViewHolder != null) {
                view = baseRecycleViewHolder.itemView;
            } else {
                view = null;
            }
            if (view != null) {
                if (sl6.isEnable()) {
                    z = true;
                }
                if (z) {
                    f = 1.0f;
                } else {
                    f = this.r;
                }
                view.setAlpha(f);
            }
        }
    }

    public final boolean Y(int i) {
        sl6 sl6 = (sl6) E(i);
        if (sl6 == null || sl6.getViewId() != R$id.picture3d_editor_id_calibration_auto) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return Y(i) ? 1 : 0;
    }
}
