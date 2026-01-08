package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetupSystem.kt */
/* loaded from: classes8.dex */
public final class t3k extends Lambda implements Function0<String> {
    public static final t3k INSTANCE = new t3k();

    public t3k() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[cacheRenderTargetRenderingBufferIfNeeded] playbackManager hasPreviewCoverBeginExporting is false, wait for next frame";
    }
}
