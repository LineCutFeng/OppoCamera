package com.oplus.aiunit.vision;

import android.view.SurfaceControl;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DolbyBrightenSession.kt */
/* loaded from: classes9.dex */
public final class pq5 extends xe2 {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pq5(IScreen.BrightenScene brightenScene, af2 af2) {
        super(brightenScene, af2);
        Intrinsics.checkNotNullParameter(brightenScene, "scene");
        Intrinsics.checkNotNullParameter(af2, "executor");
    }

    @Override // com.oplus.aiunit.vision.xe2, com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession
    public final void Y6(SurfaceControl surfaceControl, v4a v4a) {
        Intrinsics.checkNotNullParameter(surfaceControl, "surfaceControl");
        this.e = 0;
        super.Y6(surfaceControl, v4a);
    }
}
