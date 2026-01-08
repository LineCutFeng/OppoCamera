package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxEnvironmentImpl.kt */
/* loaded from: classes8.dex */
public final class oh9 extends Lambda implements Function0<String> {
    final /* synthetic */ Thread $currentRenderThread;
    final /* synthetic */ Thread $currentThread;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oh9(Thread thread, Thread thread2) {
        super(0);
        this.$currentRenderThread = thread;
        this.$currentThread = thread2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        long id = this.$currentRenderThread.getId();
        return tmc.a(gq.a("[bindRenderThread] Be careful! You are switching EGL environment from thread(", id, " to thread("), this.$currentThread.getId(), ")), is this your actual intention?");
    }
}
