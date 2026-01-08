package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: HealthClassifyClientApi.kt */
/* loaded from: classes9.dex */
public final class mv9 extends Lambda implements Function0<String> {
    final /* synthetic */ Integer $result;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mv9(Integer num) {
        super(0);
        this.$result = num;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[processOcrContent]: " + this.$result;
    }
}
