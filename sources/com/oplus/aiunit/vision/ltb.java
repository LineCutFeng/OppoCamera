package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoaderRequestHandler.kt */
/* loaded from: classes9.dex */
public final class ltb extends Lambda implements Function0<String> {
    final /* synthetic */ zsb<Object, Object> $loadRequest;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ltb(zsb<Object, Object> zsb) {
        super(0);
        this.$loadRequest = zsb;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[updateIndexOfKey] index of key : " + this.$loadRequest.e;
    }
}
