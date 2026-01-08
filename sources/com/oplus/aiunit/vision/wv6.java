package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class wv6 extends Lambda implements Function0<String> {
    final /* synthetic */ long $waitDuration;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public wv6(long j) {
        super(0);
        this.$waitDuration = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return tmc.a(new StringBuilder("[recoverTimeline] VideoFrameCallback收到回调，等待时长: "), this.$waitDuration, "ms");
    }
}
