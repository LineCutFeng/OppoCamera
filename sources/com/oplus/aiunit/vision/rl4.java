package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import androidx.graphics.surface.SurfaceControlCompat;
import com.oplus.aiunit.vision.jna;
import com.oplus.aiunit.vision.seb;
import com.oplus.gallery.addon.graphics.UltraHdrInfo;
import com.oplus.gallery.standard_lib.codec.drawable.IHdrMetadataPack;
import com.oplus.gallery.standard_lib.codec.drawable.UHdrMetadataPack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CombineImageHdrMode.kt */
/* loaded from: classes10.dex */
public final class rl4 extends Lambda implements Function0<Unit> {
    final /* synthetic */ eri $renderArgs;
    final /* synthetic */ SurfaceControlCompat $surfaceControl;
    final /* synthetic */ SurfaceControlCompat.Transaction $transaction;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rl4(eri eri, SurfaceControlCompat.Transaction transaction, SurfaceControlCompat surfaceControlCompat) {
        super(0);
        this.$renderArgs = eri;
        this.$transaction = transaction;
        this.$surfaceControl = surfaceControlCompat;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        UltraHdrInfo metadata;
        eri eri = this.$renderArgs;
        seb.a aVar = seb.d;
        pkd pkd = pkd.e;
        Float f = (Float) eri.b(aVar.a(pkd, "deviceHdrSdrRatio"));
        if (f != null) {
            f.floatValue();
        }
        cba cba = (cba) this.$renderArgs.b(aVar.a(pkd, "gainmapTexture"));
        UHdrMetadataPack uHdrMetadataPack = null;
        IHdrMetadataPack x = cba != null ? cba.x() : null;
        if (x instanceof UHdrMetadataPack) {
            uHdrMetadataPack = (UHdrMetadataPack) x;
        }
        float f2 = 1.0f;
        float min = Math.min((uHdrMetadataPack == null || (metadata = uHdrMetadataPack.getMetadata()) == null) ? 1.0f : metadata.getDisplayRatioHdr(), 4.9261084f);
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
            boolean z = true;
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
                } else if (Intrinsics.areEqual(colorSpace, (ColorSpace) yk4.f12585a.getValue())) {
                    SurfaceControlCompat.Transaction transaction6 = this.$transaction;
                    SurfaceControlCompat surfaceControlCompat6 = this.$surfaceControl;
                    jna.M.getClass();
                    transaction6.setDataSpace(surfaceControlCompat6, jna.a.a());
                }
            }
        }
        if (h01.c()) {
            Float f3 = (Float) this.$renderArgs.b(aVar.a(pkd, "deviceHdrSdrRatio"));
            if (f3 != null) {
                f2 = f3.floatValue();
            }
            this.$transaction.setExtendedRangeBrightness(this.$surfaceControl, Math.min(f2, min), min);
        }
    }
}
