package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: Transform3DLutGenerator.kt */
/* loaded from: classes8.dex */
public final class zom extends Lambda implements Function0<String> {
    final /* synthetic */ int $groupCount;
    final /* synthetic */ int $totalFloatSize;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zom(int i, int i2) {
        super(0);
        this.$totalFloatSize = i;
        this.$groupCount = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<generateTrans3dLUT>: success, totalFloatSize=" + this.$totalFloatSize + ", groupCount=" + this.$groupCount;
    }
}
