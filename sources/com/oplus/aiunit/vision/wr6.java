package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y3l;
import com.oplus.gallery.videoeditorpage.video.business.speeder.EditorSpeederUIController;
import com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorSpeederUIController.kt */
/* loaded from: classes11.dex */
public final class wr6 implements cbe {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorSpeederUIController f11821a;
    public final /* synthetic */ igm b;

    public wr6(EditorSpeederUIController editorSpeederUIController, igm igm) {
        this.f11821a = editorSpeederUIController;
        this.b = igm;
    }

    @Override // com.oplus.aiunit.vision.cbe
    public final void a(float f) {
        this.f11821a.q0().H((double) f);
    }

    @Override // com.oplus.aiunit.vision.cbe
    public final void b() {
        ch6 ch6 = this.f11821a.q0().b;
        if (!ch6.J()) {
            ch6 = null;
        }
        if (ch6 != null) {
            ch6.n0();
        }
        TrackLayout trackLayout = this.b.b;
        trackLayout.c.g();
        trackLayout.f.fling(0);
    }

    @Override // com.oplus.aiunit.vision.cbe
    public final void c(float f, String str) {
        Intrinsics.checkNotNullParameter(str, "label");
        EditorSpeederUIController editorSpeederUIController = this.f11821a;
        editorSpeederUIController.q0().A(editorSpeederUIController.Q, y3l.a.b((double) f, 2), false);
    }
}
