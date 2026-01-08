package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.widget.EditorMenuItemView;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.adapter.PrivacyMenuAdapter;

/* compiled from: PrivacyMenuAdapter.kt */
/* loaded from: classes10.dex */
public final class fxh implements ry0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PrivacyMenuAdapter f4331a;
    public final /* synthetic */ EditorMenuItemView b;

    public fxh(PrivacyMenuAdapter privacyMenuAdapter, EditorMenuItemView editorMenuItemView) {
        this.f4331a = privacyMenuAdapter;
        this.b = editorMenuItemView;
    }

    @Override // com.oplus.aiunit.vision.ry0
    public final void a(float f) {
        int i = this.f4331a.r;
        EditorMenuItemView editorMenuItemView = this.b;
        if (editorMenuItemView != null && i != 0) {
            editorMenuItemView.setItemBackgroundColor(kw6.d(f, i));
        }
    }
}
