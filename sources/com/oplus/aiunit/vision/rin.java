package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTextureFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class rin extends Lambda implements Function0<String> {
    public static final rin INSTANCE = new rin();

    public rin() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFrame] can't get frame.content, return null";
    }
}
