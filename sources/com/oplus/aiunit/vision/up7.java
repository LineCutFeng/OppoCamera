package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.vision.l09;
import com.oplus.gallery.framework.abilities.sharealbum.SharedAlbumEnvironment;
import com.oplus.sharealbum.net.ConnectServerException;
import com.platform.usercenter.network.header.HeaderConstant;
import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: FaqAndDnsRequestManager.kt */
@SourceDebugExtension({"SMAP\nFaqAndDnsRequestManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaqAndDnsRequestManager.kt\ncom/oplus/sharealbum/net/FaqAndDnsRequestManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,215:1\n1#2:216\n*E\n"})
/* loaded from: classes11.dex */
public final class up7 {

    /* renamed from: a  reason: collision with root package name */
    public static final OkHttpClient f10920a;

    static {
        kg8.e("FaqAndDnsRequestManager", "builderHttpClient agreeLicenseDialog:true", null);
        long currentTimeMillis = System.currentTimeMillis();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        yd3.a(builder);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectionPool(new ConnectionPool(5, 50, timeUnit));
        builder.connectTimeout(30, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit).retryOnConnectionFailure(false);
        OkHttpClient build = builder.build();
        xn.c(currentTimeMillis, new StringBuilder("builderHttpClient cost:"), "FaqAndDnsRequestManager", null);
        f10920a = build;
    }

    public static String a() {
        return SharedAlbumEnvironment.f14239a.getFaqHost() + "/relay/doc/v1/fetch";
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00fe  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final okhttp3.Response b(java.lang.String r6, java.lang.String r7, java.util.HashMap r8) {
        /*
        // Method dump skipped, instructions count: 260
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.up7.b(java.lang.String, java.lang.String, java.util.HashMap):okhttp3.Response");
    }

    @JvmStatic
    public static final Response c(boolean z) {
        Response response;
        ConnectServerException e;
        ResponseBody body;
        kg8.e("FaqAndDnsRequestManager", "requestDns.", null);
        HashMap hashMap = new HashMap();
        hashMap.put(HttpHeaders.CONTENT_TYPE, HeaderConstant.HEAD_V_APPLICATION_JSON);
        String str = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(str, "BRAND");
        hashMap.put("OCLOUD-BRAND", str);
        hashMap.put("OCLOUD-SYSTEM-OS", "2");
        String str2 = SharedAlbumEnvironment.f14239a.getDnsHost() + "/httpdns/v1/get_region_dns";
        try {
            String h = ydb.h(new l09.a((String) eik.f3703a.getValue()));
            Intrinsics.checkNotNullExpressionValue(h, "toJson(...)");
            response = b(str2, h, hashMap);
            if (response != null) {
                try {
                    body = response.body();
                } catch (ConnectServerException e2) {
                    e = e2;
                    kg8.o("FaqAndDnsRequestManager", "requestDns() failed. error = " + e.getMessage(), null);
                    return response;
                }
            } else {
                body = null;
            }
            if (body != null && response.code() == 222 && z) {
                try {
                    Context context = zt4.f13129a;
                    if (context == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context = null;
                    }
                    ResponseBody body2 = response.body();
                    Intrinsics.checkNotNull(body2);
                    vik.b(context, body2.bytes());
                    response.close();
                    return c(false);
                } catch (IOException e3) {
                    kg8.o("FaqAndDnsRequestManager", "requestUpdateSceneOcr failed, error = " + e3.getMessage(), null);
                }
            }
        } catch (ConnectServerException e4) {
            e = e4;
            response = null;
        }
        return response;
    }
}
