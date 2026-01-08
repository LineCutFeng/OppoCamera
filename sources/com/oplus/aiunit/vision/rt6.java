package com.oplus.aiunit.vision;

import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.base.processor.entry.ColorSizeEntry$ColorEntry;
import com.oplus.gallery.pictureeditorpage.app.text.a;
import com.oplus.tblplayer.misc.MediaInfo;

/* compiled from: EditorTextState.java */
/* loaded from: classes10.dex */
public final class rt6 extends zd6 {
    public a p;

    public rt6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super(MediaInfo.RENDERER_TYPE_TEXT, q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void o() {
        pe6 pe6 = this.h;
        if (pe6 != null) {
            if (pe6 instanceof a) {
                a aVar = (a) pe6;
                ColorSizeEntry$ColorEntry colorSizeEntry$ColorEntry = aVar.D;
                if (!(colorSizeEntry$ColorEntry == null || colorSizeEntry$ColorEntry == ColorSizeEntry$ColorEntry.TRANSPARENT)) {
                    colorSizeEntry$ColorEntry.name();
                }
                if (aVar.A != null) {
                    if (this.g.z()) {
                        c9h.e(Integer.parseInt("7"));
                    }
                } else {
                    return;
                }
            }
            super.o();
        }
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final void p() {
        super.p();
        this.b.E.p = true;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        sr5 sr5 = new sr5();
        sr5.r = this.p;
        return sr5;
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        a aVar = new a(this.d, this.f, this);
        this.p = aVar;
        return aVar;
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
