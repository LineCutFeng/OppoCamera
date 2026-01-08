package com.oplus.aiunit.vision;

import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;

/* compiled from: EditorAiIDPhotoBackgroundState.kt */
/* loaded from: classes10.dex */
public final class wb6 extends yb6 {
    public wb6(q8h q8h, ViewGroup viewGroup, PhotoEditorView photoEditorView) {
        super("Background", q8h, viewGroup, photoEditorView);
    }

    @Override // com.oplus.aiunit.vision.yb6, com.oplus.aiunit.vision.zd6
    public final void n(View view) {
        kge<Integer> kge = c9h.f2690a;
        c9h.i(MeicamBackgroundStoryboard.JSON_TYPE_NAME, TrackHelper.KEY_CANCEL);
        super.n(view);
    }

    @Override // com.oplus.aiunit.vision.yb6, com.oplus.aiunit.vision.zd6
    public final void o() {
        kge<Integer> kge = c9h.f2690a;
        c9h.i(MeicamBackgroundStoryboard.JSON_TYPE_NAME, "save");
        super.o();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final ljk q() {
        return new l40();
    }

    @Override // com.oplus.aiunit.vision.zd6
    public final pe6 r() {
        return new xb6(this.d, this.f, this);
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
