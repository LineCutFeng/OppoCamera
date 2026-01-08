package com.platform.usercenter.jsbridge;

import android.text.TextUtils;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.platform.usercenter.tools.log.UCLogUtil;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class JsCallback {
    private static final String CALLBACK_JS_FORMAT = "javascript:RainbowBridge.onComplete(%s,%s);";
    private String mPort;
    private WeakReference<WebView> mWebViewWeakRef;

    /* loaded from: classes4.dex */
    public static class JsCallbackException extends Exception {
        public JsCallbackException(String str) {
            super(str);
        }
    }

    private JsCallback(WebView webView, String str) {
        this.mWebViewWeakRef = new WeakReference<>(webView);
        this.mPort = str;
    }

    public static void invokeJsCallback(JsCallback jsCallback, boolean z, JSONObject jSONObject, String str) {
        if (jsCallback != null) {
            try {
                jsCallback.call(z, jSONObject, str);
            } catch (JsCallbackException e) {
                UCLogUtil.e(e);
            }
        }
    }

    public static JsCallback newInstance(WebView webView, String str) {
        return new JsCallback(webView, str);
    }

    public void call(boolean z, JSONObject jSONObject, String str) {
        WebView webView = this.mWebViewWeakRef.get();
        if (webView != null) {
            sendJSCallback(z, jSONObject, str, webView);
            return;
        }
        throw new JsCallbackException("The WebView related to the JsCallback has been recycled!");
    }

    public void sendJSCallback(boolean z, JSONObject jSONObject, String str, final WebView webView) {
        int i;
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (z) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            jSONObject3.put("code", i);
            if (!TextUtils.isEmpty(str)) {
                jSONObject3.put(NotificationCompat.CATEGORY_MESSAGE, str);
            } else {
                jSONObject3.put(NotificationCompat.CATEGORY_MESSAGE, "");
            }
            jSONObject2.put("status", jSONObject3);
            if (jSONObject != null) {
                jSONObject2.put("data", jSONObject);
            }
        } catch (JSONException e) {
            UCLogUtil.e(e);
        }
        final String format = String.format(Locale.US, CALLBACK_JS_FORMAT, this.mPort, jSONObject2.toString());
        if (AsyncTaskExecutor.isMainThread()) {
            webView.evaluateJavascript(format, null);
        } else {
            AsyncTaskExecutor.runOnMainThread(new Runnable() { // from class: com.platform.usercenter.jsbridge.JsCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    webView.evaluateJavascript(format, null);
                }
            });
        }
    }
}
