package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.jna;
import com.oplus.aiunit.vision.seb;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SdrMode.kt */
/* loaded from: classes10.dex */
public final class hhj extends Lambda implements Function0<Unit> {
    final /* synthetic */ eri $renderArgs;
    final /* synthetic */ SurfaceControlCompat $surfaceControl;
    final /* synthetic */ SurfaceControlCompat.Transaction $transaction;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hhj(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        super(0);
        this.$renderArgs = eri;
        this.$transaction = transaction;
        this.$surfaceControl = surfaceControlCompat;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        eri eri = this.$renderArgs;
        seb.a aVar = seb.d;
        pkd pkd = pkd.e;
        ColorSpace colorSpace = (ColorSpace) eri.b(aVar.a(pkd, "colorspace"));
        if (Intrinsics.areEqual(colorSpace, yk4.a())) {
            SurfaceControlCompat.Transaction transaction = this.$transaction;
            SurfaceControlCompat surfaceControlCompat = this.$surfaceControl;
            jna.M.getClass();
            transaction.setDataSpace(surfaceControlCompat, jna.a.b());
        } else if (Intrinsics.areEqual(colorSpace, yk4.b())) {
            SurfaceControlCompat.Transaction transaction2 = this.$transaction;
            SurfaceControlCompat surfaceControlCompat2 = this.$surfaceControl;
            jna.M.getClass();
            transaction2.setDataSpace(surfaceControlCompat2, jna.a.c());
        } else if (Intrinsics.areEqual(colorSpace, yk4.e())) {
            SurfaceControlCompat.Transaction transaction3 = this.$transaction;
            SurfaceControlCompat surfaceControlCompat3 = this.$surfaceControl;
            jna.M.getClass();
            transaction3.setDataSpace(surfaceControlCompat3, jna.a.f());
        } else {
            boolean z = true;
            if (Intrinsics.areEqual(colorSpace, yk4.c()) ? true : Intrinsics.areEqual(colorSpace, yk4.d()) ? true : Intrinsics.areEqual(colorSpace, yk4.f()) ? true : Intrinsics.areEqual(colorSpace, yk4.g())) {
                SurfaceControlCompat.Transaction transaction4 = this.$transaction;
                SurfaceControlCompat surfaceControlCompat4 = this.$surfaceControl;
                jna.M.getClass();
                transaction4.setDataSpace(surfaceControlCompat4, jna.a.e());
            } else {
                if (!(Intrinsics.areEqual(colorSpace, yk4.j()) ? true : Intrinsics.areEqual(colorSpace, yk4.k()) ? true : Intrinsics.areEqual(colorSpace, yk4.h()))) {
                    z = Intrinsics.areEqual(colorSpace, yk4.i());
                }
                if (z) {
                    SurfaceControlCompat.Transaction transaction5 = this.$transaction;
                    SurfaceControlCompat surfaceControlCompat5 = this.$surfaceControl;
                    jna.M.getClass();
                    transaction5.setDataSpace(surfaceControlCompat5, jna.a.h());
                } else if (Intrinsics.areEqual(colorSpace, (ColorSpace) yk4.f12585a.getValue())) {
                    SurfaceControlCompat.Transaction transaction6 = this.$transaction;
                    SurfaceControlCompat surfaceControlCompat6 = this.$surfaceControl;
                    jna.M.getClass();
                    transaction6.setDataSpace(surfaceControlCompat6, jna.a.a());
                }
            }
        }
        if (h01.c()) {
            Float f = (Float) this.$renderArgs.b(aVar.a(pkd, "deviceHdrSdrRatio"));
            this.$transaction.setExtendedRangeBrightness(this.$surfaceControl, f != null ? f.floatValue() : 1.0f, 1.0f);
        }
    }
}
