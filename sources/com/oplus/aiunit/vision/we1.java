package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AutoAdjustmentProxyImpl.kt */
/* loaded from: classes10.dex */
public final class we1 extends Lambda implements Function0<String> {
    final /* synthetic */ String $key;
    final /* synthetic */ Object $value;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public we1(String str, Object obj) {
        super(0);
        this.$key = str;
        this.$value = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "requestAutoAdjustmentResult, step2, value observer key : " + this.$key + ", value = " + this.$value;
    }
}
