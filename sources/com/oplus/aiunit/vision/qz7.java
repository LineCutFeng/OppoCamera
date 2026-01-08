package com.oplus.aiunit.vision;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterPanelTintExpandElement.kt */
/* loaded from: classes8.dex */
public final class qz7 extends dk5 {
    public final Context f;
    public final fma g;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qz7(Context context, fma fma, gnb gnb) {
        super(gnb);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fma, "sidePaneAccessor");
        Intrinsics.checkNotNullParameter(gnb, "changer");
        this.f = context;
        this.g = fma;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final boolean c() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void d(float f) {
        hma.d(this.g, this.f, false);
    }

    @Override // com.oplus.aiunit.vision.dk5
    public final void e(float f) {
        if (f >= 1.0f) {
            hma.d(this.g, this.f, true);
        }
    }
}
