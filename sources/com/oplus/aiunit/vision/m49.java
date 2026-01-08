package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ratio.GifSynthesisRatioUIController$initTabView$1;

/* compiled from: GifSynthesisRatioUIController.kt */
/* loaded from: classes10.dex */
public final class m49 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GifSynthesisRatioUIController$initTabView$1 f7033a;
    public final /* synthetic */ EditorMenuItemView b;

    public m49(GifSynthesisRatioUIController$initTabView$1 gifSynthesisRatioUIController$initTabView$1, EditorMenuItemView editorMenuItemView) {
        this.f7033a = gifSynthesisRatioUIController$initTabView$1;
        this.b = editorMenuItemView;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        int i = this.f7033a.r;
        EditorMenuItemView editorMenuItemView = this.b;
        if (editorMenuItemView != null && i != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}
