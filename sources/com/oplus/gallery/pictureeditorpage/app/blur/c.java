package com.oplus.gallery.pictureeditorpage.app.blur;

import com.oplus.aiunit.vision.iqk;
import com.oplus.gallery.pictureeditorpage.app.blur.b;

/* compiled from: EditorBlurringUIController.java */
/* loaded from: classes10.dex */
public final class c extends iqk {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f15265a;

    public c(b bVar) {
        this.f15265a = bVar;
    }

    @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
    public final boolean d() {
        b.d dVar = this.f15265a.H;
        if (dVar != null) {
            a.this.E(true);
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
    public final void g() {
        b.d dVar = this.f15265a.H;
        if (dVar != null) {
            a.this.E(false);
        }
    }
}
