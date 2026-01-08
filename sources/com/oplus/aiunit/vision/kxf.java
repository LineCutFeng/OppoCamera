package com.oplus.aiunit.vision;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.cutoutEffect.VFXTextureView;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoLnSOverlay.kt */
/* loaded from: classes9.dex */
public final class kxf implements kxg {

    /* renamed from: a  reason: collision with root package name */
    public final View f6512a;

    public kxf(VFXTextureView vFXTextureView) {
        Intrinsics.checkNotNullParameter(vFXTextureView, "containerView");
        this.f6512a = vFXTextureView;
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void c(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        View view = this.f6512a;
        view.setVisibility(0);
        viewGroup.addView(view, -1, -1);
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void d(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        viewGroup.removeView(this.f6512a);
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void e(Matrix matrix) {
        Intrinsics.checkNotNullParameter(matrix, "slotTransform");
    }

    @Override // com.oplus.aiunit.vision.kxg
    public final void b() {
    }
}
