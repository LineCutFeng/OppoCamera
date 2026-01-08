package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsAudioTrack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveEditorImpl.kt */
/* loaded from: classes10.dex */
public final class ozd extends Lambda implements Function0<String> {
    final /* synthetic */ int $audioTrackIndex;
    final /* synthetic */ NvsAudioTrack $nvsTrack;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ozd(int i, NvsAudioTrack nvsAudioTrack) {
        super(0);
        this.$audioTrackIndex = i;
        this.$nvsTrack = nvsAudioTrack;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dumpTimeline, audioTrackIndex=" + this.$audioTrackIndex + ", " + this.$nvsTrack.getDuration();
    }
}
