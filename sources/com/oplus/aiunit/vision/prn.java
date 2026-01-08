package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkFileOperator.kt */
/* loaded from: classes9.dex */
public final class prn extends Lambda implements Function0<String> {
    final /* synthetic */ rpn $watermarkDevice;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public prn(rpn rpn) {
        super(0);
        this.$watermarkDevice = rpn;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[getDevice] The watermark data has been corrupted,so initialize it. Disordered device name is " + this.$watermarkDevice.b;
    }
}
