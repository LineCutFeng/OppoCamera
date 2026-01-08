package com.oplus.aiunit.vision;

/* compiled from: EditorRotateClipUIController.java */
/* loaded from: classes10.dex */
public final class mq6 extends iqk {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ oq6 f7283a;

    public mq6(oq6 oq6) {
        this.f7283a = oq6;
    }

    @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
    public final boolean a() {
        oq6 oq6 = this.f7283a;
        oq6.p.c.getClass();
        oq6.E0();
        oq6.S.a();
        return true;
    }

    @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
    public final boolean b(float f, float f2, float f3, float f4, kdj kdj) {
        oq6 oq6 = this.f7283a;
        boolean d = oq6.p.c.d(f, f2, f3, f, f2, f4, kdj);
        oq6.E0();
        oq6.S.a();
        return d;
    }

    @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
    public final boolean c(float f, float f2) {
        oq6 oq6 = this.f7283a;
        boolean onScroll = oq6.p.c.onScroll(null, null, f, f2);
        oq6.E0();
        return onScroll;
    }

    @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
    public final boolean d() {
        this.f7283a.z0();
        return false;
    }

    @Override // com.oplus.aiunit.vision.iqk, com.oplus.gallery.foundation.ui.gesture.GestureRecognizerView.b
    public final boolean f(float f, float f2, float f3, float f4) {
        return this.f7283a.p.c.i(f, f2, f3, f, f2, f4, null);
    }
}
