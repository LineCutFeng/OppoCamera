package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioMixSystem.kt */
/* loaded from: classes8.dex */
public final class lc1 extends Lambda implements Function0<tch> {
    final /* synthetic */ gc1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lc1(gc1 gc1) {
        super(0);
        this.this$0 = gc1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final tch invoke() {
        wol wol = this.this$0.d().d().get("playback");
        Intrinsics.checkNotNull(wol, "null cannot be cast to non-null type com.oplus.gallery.cobox.systemdependencies.playback.PlaybackManager");
        return (tch) wol;
    }
}
