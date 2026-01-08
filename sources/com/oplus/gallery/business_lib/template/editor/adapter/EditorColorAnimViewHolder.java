package com.oplus.gallery.business_lib.template.editor.adapter;

import android.view.View;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.ola;
import com.oplus.aiunit.vision.vf6;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorColorAnimViewHolder.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorColorAnimViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "Lcom/oplus/aiunit/vision/ola;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditorColorAnimViewHolder extends EditorAnimViewHolder implements ola {
    public final ola d;
    public final EditorMenuItemView e = (EditorMenuItemView) findViewById(R$id.base_editorMenuItem_item_icon);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorColorAnimViewHolder(View view, vf6 vf6, go6 go6) {
        super(view, vf6, go6);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.d = vf6;
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void B(int i) {
        ola ola = this.d;
        if (ola != null) {
            ola.B(i);
        }
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void h(int i) {
        ola ola = this.d;
        if (ola != null) {
            ola.h(i);
        }
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void w(int i) {
        ola ola = this.d;
        if (ola != null) {
            ola.w(i);
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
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
            EditorMenuItemView editorMenuItemView = this.e;
            if (editorMenuItemView != null) {
                editorMenuItemView.setItemBackgroundColor(intValue);
            }
        }
    }
}
