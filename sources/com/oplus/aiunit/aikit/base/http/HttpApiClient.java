package com.oplus.aiunit.aikit.base.http;

import android.content.Context;
import com.google.gson.GsonBuilder;
import com.oplus.aiunit.aikit.base.encrypt.AIEncryptUtils;
import com.oplus.aiunit.aikit.base.encrypt.EncryptConfig;
import com.oplus.aiunit.aikit.base.http.callback.HttpDataCallback;
import com.oplus.aiunit.aikit.base.http.callback.HttpResultCallback;
import com.oplus.aiunit.aikit.base.http.utils.OdinHeaderConfig;
import com.oplus.aiunit.aikit.base.http.utils.OdinHeaderTools;
import com.oplus.aiunit.aikit.base.http.utils.RandomIdUtils;
import com.oplus.aiunit.aikit.base.http.utils.SignUtils;
import com.oplus.aiunit.aikit.base.request.BaseRequest;
import com.oplus.aiunit.aikit.base.utils.LogUtil;
import com.oplus.aiunit.aikit.base.utils.StdidUtil;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;

/* loaded from: classes6.dex */
public class HttpApiClient {
    private static final String ACCEPT_KEY = "Accept";
    private static final String ACCEPT_VALUE = "*/*";
    private static final String CACHE_CONTROL_KEY = "Cache-Control";
    private static final String CACHE_CONTROL_VALUE = "no-cache";
    private static final String CONTENT_TYPE_KEY = "Content-Type";
    private static final String CONTENT_TYPE_VALUE = "application/json";
    private static final String REQID = "reqId";
    private static final String REQID_KEY = "reqId";
    private static final String REQUEST_ID = "requestid";
    private static final String TAG = "HttpApiClient";
    private static final String TRACE_ID = "traceId";
    private String appId = "";
    private String appKey = "";
    private OdinHeaderTools odinHeaderTools = new OdinHeaderTools();

    private <T> void checkIfNeedSetTimeout(T t, Call call) {
        if (call == null) {
            LogUtil.e(TAG, "checkIfNeedSetTimeout: call is null");
        } else if (t instanceof BaseRequest) {
            long timeout = (long) ((BaseRequest) t).getTimeout();
            if (timeout > 0 && timeout != 30000) {
                LogUtil.i(TAG, "Setting custom timeout: " + timeout + "ms");
                call.timeout().timeout(timeout, TimeUnit.MILLISECONDS);
            }
        }
    }

    private String convertEscapeCharacter(String str) {
        try {
            return str.replace("\\u2028", "\\n").replace("\\u2029", "\\n\\n");
        } catch (Exception e) {
            LogUtil.e(TAG, e);
            return str;
        }
    }

    private <T> String getJsonString(T t) {
        if (t instanceof String) {
            return (String) t;
        }
        try {
            return convertEscapeCharacter(new GsonBuilder().disableHtmlEscaping().create().toJson(t));
        } catch (Exception e) {
            e.printStackTrace();
            LogUtil.e(TAG, e.getMessage());
            return null;
        }
    }

    private Map<String, String> getRequestHeaders(String str) {
        Map<String, String> map = this.odinHeaderTools.get(null);
        map.put("reqId", str);
        map.put(REQUEST_ID, str);
        map.put(TRACE_ID, str);
        map.put("Cache-Control", CACHE_CONTROL_VALUE);
        map.put("Accept", ACCEPT_VALUE);
        map.put("Content-Type", "application/json");
        return map;
    }

    public void initConfig(Context context, EncryptConfig encryptConfig, OdinHeaderConfig odinHeaderConfig) {
        initConfig(context, encryptConfig, odinHeaderConfig, "", "");
    }

    public <T> Call postRequest(String str, T t, String str2, HttpResultCallback httpResultCallback) {
        return postRequest(str, t, str2, null, httpResultCallback);
    }

    public <T> Call postRequestData(String str, T t, String str2, HttpDataCallback httpDataCallback) {
        return postRequestData(str, t, str2, null, httpDataCallback);
    }

    public <T> Call postRequestWithSign(String str, T t, TreeMap<String, String> treeMap, String str2, String str3, HttpResultCallback httpResultCallback) {
        LogUtil.i(TAG, "[postRequestWithSign]");
        String jsonString = getJsonString(t);
        Call postRequest = OkHttpService.getInstance().postRequest(str, SignUtils.getCompleteUrl(System.currentTimeMillis(), RandomIdUtils.random4(), str2, str3, "POST", treeMap, jsonString, this.appId, this.appKey), jsonString, getRequestHeaders(str), httpResultCallback);
        checkIfNeedSetTimeout(t, postRequest);
        return postRequest;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public <T extends BaseRequest> EventSource startSseRequest(String str, String str2, T t, Map<String, String> map, EventSourceListener eventSourceListener) {
        LogUtil.i(TAG, "[startSseRequest]");
        String jsonString = getJsonString(t);
        Map<String, String> requestHeaders = getRequestHeaders(str);
        if (map != null) {
            requestHeaders.putAll(map);
        }
        return OkHttpService.getInstance().startEventStream(str, str2, jsonString, (long) t.getTimeout(), requestHeaders, eventSourceListener);
    }

    public <T extends BaseRequest> EventSource startSseRequestWithSign(String str, T t, TreeMap<String, String> treeMap, String str2, String str3, EventSourceListener eventSourceListener) {
        LogUtil.i(TAG, "[startSseWithSign]");
        String jsonString = getJsonString(t);
        return OkHttpService.getInstance().startEventStream(str, SignUtils.getCompleteUrl(System.currentTimeMillis(), RandomIdUtils.random4(), str2, str3, "POST", treeMap, jsonString, this.appId, this.appKey), jsonString, (long) t.getTimeout(), getRequestHeaders(str), eventSourceListener);
    }

    public void initConfig(Context context, EncryptConfig encryptConfig, OdinHeaderConfig odinHeaderConfig, String str, String str2) {
        LogUtil.i(TAG, "initConfig start");
        StdidUtil.initContext(context);
        AIEncryptUtils.initEncrypt(encryptConfig);
        this.odinHeaderTools.init(odinHeaderConfig);
        this.appId = str;
        this.appKey = str2;
        LogUtil.i(TAG, "initConfig end");
    }

    public <T> Call postRequest(String str, T t, String str2, Map<String, String> map, HttpResultCallback httpResultCallback) {
        LogUtil.i(TAG, "[sendHttpRequestByPost]");
        String jsonString = getJsonString(t);
        Map<String, String> requestHeaders = getRequestHeaders(str);
        if (map != null) {
            requestHeaders.putAll(map);
        }
        Call postRequest = OkHttpService.getInstance().postRequest(str, str2, jsonString, requestHeaders, httpResultCallback);
        checkIfNeedSetTimeout(t, postRequest);
        return postRequest;
    }

    public <T> Call postRequestData(String str, T t, String str2, Map<String, String> map, HttpDataCallback httpDataCallback) {
        LogUtil.i(TAG, "[sendHttpRequestByPostRequestData]");
        String jsonString = getJsonString(t);
        Map<String, String> requestHeaders = getRequestHeaders(str);
        if (map != null) {
            requestHeaders.putAll(map);
        }
        Call postRequestData = OkHttpService.getInstance().postRequestData(str, str2, jsonString, requestHeaders, httpDataCallback);
        checkIfNeedSetTimeout(t, postRequestData);
        return postRequestData;
    }

    public <T extends BaseRequest> EventSource startSseRequest(String str, String str2, T t, EventSourceListener eventSourceListener) {
        return startSseRequest(str, str2, t, null, eventSourceListener);
    }
}
