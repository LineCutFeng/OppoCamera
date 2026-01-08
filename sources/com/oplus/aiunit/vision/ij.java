package com.oplus.aiunit.vision;

import android.view.SurfaceView;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class ij extends Lambda implements Function0<Unit> {
    final /* synthetic */ SurfaceView $surfaceView;
    final /* synthetic */ AVPlayer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ij(AVPlayer aVPlayer, SurfaceView surfaceView) {
        super(0);
        this.this$0 = aVPlayer;
        this.$surfaceView = surfaceView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.f.d(this.$surfaceView);
    }
}
