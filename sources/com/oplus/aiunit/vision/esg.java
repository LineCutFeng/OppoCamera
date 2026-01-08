package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPlaybackViewModel.kt */
/* loaded from: classes8.dex */
public final class esg extends Lambda implements Function0<String> {
    public static final esg INSTANCE = new esg();

    public esg() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[shouldReloadFocusVideoResource] focus is not dolby video, should ignore.";
    }
}
