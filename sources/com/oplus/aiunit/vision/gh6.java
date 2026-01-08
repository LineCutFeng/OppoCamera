package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: EditorEnhanceTextEffectState.java */
/* loaded from: classes10.dex */
public final class gh6 extends zd6 {
    public gh6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("EnhanceTextEffect", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new k97();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new jh6(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void w(q8h q8h, PhotoEditorView photoEditorView, r86 r86) {
        super.w(q8h, photoEditorView, r86);
        k97 k97 = (k97) this.g;
        jh6 jh6 = (jh6) this.h;
        pil a0 = k97.a0();
        if (a0 == null) {
            kg8.o("EditorEnhanceTextEffect", "createSheet, image pack is null!", null);
            n(null);
            return;
        }
        yvl a2 = xvl.a(a0.d.e);
        jh6.E = a2;
        k97.w = a2;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return true;
    }
}
