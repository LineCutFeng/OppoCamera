package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.Response;

/* compiled from: EncryptInterceptor.kt */
/* loaded from: classes11.dex */
public final class w77 extends Lambda implements Function0<String> {
    final /* synthetic */ Response $response;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w77(Response response) {
        super(0);
        this.$response = response;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decryptResponse, Response Code:" + this.$response.code() + ", isSuccessful:" + this.$response.isSuccessful();
    }
}
