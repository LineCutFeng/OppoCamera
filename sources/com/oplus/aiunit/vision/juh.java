package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.preview.section.PreviewMosaicSection;

/* compiled from: PreviewMosaicSection.kt */
/* loaded from: classes10.dex */
public final class juh implements PhotoEditorView.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PreviewMosaicSection f6057a;

    public juh(PreviewMosaicSection previewMosaicSection) {
        this.f6057a = previewMosaicSection;
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void onAnimationEnd(int i) {
        PreviewMosaicSection previewMosaicSection = this.f6057a;
        previewMosaicSection.d.P(this);
        kg8.e("PreviewMosaicSection", "onAnimationEnd", null);
        previewMosaicSection.m();
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void n() {
    }

    @Override // com.oplus.gallery.photoeditor.base.PhotoEditorView.b
    public final void onAnimationStart(int i) {
    }
}
