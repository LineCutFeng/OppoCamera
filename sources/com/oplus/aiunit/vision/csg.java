package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class csg extends Lambda implements Function0<String> {
    final /* synthetic */ long $pendingPosition;
    final /* synthetic */ qch $playbackInfo;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public csg(long j, qch qch) {
        super(0);
        this.$pendingPosition = j;
        this.$playbackInfo = qch;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[seekToPendingPositionIfNeeded] pendingPosition out of duration: pendingPosition=" + this.$pendingPosition + ", playbackInfo=" + this.$playbackInfo;
    }
}
