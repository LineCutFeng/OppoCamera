package com.oplus.gallery.standard_lib.codec.player;

import com.oplus.aiunit.vision.kg8;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class e extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $leftVolume;
    final /* synthetic */ float $rightVolume;
    final /* synthetic */ AVPlayer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(AVPlayer aVPlayer, float f, float f2) {
        super(0);
        this.this$0 = aVPlayer;
        this.$leftVolume = f;
        this.$rightVolume = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kg8.e("AVPlayer", "<setVolume> set as " + this.this$0.p().g + ", leftVolume = " + this.$leftVolume + " rightVolume = " + this.$rightVolume + ", debugInfo = " + this.this$0.o() + ' ', null);
        this.this$0.f.n(this.$leftVolume, this.$rightVolume);
        AVPlayer aVPlayer = this.this$0;
        aVPlayer.e(aVPlayer.f, -16777209, -1, "null");
    }
}
