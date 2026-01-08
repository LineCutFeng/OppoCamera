package com.oplus.aiunit.vision;

import androidx.graphics.surface.SurfaceControlCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SdrMode.kt */
/* loaded from: classes10.dex */
public final class ihj implements jna {
    @Override // com.oplus.aiunit.vision.jna
    public final boolean a(eri eri) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        return true;
    }

    @Override // com.oplus.aiunit.vision.jna
    public final void c(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("SdrMode.unrender", new hhj(eri, transaction, surfaceControlCompat));
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void e(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        Intrinsics.checkNotNullParameter(eri, "renderArgs");
        Intrinsics.checkNotNullParameter(surfaceControlCompat, "surfaceControl");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        qi8.b("SdrMode.render", new ghj(eri, transaction, surfaceControlCompat));
    }

    public final String toString() {
        return "SdrMode";
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void b() {
    }

    @Override // com.oplus.aiunit.vision.tba
    public final void f() {
    }

    @Override // com.oplus.aiunit.vision.jna
    public final void d(boolean z) {
    }
}
