package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class sfn extends Lambda implements Function0<String> {
    public static final sfn INSTANCE = new sfn();

    public sfn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onDrainOutputBuffer] peek head pts is null";
    }
}
