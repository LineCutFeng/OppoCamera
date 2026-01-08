package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsVideoTrack;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveEditorImpl.kt */
/* loaded from: classes10.dex */
public final class mzd extends Lambda implements Function0<String> {
    final /* synthetic */ NvsVideoTrack $nvsTrack;
    final /* synthetic */ int $videoTrackIndex;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mzd(int i, NvsVideoTrack nvsVideoTrack) {
        super(0);
        this.$videoTrackIndex = i;
        this.$nvsTrack = nvsVideoTrack;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "dumpTimeline, videoTrackIndex=" + this.$videoTrackIndex + ", " + this.$nvsTrack.getDuration();
    }
}
