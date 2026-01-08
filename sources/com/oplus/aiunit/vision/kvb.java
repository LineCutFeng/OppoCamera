package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LocalHdrBitmapRegionDecoder.kt */
/* loaded from: classes9.dex */
public final class kvb extends Lambda implements Function0<String> {
    public static final kvb INSTANCE = new kvb();

    public kvb() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decodeGainRegion. No gainmap decoder. Skip.";
    }
}
