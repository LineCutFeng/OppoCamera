package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: DefaultDynamicRangeTransformDataProvider.kt */
/* loaded from: classes8.dex */
public final class aa5 extends Lambda implements Function0<String> {
    public static final aa5 INSTANCE = new aa5();

    public aa5() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getHdrTransformData] failed to load hdrDefaultGamma from collage/hdr_default.gamma, check error";
    }
}
