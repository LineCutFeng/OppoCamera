package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PresentationPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class oqh extends Lambda implements Function0<String> {
    final /* synthetic */ long $pendingPosition;
    final /* synthetic */ rch $playbackInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oqh(long j, rch rch) {
        super(0);
        this.$pendingPosition = j;
        this.$playbackInfo = rch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[seekToPendingPositionIfNeeded] pendingPosition out of duration: pendingPosition=" + this.$pendingPosition + ", playbackInfo=" + this.$playbackInfo;
    }
}
