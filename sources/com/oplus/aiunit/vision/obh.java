package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackBaseUIController.kt */
/* loaded from: classes9.dex */
public final class obh extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $isMuted;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public obh(boolean z) {
        super(0);
        this.$isMuted = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateMutingStatus] isMuted=" + this.$isMuted;
    }
}
