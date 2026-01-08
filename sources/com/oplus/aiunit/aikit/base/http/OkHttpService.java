package com.oplus.aiunit.aikit.base.http;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.common.net.HttpHeaders;
import com.oplus.aiunit.aikit.base.constants.RequestParamConstant;
import com.oplus.aiunit.aikit.base.data.ResponseRspData;
import com.oplus.aiunit.aikit.base.encrypt.AIEncryptUtils;
import com.oplus.aiunit.aikit.base.encrypt.AIKmsEncryptHandler;
import com.oplus.aiunit.aikit.base.encrypt.a;
import com.oplus.aiunit.aikit.base.http.HttpConstant.HttpConstant;
import com.oplus.aiunit.aikit.base.http.OkHttpService;
import com.oplus.aiunit.aikit.base.http.callback.HttpDataCallback;
import com.oplus.aiunit.aikit.base.http.callback.HttpResultCallback;
import com.oplus.aiunit.aikit.base.http.interceptor.TimingDnsInterceptor;
import com.oplus.aiunit.aikit.base.utils.LogUtil;
import com.oplus.aiunit.aikit.base.utils.ParserUtil;
import com.platform.usercenter.network.header.HeaderConstant;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import okhttp3.sse.EventSources;

/* loaded from: classes6.dex */
public class OkHttpService {
    private static final String TAG = "OkHttpService";
    private static volatile OkHttpService instance;
    private final OkHttpClient mClient;
    private OkHttpClient mSseClient;
    private long mSseTimeOut = 30000;

    private OkHttpService() {
        OkHttpClient.Builder dns = new OkHttpClient.Builder().dns(new TimingDnsInterceptor());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.mClient = dns.readTimeout(30000, timeUnit).connectTimeout(30000, timeUnit).writeTimeout(30000, timeUnit).callTimeout(30000, timeUnit).build();
    }

