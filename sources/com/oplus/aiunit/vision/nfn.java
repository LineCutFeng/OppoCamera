package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class nfn extends Lambda implements Function0<String> {
    public static final nfn INSTANCE = new nfn();

    public nfn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleImageAvailable] failed - is there too many images are currently acquired?";
    }
}
