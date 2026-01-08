package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: EditorFilterState.java */
/* loaded from: classes10.dex */
public final class di6 extends zd6 {
    public di6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Filter", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        super.o();
        pe6 pe6 = this.h;
        if (pe6 != null && (pe6 instanceof ii6) && this.g.z()) {
            c9h.e(Integer.parseInt("3"));
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.E.p = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new r08();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new ii6(this.d, this.f, this);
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
