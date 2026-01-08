package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CapsuleTitleView.kt */
/* loaded from: classes10.dex */
public final class vz2 implements View.OnAttachStateChangeListener {
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
        view.requestLayout();
        view.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "v");
    }
}
