package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: EncryptInterceptor.kt */
/* loaded from: classes11.dex */
public final class a87 extends Lambda implements Function0<String> {
    final /* synthetic */ Response $response;
    final /* synthetic */ Ref.ObjectRef<ResponseBody> $responseBody;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a87(Response response, Ref.ObjectRef<ResponseBody> objectRef) {
        super(0);
        this.$response = response;
        this.$responseBody = objectRef;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "decryptResponse, responseBody is empty, response:" + this.$response + ", body:" + this.$responseBody.element;
    }
}
