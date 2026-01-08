package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class lfn extends Lambda implements Function0<String> {
    final /* synthetic */ ehm $timeout;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lfn(ehm ehm) {
        super(0);
        this.$timeout = ehm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ehm ehm = this.$timeout;
        return "[getFrame] failed to get frame for timeout=" + ehm + ".";
    }
}
