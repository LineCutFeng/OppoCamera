package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxFboWorkerImpl.kt */
/* loaded from: classes8.dex */
public final class mi9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $attachmentHandle;
    final /* synthetic */ yk9 $writable;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mi9(yk9 yk9, int i) {
        super(0);
        this.$writable = yk9;
        this.$attachmentHandle = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        yk9 yk9 = this.$writable;
        int i = this.$attachmentHandle;
        return "[updateFramebufferAttachment] " + yk9 + " not supported on " + i + ", Only support " + vyl.class + "/" + bs7.class + " now!";
    }
}
