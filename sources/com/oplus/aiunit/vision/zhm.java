package com.oplus.aiunit.vision;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TintTranslucentElement.kt */
/* loaded from: classes8.dex */
public class zhm extends dk5 {
    public final View f;
    public final boolean g;
    public final boolean h;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zhm(View view, wj5 wj5, boolean z, boolean z2) {
        super(wj5);
        Intrinsics.checkNotNullParameter(view, "translucentView");
        Intrinsics.checkNotNullParameter(wj5, "changer");
        this.f = view;
        this.g = z2;
        this.h = z;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final boolean c() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void d(float f) {
        float f2;
        boolean z = this.g;
        boolean z2 = this.h;
        if (z) {
            if (!z2) {
                f = 1.0f;
            }
            h(f);
            return;
        }
        if (z2) {
            f2 = ((float) 1) - f;
        } else {
            f2 = 0.0f;
        }
        h(f2);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void e(float f) {
        float f2;
        boolean z = this.g;
        boolean z2 = this.h;
        if (z) {
            if (!z2) {
                f = 1.0f;
            }
            h(f);
            return;
        }
        if (z2) {
            f2 = ((float) 1) - f;
        } else {
            f2 = 0.0f;
        }
        h(f2);
    }

    public void h(float f) {
        this.f.setAlpha(f);
    }
}
