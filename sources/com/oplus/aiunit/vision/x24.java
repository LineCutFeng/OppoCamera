package com.oplus.aiunit.vision;

import com.oplus.gallery.cobox.components.PlaybackState;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CoBoxPlaybackManager.kt */
/* loaded from: classes8.dex */
public final class x24 extends Lambda implements Function0<String> {
    final /* synthetic */ gch $playbackCtrl;
    final /* synthetic */ w24 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x24(w24 w24, gch gch) {
        super(0);
        this.this$0 = w24;
        this.$playbackCtrl = gch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        PlaybackState playbackState = this.this$0.d;
        PlaybackState playbackState2 = this.$playbackCtrl.c;
        return "[checkPlaybackStatus] " + playbackState + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + playbackState2;
    }
}
