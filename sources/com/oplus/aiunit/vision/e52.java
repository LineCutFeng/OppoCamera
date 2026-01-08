package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BitmapQualityEnhanceProcessorImpl.kt */
/* loaded from: classes10.dex */
public final class e52 extends Lambda implements Function0<String> {
    public static final e52 INSTANCE = new e52();

    public e52() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<prepareEnhancerProcessor> isHdrVideoOlive=true, but not support RGBA_1010102, use UpScale.";
    }
}
