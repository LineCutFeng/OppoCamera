package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class ifn extends Lambda implements Function0<String> {
    public static final ifn INSTANCE = new ifn();

    public ifn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[enqueueEos] EOS has been feed to codec.";
    }
}
