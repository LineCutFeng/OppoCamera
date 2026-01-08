package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class qb1 extends Lambda implements Function0<String> {
    public static final qb1 INSTANCE = new qb1();

    public qb1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[releaseOutputBufferSilently] Failed to release output buffer - the audio decoder may have been released?";
    }
}
