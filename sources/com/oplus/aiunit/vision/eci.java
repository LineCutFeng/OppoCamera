package com.oplus.aiunit.vision;

import android.view.ViewStub;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import com.oplus.gallery.basebiz.widget.FloatingTipsView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuestionnaireCustomCardLazyLoader.kt */
/* loaded from: classes10.dex */
public final class eci extends bci {
    public final int f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public eci(ViewStub viewStub, @LayoutRes int i, @IdRes int i2) {
        super(viewStub, i);
        Intrinsics.checkNotNullParameter(viewStub, "stub");
        this.f = i2;
    }

    @Override // com.oplus.aiunit.vision.bci
    public final void b() {
        this.c = (FloatingTipsView) this.e.getValue().findViewById(this.f);
    }
}
