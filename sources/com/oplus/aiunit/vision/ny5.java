package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.jna;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: DualImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class ny5 extends Lambda implements Function0<Unit> {
    final /* synthetic */ eri $renderArgs;
    final /* synthetic */ SurfaceControlCompat $surfaceControl;
    final /* synthetic */ SurfaceControlCompat.Transaction $transaction;
    final /* synthetic */ ey5 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ny5(ey5 ey5, eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        super(0);
        this.this$0 = ey5;
        this.$renderArgs = eri;
        this.$transaction = transaction;
        this.$surfaceControl = surfaceControlCompat;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        ey5.g(this.this$0, null);
        ey5.h(this.$renderArgs, this.this$0);
        ey5 ey5 = this.this$0;
        ey5.getClass();
        qi8.b("DualImageHdrMode.invalidate", new ky5(ey5));
        ColorSpace colorSpace = (ColorSpace) this.$renderArgs.b(seb.d.a(pkd.e, "colorspace"));
        boolean z = true;
        if (Intrinsics.areEqual(colorSpace, yk4.c()) ? true : Intrinsics.areEqual(colorSpace, yk4.d())) {
            SurfaceControlCompat.Transaction transaction = this.$transaction;
            SurfaceControlCompat surfaceControlCompat = this.$surfaceControl;
            jna.M.getClass();
            transaction.setDataSpace(surfaceControlCompat, jna.a.e());
            return;
        }
        if (!Intrinsics.areEqual(colorSpace, yk4.j())) {
            z = Intrinsics.areEqual(colorSpace, yk4.k());
        }
        if (z) {
            SurfaceControlCompat.Transaction transaction2 = this.$transaction;
            SurfaceControlCompat surfaceControlCompat2 = this.$surfaceControl;
            jna.M.getClass();
            transaction2.setDataSpace(surfaceControlCompat2, jna.a.h());
        }
    }
}
