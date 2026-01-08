package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: OplusUhdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class die extends Lambda implements Function0<String> {
    public static final die INSTANCE = new die();

    public die() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeGainRegion. No gainmap metadata. Skip.";
    }
}
