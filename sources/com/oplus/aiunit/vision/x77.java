package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;

/* compiled from: EncryptInterceptor.kt */
/* loaded from: classes11.dex */
public final class x77 extends Lambda implements Function0<String> {
    final /* synthetic */ byte[] $bytes;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x77(byte[] bArr) {
        super(0);
        this.$bytes = bArr;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decryptResponse, Response Body：".concat(new String(this.$bytes, Charsets.UTF_8));
    }
}
