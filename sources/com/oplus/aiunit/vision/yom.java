package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Transform3DLutGenerator.kt */
/* loaded from: classes8.dex */
public final class yom extends Lambda implements Function0<String> {
    final /* synthetic */ int $totalFloatSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yom(int i) {
        super(0);
        this.$totalFloatSize = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<generateTrans3dLUT>: totalFloatSize is not multiple of 3: " + this.$totalFloatSize;
    }
}
