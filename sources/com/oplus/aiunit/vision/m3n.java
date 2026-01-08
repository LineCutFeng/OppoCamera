package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class m3n extends Lambda implements Function0<String> {
    public static final m3n INSTANCE = new m3n();

    public m3n() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "generateGainDecoderIfNeed. Already destroyed after decoder generated. skip!";
    }
}
