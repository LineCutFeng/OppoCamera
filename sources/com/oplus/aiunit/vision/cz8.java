package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: GestureScrollerAnimControl.kt */
/* loaded from: classes10.dex */
public final class cz8 extends Lambda implements Function0<Float> {
    final /* synthetic */ ky8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cz8(ky8 ky8) {
        super(0);
        this.this$0 = ky8;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Float invoke() {
        ky8 ky8 = this.this$0;
        Function0<Float> function0 = ky8.C.d;
        return Float.valueOf(function0 != null ? function0.invoke().floatValue() : ky8.r() * 2.5f);
    }
}
