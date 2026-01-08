package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageTextureFrameProviderImpl.kt */
/* loaded from: classes8.dex */
public final class iya extends Lambda implements Function0<String> {
    public static final iya INSTANCE = new iya();

    public iya() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getFrame] bind target thread failed.";
    }
}
