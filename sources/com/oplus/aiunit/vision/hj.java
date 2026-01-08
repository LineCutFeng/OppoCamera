package com.oplus.aiunit.vision;

import android.view.Surface;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class hj extends Lambda implements Function0<Unit> {
    final /* synthetic */ Surface $surface;
    final /* synthetic */ AVPlayer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hj(AVPlayer aVPlayer, Surface surface) {
        super(0);
        this.this$0 = aVPlayer;
        this.$surface = surface;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.f.h(this.$surface);
    }
}
