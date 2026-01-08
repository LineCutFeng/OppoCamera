package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackBaseUIController.kt */
/* loaded from: classes9.dex */
public final class pbh extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isPlaying;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pbh(boolean z) {
        super(0);
        this.$isPlaying = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updatePlayingStatus] isPlaying=" + this.$isPlaying;
    }
}
