package com.oplus.gallery.standard_lib.codec.player;

import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class b extends Lambda implements Function1<Exception, Unit> {
    final /* synthetic */ AVPlayer this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(AVPlayer aVPlayer) {
        super(1);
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
        kg8.o("AVPlayer", "<preparePlayer> cannot prepare media, media is unsupported or media is broken " + this.this$0.o() + ' ' + exc, null);
        this.this$0.z(AVController.PlaybackState.ERROR);
    }
}
