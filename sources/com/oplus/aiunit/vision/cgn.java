package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.jna;
import com.oplus.aiunit.vision.px6;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.EdrFlags;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoHdrMode.kt */
/* loaded from: classes10.dex */
public final class cgn extends Lambda implements Function0<Unit> {
    final /* synthetic */ eri $renderArgs;
    final /* synthetic */ SurfaceControlCompat $surfaceControl;
    final /* synthetic */ SurfaceControlCompat.Transaction $transaction;
    final /* synthetic */ bgn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cgn(bgn bgn, SurfaceControlCompat surfaceControlCompat, SurfaceControlCompat.Transaction transaction, eri eri) {
        super(0);
        this.this$0 = bgn;
        this.$surfaceControl = surfaceControlCompat;
        this.$transaction = transaction;
        this.$renderArgs = eri;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        boolean z = true;
        if (!this.this$0.c) {
            rx6.a(gkl.a(this.$surfaceControl), gkl.b(this.$transaction), EdrFlags.ENABLE_HDR_EDR_ANIMATED.getFlags(), px6.c.f8729a);
            this.this$0.c = true;
        }
        eri eri = this.$renderArgs;
        seb.a aVar = seb.d;
        pkd pkd = pkd.e;
        Float f = (Float) eri.b(aVar.a(pkd, "deviceHdrSdrRatio"));
        if (f != null) {
            f.floatValue();
        }
        ColorSpace colorSpace = (ColorSpace) this.$renderArgs.b(aVar.a(pkd, "colorspace"));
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
            if (Intrinsics.areEqual(colorSpace, yk4.f()) ? true : Intrinsics.areEqual(colorSpace, yk4.g())) {
                SurfaceControlCompat.Transaction transaction4 = this.$transaction;
                SurfaceControlCompat surfaceControlCompat4 = this.$surfaceControl;
                jna.M.getClass();
                transaction4.setDataSpace(surfaceControlCompat4, jna.a.d());
            } else {
                if (!Intrinsics.areEqual(colorSpace, yk4.h())) {
                    z = Intrinsics.areEqual(colorSpace, yk4.i());
                }
                if (z) {
                    SurfaceControlCompat.Transaction transaction5 = this.$transaction;
                    SurfaceControlCompat surfaceControlCompat5 = this.$surfaceControl;
                    jna.M.getClass();
                    transaction5.setDataSpace(surfaceControlCompat5, jna.a.g());
                }
            }
        }
        if (h01.c()) {
            Float f2 = (Float) this.$renderArgs.b(aVar.a(pkd, "deviceHdrSdrRatio"));
            this.$transaction.setExtendedRangeBrightness(this.$surfaceControl, f2 != null ? f2.floatValue() : 1.0f, 4.9261084f);
        }
    }
}
