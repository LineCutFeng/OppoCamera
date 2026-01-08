package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class qfn extends Lambda implements Function0<String> {
    public static final qfn INSTANCE = new qfn();

    public qfn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onDrainOutputBuffer] no available output buffer in the FrameProvider";
    }
}
