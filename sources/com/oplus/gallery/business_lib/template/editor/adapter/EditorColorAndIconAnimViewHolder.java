package com.oplus.gallery.business_lib.template.editor.adapter;

import android.view.View;
import com.oplus.aiunit.vision.cca;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.nla;
import com.oplus.aiunit.vision.rf6;
import com.oplus.gallery.basebiz.R$id;
import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorColorAndIconAnimViewHolder.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorColorAndIconAnimViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "Lcom/oplus/aiunit/vision/nla;", "Lcom/oplus/aiunit/vision/cca;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class EditorColorAndIconAnimViewHolder extends EditorAnimViewHolder implements nla, cca {
    public final nla d;
    public final EditorMenuItemView e = (EditorMenuItemView) findViewById(R$id.base_editorMenuItem_item_icon);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorColorAndIconAnimViewHolder(View view, rf6 rf6, go6 go6) {
        super(view, rf6, go6);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.d = rf6;
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void B(int i) {
        nla nla = this.d;
        if (nla != null) {
            nla.B(i);
        }
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void c(int i) {
        nla nla = this.d;
        if (nla != null) {
            nla.c(i);
        }
    }

    @Override // com.oplus.aiunit.vision.cca
    public final void d(Integer num) {
        Intrinsics.checkNotNullParameter(num, "value");
        if (!(num instanceof Integer)) {
            num = null;
        }
        if (num != null) {
            int intValue = num.intValue();
            EditorMenuItemView editorMenuItemView = this.e;
            if (editorMenuItemView != null) {
                editorMenuItemView.setIconDrawableTintColor(intValue);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void h(int i) {
        nla nla = this.d;
        if (nla != null) {
            nla.h(i);
        }
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void o(int i) {
        nla nla = this.d;
        if (nla != null) {
            nla.o(i);
        }
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void p(int i) {
        nla nla = this.d;
        if (nla != null) {
            nla.p(i);
        }
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void q(boolean z) {
        nla nla = this.d;
        if (nla != null) {
            nla.q(z);
        }
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void t(EditorColorAndIconAnimViewHolder editorColorAndIconAnimViewHolder) {
        nla nla = this.d;
        if (nla != null) {
            nla.t(editorColorAndIconAnimViewHolder);
        }
    }

    @Override // com.oplus.aiunit.vision.ola
    public final void w(int i) {
        nla nla = this.d;
        if (nla != null) {
            nla.w(i);
        }
    }

    @Override // com.oplus.aiunit.vision.nla
    public final void x(int i) {
        nla nla = this.d;
        if (nla != null) {
            nla.x(i);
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
