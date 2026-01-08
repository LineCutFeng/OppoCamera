package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTextureFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class tin extends Lambda implements Function0<String> {
    public static final tin INSTANCE = new tin();

    public tin() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFrame] Failed to get texture from pool";
    }
}
