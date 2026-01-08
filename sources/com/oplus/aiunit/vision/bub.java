package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadingStage.kt */
/* loaded from: classes9.dex */
public final class bub extends Lambda implements Function0<String> {
    final /* synthetic */ zsb<Object, Object> $loadRequest;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bub(zsb<Object, Object> zsb) {
        super(0);
        this.$loadRequest = zsb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[process] skip load data , cause loading range is empty , request : " + this.$loadRequest.a();
    }
}
