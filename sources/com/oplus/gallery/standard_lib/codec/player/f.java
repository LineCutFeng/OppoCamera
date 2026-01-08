package com.oplus.gallery.standard_lib.codec.player;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.LongRange;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class f extends Lambda implements Function0<Unit> {
    final /* synthetic */ LongRange $positionRange;
    final /* synthetic */ AVPlayer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(AVPlayer aVPlayer, LongRange longRange) {
        super(0);
        this.this$0 = aVPlayer;
        this.$positionRange = longRange;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        if (this.this$0.getCurrentPosition() >= this.this$0.getDuration()) {
            this.this$0.f.a(0, AVController.SeekType.NORMAL);
            kg8.e("AVPlayer", "[startPlayer] seek(0) because current position large than duration", null);
        }
        this.this$0.f.l(this.$positionRange);
        this.this$0.z(AVController.PlaybackState.STARTED);
    }
}
