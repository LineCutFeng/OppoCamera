package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapQualityEnhanceProcessorImpl.kt */
/* loaded from: classes10.dex */
public final class b52 extends Lambda implements Function0<String> {
    public static final b52 INSTANCE = new b52();

    public b52() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[prepareEnhancerProcessor] capture in master mode, can not exec quality enhance";
    }
}
