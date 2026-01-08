package com.oplus.aiunit.vision;

import android.hardware.HardwareBuffer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GxFrameBuffer.kt */
/* loaded from: classes8.dex */
public final class qi9 extends Lambda implements Function0<String> {
    final /* synthetic */ HardwareBuffer $buffer;
    final /* synthetic */ oi9 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qi9(HardwareBuffer hardwareBuffer, oi9 oi9) {
        super(0);
        this.$buffer = hardwareBuffer;
        this.this$0 = oi9;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        HardwareBuffer hardwareBuffer = this.$buffer;
        HardwareBuffer hardwareBuffer2 = this.this$0.c.f8068a;
        return "[rebind] buffer not matched, desired=" + hardwareBuffer + ", current=" + hardwareBuffer2 + ", check coding!";
    }
}
