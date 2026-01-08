package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaybackSystem.kt */
/* loaded from: classes8.dex */
public final class ddh extends Lambda implements Function0<String> {
    public static final ddh INSTANCE = new ddh();

    public ddh() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[collectFrameProviderAndPlayback] asset is null, is it a unknown media type? ";
    }
}
