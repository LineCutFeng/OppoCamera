package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BlockData.kt */
/* loaded from: classes8.dex */
public final class t62 extends Lambda implements Function0<int[]> {
    final /* synthetic */ x62 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t62(x62 x62) {
        super(0);
        this.this$0 = x62;
    }

    @Override // kotlin.jvm.functions.Function0
    public final int[] invoke() {
        int i = this.this$0.f11988a.u;
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        return iArr;
    }
}
