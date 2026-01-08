package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.blur.a;
import com.oplus.gallery.pictureeditorpage.app.blur.b;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;

/* compiled from: EditorBlurringState.java */
/* loaded from: classes10.dex */
public final class ye6 extends zd6 {
    public ye6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Blurring", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        pe6 pe6 = this.h;
        if (pe6 != null && (pe6 instanceof b) && this.g.z()) {
            c9h.e(Integer.parseInt(TrackHelper.VALUE_SOURCE_WHATSAPP));
        }
        super.o();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.E.p = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new a();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new b(this.d, this.f, this);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean y() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final boolean z() {
        return false;
    }
}
