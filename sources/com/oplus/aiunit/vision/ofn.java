package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class ofn extends Lambda implements Function0<String> {
    public static final ofn INSTANCE = new ofn();

    public ofn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleImageAvailable] failed - no image buffers available to be acquired";
    }
}
