package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusUhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class cie extends Lambda implements Function0<String> {
    public static final cie INSTANCE = new cie();

    public cie() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeGainRegion. No gainmap decoder. Skip.";
    }
}
