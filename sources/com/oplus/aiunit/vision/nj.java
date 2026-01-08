package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class nj extends Lambda implements Function1<Exception, Unit> {
    final /* synthetic */ float $leftVolume;
    final /* synthetic */ float $rightVolume;
    final /* synthetic */ AVPlayer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nj(float f, float f2, AVPlayer aVPlayer) {
        super(1);
        this.$leftVolume = f;
        this.$rightVolume = f2;
        this.this$0 = aVPlayer;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
        invoke(exc);
        return Unit.INSTANCE;
    }

    public final void invoke(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "it");
        kg8.o("AVPlayer", "<setVolume> leftVolume = " + this.$leftVolume + " rightVolume = " + this.$rightVolume + " , debugInfo = " + this.this$0.o() + " ," + exc, null);
    }
}
