package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ImageEncoderImpl.kt */
/* loaded from: classes8.dex */
public final class osa extends Lambda implements Function0<String> {
    public static final osa INSTANCE = new osa();

    public osa() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[compressBitmap] isGainmapSupported true";
    }
}
