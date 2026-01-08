package com.oplus.gallery.standard_lib.codec.player;

import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class c extends Lambda implements Function0<Unit> {
    final /* synthetic */ long $position;
    final /* synthetic */ AVPlayer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(AVPlayer aVPlayer, long j) {
        super(0);
        this.this$0 = aVPlayer;
        this.$position = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.f.k(this.$position);
        AVPlayer aVPlayer = this.this$0;
        aVPlayer.m = false;
        aVPlayer.z(AVController.PlaybackState.PREPARING);
    }
}
