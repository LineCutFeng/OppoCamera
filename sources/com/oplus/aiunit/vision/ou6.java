package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.ui.rotateclip2.RotateClipFrameView;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorTransformUIController.kt */
/* loaded from: classes11.dex */
public final class ou6 implements gs4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditorTransformUIController f8226a;

    public ou6(EditorTransformUIController editorTransformUIController) {
        this.f8226a = editorTransformUIController;
    }

    @Override // com.oplus.aiunit.vision.gs4
    public final void a() {
        RotateClipFrameView k0 = this.f8226a.k0();
        if (k0.v()) {
            k0.A(false, false);
            k0.t(0);
            k0.invalidate();
        }
    }

    @Override // com.oplus.aiunit.vision.gs4
    public final void b() {
        this.f8226a.k0().w(true);
    }

    @Override // com.oplus.aiunit.vision.gs4
    public final void c(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "matrix");
    }
}
