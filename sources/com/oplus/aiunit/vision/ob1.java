package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class ob1 extends Lambda implements Function0<String> {
    public static final ob1 INSTANCE = new ob1();

    public ob1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[resampleAudioData], No available output buffers to process";
    }
}
