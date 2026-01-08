package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireCardLazyLoader.kt */
/* loaded from: classes10.dex */
public final class cci extends r15<FloatingTipsView, Drawable> {
    public final /* synthetic */ bci d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cci(FloatingTipsView floatingTipsView, bci bci) {
        super(floatingTipsView);
        this.d = bci;
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void g(Object obj) {
        Drawable drawable = (Drawable) obj;
        Intrinsics.checkNotNullParameter(drawable, "resource");
        ((FloatingTipsView) this.b).setStartIcon(drawable);
        bci bci = this.d;
        bci.d = true;
        bci.c();
    }

    @Override // com.oplus.aiunit.vision.osl
    public final void i(Drawable drawable) {
    }
}
