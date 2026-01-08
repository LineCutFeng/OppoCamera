package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HdrVideoOliveSelfTransformGLProcessor.kt */
/* loaded from: classes8.dex */
public final class zt9 extends Lambda implements Function0<String> {
    final /* synthetic */ int $ccmDataSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zt9(int i) {
        super(0);
        this.$ccmDataSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return cic.a(new StringBuilder("<getValidCcmData>, ccmDataSize="), this.$ccmDataSize, " is not 9,  use default ccmData.");
    }
}
