package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.common.net.HttpHeaders;
import com.platform.usercenter.network.header.HeaderConstant;
import com.platform.usercenter.network.header.UCHeaderHelperV1;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.network.interceptor.SecurityRequestInterceptor;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.json.JSONObject;

/* compiled from: SecurityRequestInterceptor.java */
/* loaded from: classes4.dex */
public final class koj extends dq1 {
    public static final String c = bse.d("cmq");

    /* renamed from: a  reason: collision with root package name */
    public final q4a f6407a;
    public volatile c b;

    /* compiled from: SecurityRequestInterceptor.java */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f6408a;
        public final String b;
        public final Request c;

        public a(int i, String str, Request request) {
            this.f6408a = i;
            this.b = str;
            this.c = request;
        }
    }

    /* compiled from: SecurityRequestInterceptor.java */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f6409a;
        public final String b;
        public final Response c;

        public b(int i, String str, Response response) {
            this.f6409a = i;
            this.b = str;
            this.c = response;
        }
    }

    /* compiled from: SecurityRequestInterceptor.java */
    /* loaded from: classes4.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final String f6410a;
        public final byte[] b;
        public final String c;
        public final String d;
        public String e = "";
        public String f = "";
        public String g = "";

        public c() {
            String str;
            int i;
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            this.b = bArr;
            this.c = Base64.encodeToString(bArr, 10);
            byte[] bArr2 = new byte[16];
            new SecureRandom().nextBytes(bArr2);
            String encodeToString = Base64.encodeToString(bArr2, 10);
            this.f6410a = encodeToString;
            try {
                Cipher instance = Cipher.getInstance("RSA/NONE/PKCS1Padding");
                instance.init(1, KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDpgSW5VkZ6/xvh+wMXezrOokNdiupuvuMj4RVJy44byWDupl4H37z907A26RVdFzMeyLUQB4rsDIaXdxCODlljWW+/K96uF5MsDtOFUBw7VlOclIjcYTv/YDQEul8JoXoOuy1Yf3b5sbTpTuVTcl97tAuLJ8PoGe2K7N3B1eUQqQIDAQAB", 2))));
                byte[] bytes = encodeToString.getBytes(StandardCharsets.UTF_8);
                int blockSize = instance.getBlockSize();
                int outputSize = instance.getOutputSize(blockSize);
                int length = bytes.length;
                if (length % blockSize == 0) {
                    i = length / blockSize;
                } else {
                    i = 1 + (length / blockSize);
                }
                byte[] bArr3 = new byte[i * outputSize];
                int i2 = 0;
                int i3 = length;
                while (i3 >= blockSize) {
                    instance.doFinal(bytes, i2 * blockSize, blockSize, bArr3, i2 * outputSize);
                    i3 -= blockSize;
                    i2++;
                }
                if (i3 > 0) {
                    instance.doFinal(bytes, i2 * blockSize, i3, bArr3, i2 * outputSize);
                }
                str = Base64.encodeToString(bArr3, 2);
            } catch (Exception e) {
                jn3.a("RsaCoder", e.toString());
                str = null;
            }
            this.d = str;
        }

        public static String a(c cVar, String str) {
            try {
                return f.b(str, cVar.f6410a, cVar.b);
            } catch (Exception e) {
                jn3.a("SecurityKey", "encrypt" + e);
                return null;
            }
        }
    }

    public koj(q4a q4a) {
        this.f6407a = q4a;
    }

    public static b c(Response response, c cVar) {
        String str;
        ResponseBody body = response.body();
        if (body == null) {
            return new b(10095221, "responseBody is null", response);
        }
        int code = response.code();
        if (!response.isSuccessful()) {
            return new b(10095220, bic.a("response code is ", code), response);
        }
        String str2 = "";
        if (code == 222) {
            String str3 = response.headers().get("X-Signature");
            if (str3 == null || str2.equals(str3)) {
                return new b(10095222, "signature is null", response);
            }
            boolean z = true;
            boolean z2 = !TextUtils.isEmpty(cVar.f);
            boolean z3 = !TextUtils.isEmpty(cVar.g);
            if (z2 && z3) {
                String H = s58.H(cVar.f);
                String H2 = s58.H(cVar.g);
                if (!os5.b(H, str3) && !os5.b(H2, str3)) {
                    z = false;
                }
                if (!z) {
                    return new b(10095223, "v1 v2 decryptResponse code is signature is".concat(str3), response);
                }
            } else if (z2 && !os5.b(s58.H(cVar.f), str3)) {
                return new b(10095223, "v1 decryptResponse code is signature is".concat(str3), response);
            }
            return new b(code, "response decrypt downgrade", response);
        }
        String str4 = null;
        try {
            str = body.string();
        } catch (IOException e) {
            jn3.a("SecurityRequestInterceptor", "responseBody.string error = " + e.getMessage());
            str = null;
        }
        try {
            str4 = f.a(str, cVar.f6410a, cVar.b);
        } catch (Exception e2) {
            jn3.a("SecurityKey", "decrypt = " + e2);
        }
        if (str4 == null) {
            return new b(10095224, "decrypt is null", response);
        }
        String str5 = response.headers().get(SecurityRequestInterceptor.Header.HEADER_X_SESSION_TICKET);
        if (str5 != null) {
            str2 = str5;
        }
        cVar.e = str2;
        return new b(10095219, "decrypt is success", response.newBuilder().body(ResponseBody.create(body.contentType(), str4)).build());
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public final Response intercept(Interceptor.Chain chain) {
        String str;
        String str2;
        String str3;
        Request request;
        String str4;
        String str5;
        Object obj;
        a aVar;
        String str6;
        String str7;
        String str8;
        Request request2 = chain.request();
        if (!b(request2)) {
            jn3.e("SecurityRequestInterceptor", "no need intercept");
            return chain.proceed(request2);
        }
        RequestBody body = request2.body();
        String str9 = "SecurityRequestInterceptor:" + request2.url().encodedPath();
        if (body == null) {
            jn3.e(str9, "srcBody is null");
            return chain.proceed(request2);
        }
        try {
            Buffer buffer = new Buffer();
            body.writeTo(buffer);
            str = buffer.readUtf8();
        } catch (Exception e) {
            jn3.a("SecurityRequestInterceptor", "body is parse error = " + e.getMessage());
            str = null;
        }
        if (str == null) {
            jn3.e(str9, "body to str is null");
            return chain.proceed(request2);
        }
        c cVar = this.b;
        if (cVar == null) {
            cVar = new c();
            this.b = cVar;
        }
        if (!"".equals(str)) {
            String a2 = c.a(cVar, str);
            if (a2 == null) {
                str8 = "encrypt body fail";
            } else {
                str8 = "encrypt body success";
            }
            str2 = str8;
            str3 = a2;
        } else {
            str2 = "request body is empty";
            str3 = null;
        }
        String a3 = yh5.a(m21.f7015a, this.f6407a);
        HashMap hashMap = new HashMap(4);
        hashMap.put(HeaderConstant.HEADER_X_PROTOCOL_VERSION, "3.0");
        hashMap.put(UCHeaderHelperV2.X_PROTOCOL_VERSION, "3.0");
        String a4 = c.a(cVar, a3);
        if (a4 == null) {
            hashMap.put(HttpHeaders.ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
            obj = HeaderConstant.HEADER_SECURITY_CONTENT_TYPE;
            request = request2;
            str5 = "3.0";
            str4 = UCHeaderHelperV2.X_PROTOCOL_VERSION;
        } else {
            cVar.f = a4;
            hashMap.put(HttpHeaders.ACCEPT, HeaderConstant.HEADER_SECURITY_CONTENT_TYPE);
            obj = HeaderConstant.HEADER_SECURITY_CONTENT_TYPE;
            hashMap.put("X-Security", a4);
            String str10 = p2n.f8325a;
            str5 = "3.0";
            String str11 = cVar.d;
            hashMap.put(str10, str11);
            String str12 = cVar.c;
            str4 = UCHeaderHelperV2.X_PROTOCOL_VERSION;
            hashMap.put(UCHeaderHelperV1.HEADER_X_I_V, str12);
            String str13 = cVar.e;
            if (str13 == null || "".equals(str13)) {
                request = request2;
            } else {
                request = request2;
                hashMap.put(SecurityRequestInterceptor.Header.HEADER_X_SESSION_TICKET, cVar.e);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(c, str11);
                jSONObject.put("iv", str12);
                jSONObject.put("sessionTicket", cVar.e);
                String jSONObject2 = jSONObject.toString();
                if (jSONObject2.contains("\\/")) {
                    jSONObject2 = jSONObject2.replace("\\/", "/");
                }
                String encode = URLEncoder.encode(jSONObject2, "UTF-8");
                String encode2 = URLEncoder.encode(a4, "UTF-8");
                cVar.g = encode2;
                hashMap.put(UCHeaderHelperV2.X_SAFETY, encode2);
                hashMap.put(UCHeaderHelperV2.HeaderXProtocol.X_PROTOCOL, encode);
            } catch (Exception e2) {
                hashMap.put(UCHeaderHelperV2.X_SAFETY, "");
                hashMap.put(UCHeaderHelperV2.HeaderXProtocol.X_PROTOCOL, "");
                jn3.a("SecurityRequestInterceptor", "v2 header is error = " + e2);
            }
        }
        if (HeaderConstant.HEAD_V_APPLICATION_JSON.equals(hashMap.get(HttpHeaders.ACCEPT))) {
            this.b = null;
            str6 = str5;
            str7 = str4;
            aVar = new a(11095221, "head is encrypt fail", request.newBuilder().addHeader(HttpHeaders.ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON).addHeader(str7, str6).build());
        } else {
            str6 = str5;
            str7 = str4;
            Headers.Builder newBuilder = request.headers().newBuilder();
            for (Map.Entry entry : hashMap.entrySet()) {
                newBuilder.set((String) entry.getKey(), (String) entry.getValue());
            }
            Request.Builder headers = request.newBuilder().headers(newBuilder.build());
            if (str3 != null) {
                headers.post(RequestBody.create(MediaType.parse(String.format("%s; charset=%s", obj, "UTF-8")), str3));
            }
            aVar = new a(11095219, str2, headers.build());
        }
        if (aVar.f6408a != 11095219) {
            jn3.e(str9, aVar.b);
            return chain.proceed(aVar.c);
        }
        b c2 = c(chain.proceed(aVar.c), cVar);
        for (int i = 1; i <= 2; i++) {
            int i2 = c2.f6409a;
            if (i2 == 10095219 || i2 == 10095220) {
                return c2.c;
            }
            if (i2 == 10095221 || i2 == 10095222 || i2 == 10095223) {
                jn3.e(str9, c2.b);
                this.b = null;
                return c2.c;
            }
            if (i2 == 10095224 || i2 == 222) {
                c2.c.close();
                if (i == 2) {
                    break;
                }
                jn3.e(str9, "start second request = " + c2.b);
                c2 = c(chain.proceed(aVar.c), cVar);
            }
        }
        jn3.e(str9, "second request fail, retry request to plant text");
        this.b = null;
        return chain.proceed(request.newBuilder().addHeader(HttpHeaders.ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON).addHeader(str7, str6).build());
    }
}
