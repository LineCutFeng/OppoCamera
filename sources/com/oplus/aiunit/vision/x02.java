package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BeautyVM.kt */
/* loaded from: classes10.dex */
public final class x02 extends Lambda implements Function0<String> {
    final /* synthetic */ int $value;
    final /* synthetic */ q02 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x02(q02 q02, int i) {
        super(0);
        this.this$0 = q02;
        this.$value = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "notifyChangeValue: lastValue = " + this.this$0.i + ", value = " + this.$value;
    }
}
