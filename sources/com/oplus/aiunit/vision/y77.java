package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EncryptInterceptor.kt */
/* loaded from: classes11.dex */
public final class y77 extends Lambda implements Function0<String> {
    final /* synthetic */ String $json;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y77(String str) {
        super(0);
        this.$json = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decryptResponse, Decrypt Body：" + this.$json;
    }
}