    private static Map<String, String> encodeHeadInfo(Map<String, String> map) {
        long currentTimeMillis = System.currentTimeMillis();
        LogUtil.i(TAG, "encodeHeadInfo startTime: " + currentTimeMillis);
        map.forEach(new BiConsumer(map) { // from class: com.oplus.aiunit.vision.tvd

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Map f10548a;

            {
                this.f10548a = r1;
            }

            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                OkHttpService.lambda$encodeHeadInfo$0(this.f10548a, (String) obj, (String) obj2);
            }
        });
        LogUtil.i(TAG, "encodeHeadInfo endTime: " + System.currentTimeMillis() + " spend time: " + (System.currentTimeMillis() - currentTimeMillis));
        return map;
    }

    public static OkHttpService getInstance() {
        if (instance == null) {
            synchronized (OkHttpService.class) {
                if (instance == null) {
                    instance = new OkHttpService();
                }
            }
        }
        return instance;
    }

    private MediaType getMediaType() {
        return MediaType.parse(HttpConstant.JSON_MEDIA_TYPE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$encodeHeadInfo$0(Map map, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        int length = str2.length();
        for (int i = 0; i < length; i++) {
            char charAt = str2.charAt(i);
            if (charAt > 31 && charAt < 127) {
                sb.append(charAt);
            }
        }
        map.put(str, sb.toString());
    }

    public void downloadFile(final Context context, String str, final String str2, final AIKmsEncryptHandler aIKmsEncryptHandler, final HttpResultCallback httpResultCallback) {
        Request build = new Request.Builder().url(str).build();
        LogUtil.d(TAG, "downloadFile start " + str + " to " + str2);
        this.mClient.newCall(build).enqueue(new Callback() { // from class: com.oplus.aiunit.aikit.base.http.OkHttpService.4
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                httpResultCallback.onError(RequestParamConstant.ERROR_CODE_UP_DOWN_LOAD_ERROR, iOException.getMessage());
                LogUtil.d(OkHttpService.TAG, "downloadFile fail " + iOException.getMessage());
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                StringBuilder a2 = a.a("downloadFile onResponse ");
                a2.append(response.isSuccessful());
                LogUtil.i(OkHttpService.TAG, a2.toString());
                if (!response.isSuccessful()) {
                    httpResultCallback.onError(RequestParamConstant.ERROR_CODE_UP_DOWN_LOAD_ERROR, response.message());
                    return;
                }
                boolean decryptTextFile = aIKmsEncryptHandler.decryptTextFile(response.body(), context, str2);
                HttpResultCallback httpResultCallback2 = httpResultCallback;
                if (decryptTextFile) {
                    httpResultCallback2.onSuccess("success");
                } else {
                    httpResultCallback2.onError(RequestParamConstant.ERROR_CODE_UP_DOWN_LOAD_ERROR, "kms decrypt fail");
                }
            }
        });
    }

    public Call postRequest(final String str, String str2, String str3, Map<String, String> map, final HttpResultCallback httpResultCallback) {
        Map<String, String> encodeHeadInfo = encodeHeadInfo(map);
        LogUtil.i(TAG, "postRequest: start:");
        RequestBody encryptText = AIEncryptUtils.encryptText(str3, encodeHeadInfo);
        LogUtil.i(TAG, "postRequest: encryptText end");
        Request build = new Request.Builder().url(str2).post(encryptText).headers(Headers.of(encodeHeadInfo)).addHeader("reqId", str).addHeader(HttpHeaders.CACHE_CONTROL, "no-cache").addHeader(HttpHeaders.ACCEPT, "*/*").addHeader(HttpHeaders.CONTENT_TYPE, HeaderConstant.HEAD_V_APPLICATION_JSON).build();
        LogUtil.i(TAG, "postRequest: mClient.newCall, sessionId = " + str);
        Call newCall = this.mClient.newCall(build);
        newCall.enqueue(new Callback() { // from class: com.oplus.aiunit.aikit.base.http.OkHttpService.2
            @Override // okhttp3.Callback
            public void onFailure(@NonNull Call call, @NonNull IOException iOException) {
                int i;
                String str4;
                StringBuilder a2 = a.a("postRequest failure: sessionId = ");
                a2.append(str);
                a2.append(", e = ");
                a2.append(iOException.toString());
                LogUtil.e(OkHttpService.TAG, a2.toString());
                boolean z = iOException instanceof InterruptedIOException;
                HttpResultCallback httpResultCallback2 = httpResultCallback;
                if (z) {
                    str4 = iOException.toString();
                    i = RequestParamConstant.ERROR_CODE_REQUEST_TIMEOUT;
                } else {
                    str4 = iOException.toString();
                    i = RequestParamConstant.ERROR_CODE_NETWORK_NOT_CONNECT;
                }
                httpResultCallback2.onError(i, str4);
            }

            @Override // okhttp3.Callback
            public void onResponse(@NonNull Call call, @NonNull Response response) {
                StringBuilder a2 = a.a("postRequest response.isSuccessful:");
                a2.append(response.isSuccessful());
                a2.append(" onResponse: sessionId = ");
                a2.append(str);
                LogUtil.i(OkHttpService.TAG, a2.toString());
                if (response.isSuccessful()) {
                    try {
                        httpResultCallback.onSuccess(AIEncryptUtils.decryptText(response.body()));
                    } catch (Exception e) {
                        httpResultCallback.onError(800000, e.getMessage());
                        LogUtil.e(OkHttpService.TAG, "postRequest: catch = " + e.getMessage());
                    }
                } else {
                    IOException iOException = new IOException("Unexpected code " + response);
                    httpResultCallback.onError(response.code(), response.message());
                    throw iOException;
                }
            }
        });
        return newCall;
    }

    public Call postRequestData(String str, String str2, String str3, Map<String, String> map, final HttpDataCallback httpDataCallback) {
        return postRequest(str, str2, str3, map, new HttpResultCallback() { // from class: com.oplus.aiunit.aikit.base.http.OkHttpService.1
            @Override // com.oplus.aiunit.aikit.base.http.callback.HttpResultCallback
            public void onError(int i, @Nullable String str4) {
                httpDataCallback.onError(i, str4);
            }

            @Override // com.oplus.aiunit.aikit.base.http.callback.HttpResultCallback
            public void onSuccess(@NonNull String str4) {
                LogUtil.i(OkHttpService.TAG, "postRequest: jsonString: " + str4);
                ResponseRspData responseRspData = (ResponseRspData) ParserUtil.getDataFromJson(str4, ResponseRspData.class);
                if (responseRspData == null) {
                    LogUtil.e(OkHttpService.TAG, "responseRspData == null ");
                    httpDataCallback.onError(800001, RequestParamConstant.ERROR_MSG_PARSE_JSON_FAILED);
                } else if (responseRspData.getCode() != 0) {
                    StringBuilder a2 = a.a("responseRspData errorCode: responseRspData.getCode() = ");
                    a2.append(responseRspData.getCode());
                    a2.append(", message: ");
                    a2.append(responseRspData.getMessage());
                    LogUtil.e(OkHttpService.TAG, a2.toString());
                    httpDataCallback.onError(responseRspData.getCode(), responseRspData.getMessage());
                } else {
                    httpDataCallback.onSuccess(responseRspData);
                }
            }
        });
    }

    public String postRequestSync(String str, String str2, String str3, Map<String, String> map) {
        Request build = new Request.Builder().url(str2).post(AIEncryptUtils.encryptText(str3, map)).headers(Headers.of(map)).addHeader("reqId", str).addHeader(HttpHeaders.CACHE_CONTROL, "no-cache").addHeader(HttpHeaders.ACCEPT, "*/*").addHeader(HttpHeaders.CONTENT_TYPE, HeaderConstant.HEAD_V_APPLICATION_JSON).build();
        LogUtil.i(TAG, "postRequestSync: mClient.newCall, sessionId = " + str);
        Response execute = this.mClient.newCall(build).execute();
        try {
            if (execute.isSuccessful()) {
                LogUtil.i(TAG, "postRequestSync success: sessionId = " + str);
                try {
                    String decryptText = AIEncryptUtils.decryptText(execute.body());
                    execute.close();
                    return decryptText;
                } catch (Exception e) {
                    LogUtil.e(TAG, "postRequestSync: catch = " + e.getMessage());
                    execute.close();
                    return null;
                }
            } else {
                LogUtil.e(TAG, "postRequestSync failed: sessionId = " + str + ", code=" + execute.code());
                throw new IOException("Unexpected code " + execute);
            }
        } catch (Throwable th) {
            if (execute != null) {
                try {
                    execute.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public EventSource startEventStream(final String str, String str2, String str3, long j, Map<String, String> map, final EventSourceListener eventSourceListener) {
        Map<String, String> encodeHeadInfo = encodeHeadInfo(map);
        RequestBody encryptText = AIEncryptUtils.encryptText(str3, encodeHeadInfo);
        LogUtil.i(TAG, "startEventStream: sessionId = " + str + " requestTime:" + j);
        Request build = new Request.Builder().url(str2).post(encryptText).headers(Headers.of(encodeHeadInfo)).build();
        if (j != this.mSseTimeOut || this.mSseClient == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.mSseClient = builder.readTimeout(j, timeUnit).callTimeout(0, timeUnit).build();
            this.mSseTimeOut = j;
        }
        return EventSources.createFactory(this.mSseClient).newEventSource(build, new EventSourceListener() { // from class: com.oplus.aiunit.aikit.base.http.OkHttpService.3
            @Override // okhttp3.sse.EventSourceListener
            public void onClosed(@NonNull EventSource eventSource) {
                super.onClosed(eventSource);
                StringBuilder a2 = a.a("startEventStream onClosed: sessionId = ");
                a2.append(str);
                LogUtil.i(OkHttpService.TAG, a2.toString());
                eventSourceListener.onClosed(eventSource);
            }

            @Override // okhttp3.sse.EventSourceListener
            public void onEvent(@NonNull EventSource eventSource, @Nullable String str4, @Nullable String str5, @NonNull String str6) {
                super.onEvent(eventSource, str4, str5, str6);
                StringBuilder a2 = a.a("startEventStream onEvent: sessionId = ");
                a2.append(str);
                LogUtil.i(OkHttpService.TAG, a2.toString());
                try {
                    eventSourceListener.onEvent(eventSource, str4, str5, AIEncryptUtils.decryptText(str6));
                } catch (Exception e) {
                    StringBuilder a3 = a.a("startEventStream onEvent: catch = ");
                    a3.append(e.getMessage());
                    LogUtil.e(OkHttpService.TAG, a3.toString());
                    eventSourceListener.onFailure(eventSource, e, null);
                }
            }

            @Override // okhttp3.sse.EventSourceListener
            public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable th, @Nullable Response response) {
                super.onFailure(eventSource, th, response);
                StringBuilder a2 = a.a("startEventStream onFailure: sessionId = ");
                a2.append(str);
                LogUtil.e(OkHttpService.TAG, a2.toString());
                LogUtil.e(OkHttpService.TAG, th);
                eventSourceListener.onFailure(eventSource, th, response);
            }

            @Override // okhttp3.sse.EventSourceListener
            public void onOpen(@NonNull EventSource eventSource, @NonNull Response response) {
                StringBuilder a2 = a.a("startEventStream onOpen: sessionId = ");
                a2.append(str);
                LogUtil.i(OkHttpService.TAG, a2.toString());
                eventSourceListener.onOpen(eventSource, response);
                super.onOpen(eventSource, response);
            }
        });
    }
}
