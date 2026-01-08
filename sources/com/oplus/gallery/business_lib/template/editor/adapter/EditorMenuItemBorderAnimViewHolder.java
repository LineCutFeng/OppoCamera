package com.oplus.gallery.business_lib.template.editor.adapter;

import android.view.View;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.lla;
import com.oplus.aiunit.vision.rl6;
import com.oplus.aiunit.vision.s4a;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorMenuItemBorderAnimViewHolder.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorMenuItemBorderAnimViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorViewAlphaAnimViewHolder;", "Lcom/oplus/aiunit/vision/s4a;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditorMenuItemBorderAnimViewHolder extends EditorViewAlphaAnimViewHolder implements s4a {
    public final lla e;
    public final EditorMenuItemView f = (EditorMenuItemView) findViewById(R$id.base_editorMenuItem_item_icon);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorMenuItemBorderAnimViewHolder(View view, rl6 rl6, go6 go6) {
        super(view, rl6, go6);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.e = rl6;
    }

    @Override // com.oplus.aiunit.vision.s4a
    public final int n() {
        EditorMenuItemView editorMenuItemView = this.f;
        if (editorMenuItemView != null) {
            return editorMenuItemView.getOutBorderStrokeColor();
        }
        return 0;
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorViewAlphaAnimViewHolder, com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
    public final void z(Object obj) {
        Integer num;
        Intrinsics.checkNotNullParameter(obj, "value");
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        if (num != null) {
            int intValue = num.intValue();
            EditorMenuItemView editorMenuItemView = this.f;
            if (editorMenuItemView != null) {
                editorMenuItemView.setOutBorderStrokeColor(intValue);
            }
        }
    }
}
