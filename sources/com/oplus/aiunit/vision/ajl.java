package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.widget.SuperTextSelectionLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextOverlay.kt */
/* loaded from: classes9.dex */
public final class ajl implements kxg {

    /* renamed from: a  reason: collision with root package name */
    public final View f1959a;

    public ajl(SuperTextSelectionLayout superTextSelectionLayout) {
        Intrinsics.checkNotNullParameter(superTextSelectionLayout, "containerView");
        this.f1959a = superTextSelectionLayout;
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void c(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.f1959a;
        view.setVisibility(0);
        viewGroup.addView(view, -1, -1);
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void d(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        viewGroup.removeView(this.f1959a);
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void e(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "slotTransform");
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void b() {
    }
}
