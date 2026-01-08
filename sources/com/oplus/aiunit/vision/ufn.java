package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class ufn extends Lambda implements Function0<String> {
    final /* synthetic */ ehm $focusPts;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ufn(ehm ehm) {
        super(0);
        this.$focusPts = ehm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        ehm ehm = this.$focusPts;
        return "[seekInternal] video frame provider seekTo " + ehm;
    }
}
