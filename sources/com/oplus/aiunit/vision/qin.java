package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoTextureFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class qin extends Lambda implements Function0<String> {
    public static final qin INSTANCE = new qin();

    public qin() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFrame] can't get frame from delegate, return null.";
    }
}
