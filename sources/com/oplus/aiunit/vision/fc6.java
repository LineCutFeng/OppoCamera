package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.b;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.size.c;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;

/* compiled from: EditorAiIDPhotoSizeState.kt */
/* loaded from: classes10.dex */
public final class fc6 extends yb6 {
    public fc6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Size", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.yb6, com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        kge<Integer> kge = c9h.f2690a;
        c9h.i("size", TrackHelper.KEY_CANCEL);
        super.n(view);
    }

    @Override // com.oplus.aiunit.vision.yb6, com.oplus.aiunit.vision.zd6
    public final void o() {
        kge<Integer> kge = c9h.f2690a;
        c9h.i("size", "save");
        super.o();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new b();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new c(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return false;
    }
}
