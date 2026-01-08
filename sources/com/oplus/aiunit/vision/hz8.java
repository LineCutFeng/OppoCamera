package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class hz8 extends Lambda implements Function0<Float> {
    final /* synthetic */ ky8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hz8(ky8 ky8) {
        super(0);
        this.this$0 = ky8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        Function0<Float> function0 = this.this$0.C.h;
        return Float.valueOf(function0 != null ? function0.invoke().floatValue() : 100.0f);
    }
}
