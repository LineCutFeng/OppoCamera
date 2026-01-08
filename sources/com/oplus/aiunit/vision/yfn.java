package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class yfn extends Lambda implements Function0<String> {
    public static final yfn INSTANCE = new yfn();

    public yfn() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[tryFeedInputBuffer] no available input buffer in the FrameProvider";
    }
}
