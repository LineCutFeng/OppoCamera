package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.IOException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* compiled from: EncryptInterceptor.kt */
@SourceDebugExtension({"SMAP\nEncryptInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EncryptInterceptor.kt\ncom/oplus/sharealbum/net/EncryptInterceptor$encryptRequest$newBody$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1#2:139\n*E\n"})
/* loaded from: classes11.dex */
public final class b87 extends RequestBody {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ byte[] f2256a;

    public b87(byte[] bArr) {
        this.f2256a = bArr;
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        MediaType mediaType = c87.f2680a;
        Intrinsics.checkNotNullExpressionValue(mediaType, "access$getMEDIA_TYPE$cp(...)");
        return mediaType;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        Object obj;
        Intrinsics.checkNotNullParameter(bufferedSink, "bufferedSink");
        Context context = zt4.f13129a;
        Object obj2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        byte[] bArr = vik.f11282a;
        Intrinsics.checkNotNullParameter(context, "context");
        byte[] bArr2 = vik.f11282a;
        String g = r8j.g(context, tr3.f10479a, "key_tab_http_public_key", null);
        if (g == null) {
            g = "305c300d06092a864886f70d0101010500034b003048024100a323a0d84a9e9aade3b78145d69c7203a5098aa4048bea0732e44536a463cff7073efd118726a5ddcb27ad4aa28ba0a64604193359fe97c48ac5cd2a81beb82f0203010001";
        }
        Intrinsics.checkNotNullParameter(g, "key");
        byte[] b = qpj.b(g);
        try {
            Result.Companion companion = Result.Companion;
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(b));
            Cipher instance = Cipher.getInstance("RSA/None/PKCS1Padding");
            instance.init(1, generatePublic);
            obj = Result.m99constructorimpl(instance.doFinal(bArr2));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 == null) {
            if (!Result.m105isFailureimpl(obj)) {
                obj2 = obj;
            }
            byte[] bArr3 = (byte[]) obj2;
            if (bArr3 != null) {
                bufferedSink.write(bArr3);
            }
            bufferedSink.write(this.f2256a);
            return;
        }
        throw new IOException(r2);
    }
}
