package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.gson.Gson;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import okhttp3.Interceptor;
import okhttp3.Response;
import okio.Buffer;
import okio.BufferedSource;

/* compiled from: CloudPreParseInterceptor.java */
/* loaded from: classes6.dex */
public class yp3 implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final Gson f12654a = new Gson();

    public final CloudBaseResponse a(Response response, Type type) {
        if (response == null) {
            el3.b("CloudPreParseInterceptor", "preParseResponse  null");
            return null;
        } else if (200 != response.code()) {
            el3.b("CloudPreParseInterceptor", "preParseResponse code is error, code:" + response.code());
            return null;
        } else {
            try {
                String str = response.headers().get("CLOUD-KIT-OOS-DOWNLOAD");
                Gson gson = this.f12654a;
                if (str != null && !TextUtils.isEmpty(str)) {
                    return (CloudBaseResponse) gson.fromJson(new String(Base64.decode(str, 2)), type);
                }
                if (response.body() == null) {
                    el3.b("CloudPreParseInterceptor", "response.body is null");
                    return null;
                }
                BufferedSource source = response.body().source();
                source.request(Long.MAX_VALUE);
                Buffer buffer = source.buffer();
                return (CloudBaseResponse) gson.fromJson(buffer.clone().readString(StandardCharsets.UTF_8), type);
            } catch (Exception e) {
                el3.b("CloudPreParseInterceptor", "preParseResponse exception :" + Log.getStackTraceString(e));
                return null;
            }
        }
    }
}
