package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.playorder;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.i39;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.zt1;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecycleViewHolder;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter;
import com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuItemBorderAnimViewHolder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GifSynthesisPlayOrderUIController.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/oplus/gallery/pictureeditorpage/app/gifsynthesis/playorder/GifSynthesisPlayOrderUIController$initTabView$1", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuAdapter;", "Lcom/oplus/aiunit/vision/sl6;", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class GifSynthesisPlayOrderUIController$initTabView$1 extends EditorMenuAdapter<sl6> {
    public final float q = (((float) Color.alpha(this.d.getColor(R$color.base_editor_menu_item_out_border_stroke_color))) * 1.0f) / ((float) 255);
    public final int r = this.d.getColor(R$color.base_editor_menu_item_mask);

    public GifSynthesisPlayOrderUIController$initTabView$1(Context context, ArrayList<sl6> arrayList) {
        super(context, arrayList);
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter, com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter
    public final BaseRecycleViewHolder C(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "itemView");
        EditorMenuItemBorderAnimViewHolder editorMenuItemBorderAnimViewHolder = new EditorMenuItemBorderAnimViewHolder(view, new rl6(), new go6());
        V(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.v(true);
        editorMenuItemBorderAnimViewHolder.i(editorMenuItemBorderAnimViewHolder);
        editorMenuItemBorderAnimViewHolder.m(0.0f);
        editorMenuItemBorderAnimViewHolder.C(0.0f);
        editorMenuItemBorderAnimViewHolder.s(this.q);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) editorMenuItemBorderAnimViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        if (editorMenuItemView != null) {
            editorMenuItemView.setForceDrawOutBorder(true);
        }
        editorMenuItemBorderAnimViewHolder.f(new i39(this, editorMenuItemView));
        return editorMenuItemBorderAnimViewHolder;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorMenuAdapter
    /* renamed from: R */
    public final void z(BaseRecycleViewHolder baseRecycleViewHolder, int i, sl6 sl6) {
        Intrinsics.checkNotNullParameter(baseRecycleViewHolder, "viewHolder");
        super.z(baseRecycleViewHolder, i, sl6);
        TextView textView = (TextView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_name);
        int i2 = 1;
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        EditorMenuItemView editorMenuItemView = (EditorMenuItemView) baseRecycleViewHolder.findViewById(R$id.base_editorMenuItem_item_icon);
        editorMenuItemView.setNormalDrawFlag(47);
        editorMenuItemView.setSelectedDrawFlag(127);
        if (!editorMenuItemView.isSelected()) {
            i2 = 2;
        }
        zt1.b(baseRecycleViewHolder, i2);
    }
}
