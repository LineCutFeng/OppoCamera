package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class lrg extends Lambda implements Function0<String> {
    final /* synthetic */ boolean $shouldAutoPlay;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lrg(boolean z) {
        super(0);
        this.$shouldAutoPlay = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[autoPlayConfigChanged] shouldAutoPlay=" + this.$shouldAutoPlay;
    }
}
