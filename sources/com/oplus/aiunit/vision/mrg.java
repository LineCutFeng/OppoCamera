package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class mrg extends Lambda implements Function0<String> {
    public static final mrg INSTANCE = new mrg();

    public mrg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[checkVideoPlaySmoothly] playbackInfo size or videoFps is wrong or NaN, return!";
    }
}
