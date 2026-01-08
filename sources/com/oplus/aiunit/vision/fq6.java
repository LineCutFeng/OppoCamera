package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;

/* compiled from: EditorRotateClipState.java */
/* loaded from: classes10.dex */
public final class fq6 extends zd6 {
    public fq6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Rotate", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final RectF D(RectF rectF) {
        return null;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void N(boolean z) {
        super.N(z);
        PhotoEditorView photoEditorView = this.c;
        if (photoEditorView != null) {
            photoEditorView.z = PhotoEditorView.PreviewMode.EDIT;
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        if ((this.h instanceof oq6) && this.g.z()) {
            c9h.e(Integer.parseInt("2"));
        }
        super.o();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new tc3();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new oq6(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void w(q8h q8h, PhotoEditorView photoEditorView, r86 r86) {
        super.w(q8h, photoEditorView, r86);
        photoEditorView.z = PhotoEditorView.PreviewMode.EDIT;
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
