package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.oplus.gallery.frameextractor_lib.surface.SurfaceControlCapturing;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrameExtractAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class f68 extends fl implements vaa {
    public final f68 b = this;

    @Override // com.oplus.aiunit.vision.vaa
    public final Bitmap U4(SurfaceControl surfaceControl, Rect rect, int i) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        Intrinsics.checkNotNullParameter(rect, "sourceRect");
        return new SurfaceControlCapturing(surfaceControl, rect, i).capture();
    }

    @Override // com.oplus.aiunit.vision.m3a
    public final AutoCloseable n0() {
        return this.b;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
