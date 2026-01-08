package com.platform.usercenter.network.interceptor;

import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.bic;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.network.header.DeviceSecurityHeader;
import com.platform.usercenter.network.header.HeaderConstant;
import com.platform.usercenter.network.header.IBizHeaderManager;
import com.platform.usercenter.network.header.UCHeaderHelperV1;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.datastructure.StringUtil;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.security.AESUtilTest;
import com.platform.usercenter.tools.security.RsaCoder;
import java.io.IOException;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SecurityRequestInterceptor implements Interceptor {
    private static final String FORMAT_CONTENT_TYPE = "%s; charset=%s";
    private static final String HEADER_PROTOCOL_VERSION = "3.0";
    private static final int RETRY_NUM = 2;
    private static final int STATUS_CODE_DECRYPT_FAIL = 222;
    private static final String TAG = "SecurityRequestInterceptor";
    private static final String UTF_8 = "UTF-8";
    private static final String X_R_K = UCCommonXor8Provider.getProviderKeyXor8();
    private final IBizHeaderManager mBizHeaderManager;
    private volatile SecurityKey mSecurityKey;

    /* loaded from: classes4.dex */
    public static class Header {
        private static final String CHAR = "\\/";
        private static final String CHAR_L = "/";
        private static final String HEADER_PROTOCOL_VERSION = "3.0";
        public static final String HEADER_X_SESSION_TICKET = "X-Session-Ticket";
        private static final String X_PROTOCOL = "X-Protocol";

        /* access modifiers changed from: private */
        public Map<String, String> newHeader(SecurityKey securityKey, String str) {
            HashMap hashMap = new HashMap(4);
            hashMap.put(HeaderConstant.HEADER_X_PROTOCOL_VERSION, HEADER_PROTOCOL_VERSION);
            hashMap.put(UCHeaderHelperV2.X_PROTOCOL_VERSION, HEADER_PROTOCOL_VERSION);
            String encrypt = SecurityKey.encrypt(securityKey, str);
            if (encrypt == null) {
                hashMap.put(HeaderConstant.HEAD_K_ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON);
                return hashMap;
            }
            securityKey.setHeaderSignatureV1(encrypt);
            hashMap.put(HeaderConstant.HEAD_K_ACCEPT, HeaderConstant.HEADER_SECURITY_CONTENT_TYPE);
            hashMap.put("X-Security", encrypt);
            hashMap.put(UCHeaderHelperV1.HEADER_X_KEY, securityKey.mRsa);
            hashMap.put(UCHeaderHelperV1.HEADER_X_I_V, securityKey.mIvStr);
            if (securityKey.mSecurityTicket != null && !"".equals(securityKey.mSecurityTicket)) {
                hashMap.put(HEADER_X_SESSION_TICKET, securityKey.mSecurityTicket);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(SecurityRequestInterceptor.X_R_K, securityKey.mRsa);
                jSONObject.put("iv", securityKey.mIvStr);
                jSONObject.put("sessionTicket", securityKey.mSecurityTicket);
                String jSONObject2 = jSONObject.toString();
                if (jSONObject2.contains(CHAR)) {
                    jSONObject2 = jSONObject2.replace(CHAR, CHAR_L);
                }
                String encode = URLEncoder.encode(jSONObject2, "UTF-8");
                String encode2 = URLEncoder.encode(encrypt, "UTF-8");
                securityKey.setHeaderSignatureV2(encode2);
                hashMap.put(UCHeaderHelperV2.X_SAFETY, encode2);
                hashMap.put("X-Protocol", encode);
            } catch (Exception e) {
                hashMap.put(UCHeaderHelperV2.X_SAFETY, "");
                hashMap.put("X-Protocol", "");
                UCLogUtil.e(SecurityRequestInterceptor.TAG, "v2 header is error = " + e);
            }
            return hashMap;
        }
    }

    /* loaded from: classes4.dex */
    public static class RequestWrapper {
        static final int REQUEST_ENCRYPT_BODY_FAIL = 11095220;
        static final int REQUEST_ENCRYPT_HEAD_FAIL = 11095221;
        static final int REQUEST_SUCCESS = 11095219;
        final int code;
        final String message;
        final Request request;

        private RequestWrapper(int i, String str, Request request) {
            this.code = i;
            this.message = str;
            this.request = request;
        }

        public static RequestWrapper create(int i, String str, Request request) {
            return new RequestWrapper(i, str, request);
        }
    }

    /* loaded from: classes4.dex */
    public static class ResponseWrapper {
        static final int BODY_IS_NULL = 10095221;
        static final int FAIL_DECRYPT = 10095224;
        static final int FAIL_SIGNATURE_NOT_FOUND = 10095222;
        static final int FAIL_SIGNATURE_VERIFY = 10095223;
        static final int HTTP_FAIL = 10095220;
        static final int SUCCESS = 10095219;
        final int code;
        final String message;
        final Response response;

        private ResponseWrapper(int i, String str, Response response) {
            this.code = i;
            this.message = str;
            this.response = response;
        }

        public static ResponseWrapper create(int i, String str, Response response) {
            return new ResponseWrapper(i, str, response);
        }
    }

    /* loaded from: classes4.dex */
    public static class SecurityKey {
        private static final String TAG = "SecurityKey";
        private final String mAes;
        private String mHeaderSignatureV1;
        private String mHeaderSignatureV2;
        private final byte[] mIv;
        private final String mIvStr;
        private final String mRsa;
        private String mSecurityTicket;

        /* access modifiers changed from: private */
        public static String decrypt(SecurityKey securityKey, String str) {
            try {
                return AESUtilTest.aesDecryptWithPassKey(str, securityKey.mAes, securityKey.mIv);
            } catch (Exception e) {
                UCLogUtil.e(TAG, "decrypt = " + e);
                return null;
            }
        }

        /* access modifiers changed from: private */
        public static String encrypt(SecurityKey securityKey, String str) {
            try {
                return AESUtilTest.aesEncryptWithPassKey(str, securityKey.mAes, securityKey.mIv);
            } catch (Exception e) {
                UCLogUtil.e(TAG, "encrypt" + e);
                return null;
            }
        }

        private byte[] generateRandom16byte() {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            return bArr;
        }

        public void setHeaderSignatureV1(String str) {
            this.mHeaderSignatureV1 = str;
        }

        public void setHeaderSignatureV2(String str) {
            this.mHeaderSignatureV2 = str;
        }

        public void setSecurityTicket(String str) {
            this.mSecurityTicket = str;
        }

        private SecurityKey() {
            this.mSecurityTicket = "";
            this.mHeaderSignatureV1 = "";
            this.mHeaderSignatureV2 = "";
            byte[] generateRandom16byte = generateRandom16byte();
            this.mIv = generateRandom16byte;
            this.mIvStr = AESUtilTest.base64EncodeSafe(generateRandom16byte);
            String base64EncodeSafe = AESUtilTest.base64EncodeSafe(generateRandom16byte());
            this.mAes = base64EncodeSafe;
            this.mRsa = RsaCoder.encrypt(base64EncodeSafe, RsaCoder.Key);
        }
    }

    public SecurityRequestInterceptor(IBizHeaderManager iBizHeaderManager) {
        this.mBizHeaderManager = iBizHeaderManager;
    }

    private static String bodyToString(@NonNull RequestBody requestBody) {
        try {
            Buffer buffer = new Buffer();
            requestBody.writeTo(buffer);
            return buffer.readUtf8();
        } catch (Exception e) {
            UCLogUtil.e(TAG, "body is parse error = " + e.getMessage());
            return null;
        }
    }

    private RequestWrapper buildRequest(@NonNull Request request, @NonNull SecurityKey securityKey, @NonNull String str) {
        String str2;
        String str3;
        if (!"".equals(str)) {
            str2 = SecurityKey.encrypt(securityKey, str);
            if (str2 == null) {
                str3 = "encrypt body fail";
            } else {
                str3 = "encrypt body success";
            }
        } else {
            str2 = null;
            str3 = "request body is empty";
        }
        Map newHeader = new Header().newHeader(securityKey, DeviceSecurityHeader.getDeviceSecurityHeader(BaseApp.mContext, this.mBizHeaderManager));
        if (HeaderConstant.HEAD_V_APPLICATION_JSON.equals(newHeader.get(HeaderConstant.HEAD_K_ACCEPT))) {
            return RequestWrapper.create(11095221, "head is encrypt fail", plainTextRequest(request));
        }
        Headers.Builder newBuilder = request.headers().newBuilder();
        for (Map.Entry entry : newHeader.entrySet()) {
            newBuilder.set((String) entry.getKey(), (String) entry.getValue());
        }
        Request.Builder headers = request.newBuilder().headers(newBuilder.build());
        if (str2 != null) {
            headers.post(RequestBody.create(MediaType.parse(formatContentType(true)), str2));
        }
        return RequestWrapper.create(11095219, str3, headers.build());
    }

    private String formatContentType(boolean z) {
        String str;
        if (z) {
            str = HeaderConstant.HEADER_SECURITY_CONTENT_TYPE;
        } else {
            str = HeaderConstant.HEAD_V_APPLICATION_JSON;
        }
        return String.format(FORMAT_CONTENT_TYPE, str, "UTF-8");
    }

    private ResponseWrapper handlerResponse(Response response, SecurityKey securityKey) {
        String str;
        ResponseBody body = response.body();
        if (body == null) {
            return ResponseWrapper.create(10095221, "responseBody is null", response);
        }
        int code = response.code();
        if (!response.isSuccessful()) {
            return ResponseWrapper.create(10095220, bic.a("response code is ", code), response);
        }
        String str2 = "";
        if (code == 222) {
            String str3 = response.headers().get("X-Signature");
            if (str3 == null || str2.equals(str3)) {
                return ResponseWrapper.create(10095222, "signature is null", response);
            }
            boolean z = true;
            boolean z2 = !StringUtil.isEmpty(securityKey.mHeaderSignatureV1);
            boolean z3 = !StringUtil.isEmpty(securityKey.mHeaderSignatureV2);
            if (z2 && z3) {
                String md5Hex = MD5Util.md5Hex(securityKey.mHeaderSignatureV1);
                String md5Hex2 = MD5Util.md5Hex(securityKey.mHeaderSignatureV2);
                String str4 = RsaCoder.Key;
                if (!RsaCoder.doCheck(md5Hex, str3, str4) && !RsaCoder.doCheck(md5Hex2, str3, str4)) {
                    z = false;
                }
                if (!z) {
                    return ResponseWrapper.create(10095223, "v1 v2 decryptResponse code is signature is".concat(str3), response);
                }
            } else if (z2 && !RsaCoder.doCheck(MD5Util.md5Hex(securityKey.mHeaderSignatureV1), str3, RsaCoder.Key)) {
                return ResponseWrapper.create(10095223, "v1 decryptResponse code is signature is".concat(str3), response);
            }
            return ResponseWrapper.create(code, "response decrypt downgrade", response);
        }
        try {
            str = body.string();
        } catch (IOException e) {
            UCLogUtil.e(TAG, "responseBody.string error = " + e.getMessage());
            str = null;
        }
        String decrypt = SecurityKey.decrypt(securityKey, str);
        if (decrypt == null) {
            return ResponseWrapper.create(10095224, "decrypt is null", response);
        }
        String str5 = response.headers().get(Header.HEADER_X_SESSION_TICKET);
        if (str5 != null) {
            str2 = str5;
        }
        securityKey.setSecurityTicket(str2);
        return ResponseWrapper.create(10095219, "decrypt is success", response.newBuilder().body(ResponseBody.create(body.contentType(), decrypt)).build());
    }

    private Request plainTextRequest(@NonNull Request request) {
        this.mSecurityKey = null;
        return request.newBuilder().addHeader(HeaderConstant.HEAD_K_ACCEPT, HeaderConstant.HEAD_V_APPLICATION_JSON).addHeader(UCHeaderHelperV2.X_PROTOCOL_VERSION, HEADER_PROTOCOL_VERSION).build();
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x009a  */
    @Override // okhttp3.Interceptor
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r11) {
        /*
        // Method dump skipped, instructions count: 338
        */
        throw new UnsupportedOperationException("Method not decompiled: com.platform.usercenter.network.interceptor.SecurityRequestInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
