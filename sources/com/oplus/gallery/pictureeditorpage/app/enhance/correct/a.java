package com.oplus.gallery.pictureeditorpage.app.enhance.correct;

import android.animation.ObjectAnimator;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.pe6;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.app.enhance.correct.CorrectView;

/* compiled from: EditorEnhanceTextCorrectUIController.java */
/* loaded from: classes10.dex */
public final class a extends pe6 implements CorrectView.a {
    public CorrectView A;
    public ObjectAnimator B;

    @Override // com.oplus.aiunit.vision.pe6
    public final void D(boolean z) {
        CorrectView correctView = this.A;
        if (correctView != null) {
            correctView.invalidate();
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void G() {
        ObjectAnimator objectAnimator = this.B;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.B.cancel();
        }
        i0(this.A, false);
        super.G();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int Q() {
        return R$string.picture3d_enhance_text_correct;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final int U(@NonNull AppUiResponder.b bVar) {
        return 0;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.gallery.pictureeditorpage.app.enhance.correct.CorrectView.a
    public final void g(boolean z) {
        this.k.c(z);
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void l0() {
        this.A.A();
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
    }
}
