package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.playorder.GifSynthesisPlayOrderUIController$initTabView$1;

/* compiled from: GifSynthesisPlayOrderUIController.kt */
/* loaded from: classes10.dex */
public final class i39 implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GifSynthesisPlayOrderUIController$initTabView$1 f5333a;
    public final /* synthetic */ EditorMenuItemView b;

    public i39(GifSynthesisPlayOrderUIController$initTabView$1 gifSynthesisPlayOrderUIController$initTabView$1, EditorMenuItemView editorMenuItemView) {
        this.f5333a = gifSynthesisPlayOrderUIController$initTabView$1;
        this.b = editorMenuItemView;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        int i = this.f5333a.r;
        EditorMenuItemView editorMenuItemView = this.b;
        if (editorMenuItemView != null && i != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}
