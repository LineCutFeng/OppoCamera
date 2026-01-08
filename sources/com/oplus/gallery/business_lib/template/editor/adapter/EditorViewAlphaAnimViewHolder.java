package com.oplus.gallery.business_lib.template.editor.adapter;

import android.view.View;
import com.oplus.aiunit.vision.go6;
import com.oplus.aiunit.vision.lla;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorViewAlphaAnimViewHolder.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorViewAlphaAnimViewHolder;", "Lcom/oplus/gallery/business_lib/template/editor/adapter/EditorAnimViewHolder;", "Lcom/oplus/aiunit/vision/lla;", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class EditorViewAlphaAnimViewHolder extends EditorAnimViewHolder implements lla {
    public final lla d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorViewAlphaAnimViewHolder(View view, lla lla, go6 go6) {
        super(view, lla, go6);
        Intrinsics.checkNotNullParameter(view, "itemView");
        this.d = lla;
    }

    @Override // com.oplus.aiunit.vision.lla
    public final void C(float f) {
        lla lla = this.d;
        if (lla != null) {
            lla.C(f);
        }
    }

    @Override // com.oplus.aiunit.vision.lla
    public final boolean a() {
        lla lla = this.d;
        if (lla != null) {
            return lla.a();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.lla
    public final void m(float f) {
        lla lla = this.d;
        if (lla != null) {
            lla.m(f);
        }
    }

    @Override // com.oplus.aiunit.vision.lla
    public final void s(float f) {
        lla lla = this.d;
        if (lla != null) {
            lla.s(f);
        }
    }

    @Override // com.oplus.gallery.business_lib.template.editor.adapter.EditorAnimViewHolder, com.oplus.aiunit.vision.h3a
    public void z(Object obj) {
        Float f;
        Intrinsics.checkNotNullParameter(obj, "value");
        if (obj instanceof Float) {
            f = (Float) obj;
        } else {
            f = null;
        }
        if (f != null) {
            this.itemView.setAlpha(f.floatValue());
        }
    }
}
