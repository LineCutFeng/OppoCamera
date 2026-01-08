package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShutdownSystem.kt */
/* loaded from: classes8.dex */
public final class blk extends Lambda implements Function0<String> {
    public static final blk INSTANCE = new blk();

    public blk() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[destroyRenderTargets] no taskManager to provide destroying RenderTargets task";
    }
}
