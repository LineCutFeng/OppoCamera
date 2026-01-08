package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AudioFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class wb1 extends Lambda implements Function0<String> {
    public static final wb1 INSTANCE = new wb1();

    public wb1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryFeedInputBuffer] no available input buffer in the FrameProvider";
    }
}
