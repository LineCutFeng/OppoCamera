package com.oplus.aiunit.vision;

import androidx.webkit.internal.AssetHelper;
import com.oplus.sharealbum.net.ConnectServerException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: CheckLicenseInterceptor.kt */
/* loaded from: classes11.dex */
public final class ja3 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        au3.d().getClass();
        if (!au3.m()) {
            Protocol protocol = Protocol.HTTP_1_0;
            kg8.o("CheckLicenseInterceptor", "intercept, Cannot access the network without checking License", null);
            return new Response.Builder().code(ConnectServerException.NO_CHECK_LICENSE).request(chain.request()).message(ConnectServerException.ERROR_MESSAGE).body(ResponseBody.Companion.create(MediaType.Companion.parse(AssetHelper.DEFAULT_MIME_TYPE), ConnectServerException.ERROR_MESSAGE)).protocol(protocol).build();
        } else if (vid.d()) {
            return chain.proceed(chain.request());
        } else {
            Protocol protocol2 = Protocol.HTTP_1_0;
            kg8.o("CheckLicenseInterceptor", "intercept, Cannot access the network with network switch close", null);
            return new Response.Builder().code(498).request(chain.request()).message(ConnectServerException.ERROR_NETWORK_MESSAGE).body(ResponseBody.Companion.create(MediaType.Companion.parse(AssetHelper.DEFAULT_MIME_TYPE), ConnectServerException.ERROR_MESSAGE)).protocol(protocol2).build();
        }
    }
}
