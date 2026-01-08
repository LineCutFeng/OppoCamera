package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.jna;
import com.oplus.aiunit.vision.seb;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DualImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class ly5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ eri $renderArgs;
    final /* synthetic */ SurfaceControlCompat $surfaceControl;
    final /* synthetic */ SurfaceControlCompat.Transaction $transaction;
    final /* synthetic */ ey5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ly5(ey5 ey5, SurfaceControlCompat surfaceControlCompat, eri eri, SurfaceControlCompat.Transaction transaction) {
        super(0);
        this.this$0 = ey5;
        this.$surfaceControl = surfaceControlCompat;
        this.$renderArgs = eri;
        this.$transaction = transaction;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (!Intrinsics.areEqual(this.this$0.h, this.$surfaceControl) || this.this$0.g == null) {
            this.this$0.f();
            ey5 ey5 = this.this$0;
            SurfaceControlCompat surfaceControlCompat = this.$surfaceControl;
            ey5.h = surfaceControlCompat;
            qi8.b("DualImageHdrMode.createBrightenSession", new hy5(ey5, gkl.a(surfaceControlCompat)));
        }
        eri eri = this.$renderArgs;
        seb.a aVar = seb.d;
        pkd pkd = pkd.e;
        ey5.g(this.this$0, (rba) eri.b(aVar.a(pkd, "hdrDrawable")));
        ey5.h(this.$renderArgs, this.this$0);
        ey5 ey52 = this.this$0;
        ey52.getClass();
        qi8.b("DualImageHdrMode.invalidate", new ky5(ey52));
        ColorSpace colorSpace = (ColorSpace) this.$renderArgs.b(aVar.a(pkd, "colorspace"));
        boolean z = true;
        if (Intrinsics.areEqual(colorSpace, yk4.c()) ? true : Intrinsics.areEqual(colorSpace, yk4.d())) {
            SurfaceControlCompat.Transaction transaction = this.$transaction;
            SurfaceControlCompat surfaceControlCompat2 = this.$surfaceControl;
            jna.M.getClass();
            transaction.setDataSpace(surfaceControlCompat2, jna.a.e());
            return;
        }
        if (!Intrinsics.areEqual(colorSpace, yk4.j())) {
            z = Intrinsics.areEqual(colorSpace, yk4.k());
        }
        if (z) {
            SurfaceControlCompat.Transaction transaction2 = this.$transaction;
            SurfaceControlCompat surfaceControlCompat3 = this.$surfaceControl;
            jna.M.getClass();
            transaction2.setDataSpace(surfaceControlCompat3, jna.a.h());
        }
    }
}
