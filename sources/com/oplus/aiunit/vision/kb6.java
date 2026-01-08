package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: EditorAdjustmentState.java */
/* loaded from: classes10.dex */
public final class kb6 extends zd6 {
    public kb6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("enhance_adjust", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        super.o();
        pe6 pe6 = this.h;
        if ((pe6 instanceof nb6) && ((nb6) pe6).D != null && this.g.z()) {
            c9h.e(Integer.parseInt("16"));
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.E.p = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new cw();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new nb6(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
