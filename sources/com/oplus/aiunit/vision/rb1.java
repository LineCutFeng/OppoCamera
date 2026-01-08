package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class rb1 extends Lambda implements Function0<String> {
    public static final rb1 INSTANCE = new rb1();

    public rb1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[MediaCodec.LinearBlock.safeMap] failed - the buffer may have been recycled or not returned from decoder?";
    }
}
