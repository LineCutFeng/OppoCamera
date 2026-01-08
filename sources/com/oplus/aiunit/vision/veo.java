package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import androidx.webkit.ProxyConfig;
import androidx.window.embedding.ActivityEmbeddingController;
import com.customer.feedback.sdk.activity.FeedbackActivity;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.log.CustomerLogCallback;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.customer.feedback.sdk.util.UploadListener;
import com.customer.feedback.sdk.widget.ContainerView;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import feedbackg.feedbackh;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class veo {
    public static UploadListener c;
    public static gt7 d;
    public static String e;

    /* renamed from: a  reason: collision with root package name */
    public final Activity f11214a;
    public final ContainerView b;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            veo.this.f11214a.onBackPressed();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f11216a;

        public b(boolean z) {
            this.f11216a = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((FeedbackActivity) veo.this.f11214a).onHomePage(this.f11216a);
        }
    }

    public veo(Activity activity, ContainerView containerView) {
        this.f11214a = activity;
        this.b = containerView;
    }

    @JavascriptInterface
    public void callDialer(String str) {
        Activity activity = this.f11214a;
        if (activity != null && !TextUtils.isEmpty(str)) {
            activity.runOnUiThread(new xr3(5, this, str));
        }
    }

    @JavascriptInterface
    public void dismissLoading() {
        Activity activity = this.f11214a;
        if (activity != null) {
            LogUtil.d("HeaderInterface", "dismissLoading");
            FeedbackActivity feedbackActivity = (FeedbackActivity) activity;
            if (!feedbackActivity.isLoadFailedState()) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                feedbackActivity.getHandler().sendMessage(obtain);
            }
        }
    }

    @JavascriptInterface
    public void enableStatusBarPadding(boolean z) {
        LogUtil.d("HeaderInterface", "enableStatusBarPadding: " + z);
        Activity activity = this.f11214a;
        if (activity instanceof FeedbackActivity) {
            activity.runOnUiThread(new cyc(1, this, z));
        }
    }

    @JavascriptInterface
    public void fbLog(String str) {
        LogUtil.d("HeaderInterface", str);
    }

    @JavascriptInterface
    public void finishActivity() {
        LogUtil.d("HeaderInterface", "finishActivity");
        Activity activity = this.f11214a;
        if (activity != null) {
            activity.finish();
        }
    }

    @JavascriptInterface
    public String getH5NightBg() {
        LogUtil.d("HeaderInterface", "getH5NightBg");
        Context context = feedbacka.f1359feedbackf;
        StringBuilder sb = new StringBuilder();
        float[] fArr = feedbacka.feedbacku;
        sb.append(fArr[0] * 255.0f);
        sb.append(",");
        sb.append(fArr[1] * 255.0f);
        sb.append(",");
        sb.append(fArr[2] * 255.0f);
        return sb.toString();
    }

    @JavascriptInterface
    public String getHeader() {
        LogUtil.d("HeaderInterface", "getHeader");
        Map<String, String> header = HeaderInfoHelper.getHeader(this.f11214a.getApplicationContext());
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : header.keySet()) {
            String str2 = header.get(str);
            if (z) {
                sb.append(str + "=" + str2);
                z = false;
            } else if (str2 != null) {
                sb.append(BuildHeader.CONNECT_CHAR + str + "=" + str2);
            } else {
                sb.append(BuildHeader.CONNECT_CHAR + str + "=");
            }
        }
        return sb.toString();
    }

    @JavascriptInterface
    public boolean getLogReminder() {
        LogUtil.d("HeaderInterface", "getLogReminder");
        return feedbacka.feedbackv;
    }

    @JavascriptInterface
    public int getNavigationBarHeight() {
        LogUtil.d("HeaderInterface", "getNavigationBarHeight");
        return seo.g(this.f11214a);
    }

    @JavascriptInterface
    public int getNavigationBarHeightDp() {
        LogUtil.d("HeaderInterface", "getNavigationBarHeightDp");
        Activity activity = this.f11214a;
        float g = (float) seo.g(activity);
        String str = meo.f7154a;
        if (activity == null) {
            return 0;
        }
        return (int) ((g / activity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    @JavascriptInterface
    public String getNetType() {
        LogUtil.d("HeaderInterface", "getNetType");
        return HeaderInfoHelper.getNetType(this.f11214a);
    }

    @JavascriptInterface
    public boolean getNightMode() {
        LogUtil.d("HeaderInterface", "getNightMode");
        return seo.j();
    }

    @JavascriptInterface
    public int getStatusBarHeightDp() {
        int i;
        Activity activity = this.f11214a;
        float i2 = (float) seo.i(activity);
        String str = meo.f7154a;
        if (activity == null) {
            i = 0;
        } else {
            i = (int) ((i2 / activity.getResources().getDisplayMetrics().density) + 0.5f);
        }
        LogUtil.d("HeaderInterface", "getStatusBarHeightDp: " + i);
        return i;
    }

    @JavascriptInterface
    public String getThemeColor() {
        int i;
        LogUtil.d("HeaderInterface", "getThemeColor");
        Context context = feedbacka.f1359feedbackf;
        if (!seo.j() || feedbacka.feedbacky == -1) {
            LogUtil.d("FeedbackHelper", "in LightMode, use themeColor: " + feedbacka.feedbackx);
            i = feedbacka.feedbackx;
        } else {
            LogUtil.d("FeedbackHelper", "in NightMode, use DarkThemeColor: " + feedbacka.feedbacky);
            i = feedbacka.feedbacky;
        }
        int i2 = (16711680 & i) >> 16;
        int i3 = (65280 & i) >> 8;
        int i4 = i & 255;
        if (i == -1) {
            return "0";
        }
        return i2 + "," + i3 + "," + i4;
    }

    @JavascriptInterface
    public String getToken() {
        LogUtil.d("HeaderInterface", "getToken");
        return feedbacka.feedbackr;
    }

    @JavascriptInterface
    public void goNoticePageDirect(boolean z) {
        LogUtil.d("HeaderInterface", "goNoticePageDirect");
        ((FeedbackActivity) this.f11214a).setGoNoticePageDirect(z);
    }

    @JavascriptInterface
    public void h5Callback(int i, String str, String str2) {
        Activity activity;
        LogUtil.d("HeaderInterface", "h5Callback: " + i);
        if (i == 1) {
            StringBuilder b2 = s13.b("performH5CallbackForOnlineCodeTokenError, code=", i, ", msg=", str, ", data=");
            b2.append(str2);
            LogUtil.d("HeaderInterface", b2.toString());
            if (TextUtils.isEmpty(str2) && (activity = this.f11214a) != null) {
                ((FeedbackActivity) activity).waitForToken();
            }
            gt7 gt7 = d;
            if (gt7 != null) {
                gt7.callback(i, str, str2);
            }
        } else if (i == 2 || i == 3) {
            StringBuilder b3 = s13.b("performH5Callback, code=", i, ", msg=", str, ", data=");
            b3.append(str2);
            LogUtil.d("HeaderInterface", b3.toString());
            gt7 gt72 = d;
            if (gt72 != null) {
                gt72.callback(i, str, str2);
            }
        } else if (i == 4) {
            StringBuilder b4 = s13.b("performH5CallbackForSelfService, code=", i, ", msg=", str, ", data=");
            b4.append(str2);
            LogUtil.d("HeaderInterface", b4.toString());
            if (feedbacka.feedbackz) {
                gt7 gt73 = d;
                if (gt73 != null) {
                    gt73.callback(i, str, str2);
                    return;
                }
                return;
            }
            try {
                toNoticePage((String) new JSONObject(str2).get("link"));
            } catch (JSONException e2) {
                LogUtil.e("HeaderInterface", "performH5CallbackForSelfService", e2);
            }
        } else if (i != 5) {
            gt7 gt74 = d;
            if (gt74 != null) {
                gt74.callback(i, str, str2);
            }
        } else {
            StringBuilder b5 = s13.b("performH5CallbackForOnlineService, code=", i, ", msg=", str, ", data=");
            b5.append(str2);
            LogUtil.d("HeaderInterface", b5.toString());
            if (feedbacka.f1358a) {
                gt7 gt75 = d;
                if (gt75 != null) {
                    gt75.callback(i, str, str2);
                    return;
                }
                return;
            }
            try {
                toNoticePage((String) new JSONObject(str2).get("link"));
            } catch (JSONException e3) {
                LogUtil.e("HeaderInterface", "performH5CallbackForOnlineService", e3);
            }
        }
    }

    @JavascriptInterface
    public void hideInputMethod() {
        LogUtil.d("HeaderInterface", "hideInputMethod");
        Activity activity = this.f11214a;
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus != null && inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    @JavascriptInterface
    public boolean isActivityEmbedded() {
        boolean z;
        Activity activity;
        boolean z2 = false;
        if (Build.VERSION.SDK_INT >= 36) {
            z = true;
        } else {
            z = false;
        }
        if (z && (activity = this.f11214a) != null) {
            z2 = ActivityEmbeddingController.getInstance(activity).isActivityEmbedded(activity);
        }
        LogUtil.d("HeaderInterface", "isActivityEmbedded: " + z2);
        return z2;
    }

    @JavascriptInterface
    public boolean isGestureNavMode() {
        LogUtil.d("HeaderInterface", "isGestureNavMode");
        return seo.k(this.f11214a);
    }

    @JavascriptInterface
    public boolean isNeedMinusGestureBarHeight() {
        LogUtil.d("HeaderInterface", "isNeedMinusGestureBarHeight");
        return true;
    }

    @JavascriptInterface
    public boolean isTaskBarShowInApp() {
        LogUtil.d("HeaderInterface", "isTaskBarShowInApp");
        if (Settings.System.getInt(this.f11214a.getContentResolver(), "enable_launcher_taskbar", 0) == 1) {
            return true;
        }
        return false;
    }

    @JavascriptInterface
    public void notifyRequestServer(String str) {
        LogUtil.d("HeaderInterface", "notifyRequestServer");
        if (TextUtils.isEmpty(str)) {
            LogUtil.w("HeaderInterface", "json is null");
            return;
        }
        try {
            feedbackh.a(new JSONObject(str));
        } catch (JSONException unused) {
            LogUtil.e("HeaderInterface", "json is invalid: " + str);
        }
    }

    @JavascriptInterface
    public void onHomePage(boolean z) {
        LogUtil.d("HeaderInterface", "onHomePage->" + z);
        try {
            Activity activity = this.f11214a;
            if (activity instanceof FeedbackActivity) {
                activity.runOnUiThread(new b(z));
            }
        } catch (Exception e2) {
            LogUtil.e("HeaderInterface", "exceptionInfo：" + e2);
        }
    }

    @JavascriptInterface
    public void onKeyBackPress() {
        LogUtil.d("HeaderInterface", "onKeyBackPress");
        try {
            this.f11214a.runOnUiThread(new a());
        } catch (Exception e2) {
            LogUtil.e("HeaderInterface", "exceptionInfo：" + e2);
        }
    }

    @JavascriptInterface
    public void sendLog(String str) {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        LogUtil.d("HeaderInterface", "sendLog");
        String str2 = "";
        if (!TextUtils.isEmpty(str)) {
            try {
                str2 = new JSONObject(str).getString("fid");
            } catch (Exception e2) {
                LogUtil.e("JsonParser", "exceptionInfo：" + e2);
            }
        }
        e = str2;
        if (!TextUtils.isEmpty(str2)) {
            CustomerLogCallback customerLogCallback = feedbacka.feedbackt;
            if (customerLogCallback != null) {
                LogUtil.d("HeaderInterface", "customerLogCallback.startUploadCustomerLog()");
                customerLogCallback.startUploadCustomerLog();
            } else {
                new Thread(new bfo(new cfo(this.f11214a.getApplicationContext()), e)).start();
            }
        }
        boolean z8 = true;
        if (c != null) {
            LogUtil.d("HeaderInterface", "sendLog , sUploadListener.onUploaded");
            c.onUploaded(true);
        }
        if (!xeo.a()) {
            LogUtil.d("LogKitUtil", "Not SupportLogKit");
        } else if (str != null) {
            try {
                Result.Companion companion = Result.Companion;
                JSONObject jSONObject = new JSONObject(str);
                Bundle bundle = new Bundle();
                bundle.putString("eventName", "collectLitLog");
                String optString = jSONObject.optString("fid");
                StringBuilder sb = new StringBuilder("feedbackId: ");
                Intrinsics.checkNotNullExpressionValue(optString, "feedbackId");
                if (optString.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                LogUtil.d("LogKitUtil", sb.toString());
                if (optString.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    bundle.putString("feedbackId", optString);
                }
                String optString2 = jSONObject.optString("errorType");
                StringBuilder sb2 = new StringBuilder("errorType: ");
                Intrinsics.checkNotNullExpressionValue(optString2, "errorType");
                if (optString2.length() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                sb2.append(z3);
                LogUtil.d("LogKitUtil", sb2.toString());
                if (optString2.length() > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    bundle.putString("errorTypeStr", optString2);
                }
                String optString3 = jSONObject.optString("description");
                StringBuilder sb3 = new StringBuilder("description: ");
                Intrinsics.checkNotNullExpressionValue(optString3, "description");
                if (optString3.length() > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                sb3.append(z5);
                LogUtil.d("LogKitUtil", sb3.toString());
                if (optString3.length() > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    bundle.putString("description", optString3);
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("attachmentList");
                if (optJSONArray != null) {
                    Intrinsics.checkNotNullExpressionValue(optJSONArray, "attachmentList");
                    ArrayList<String> arrayList = new ArrayList<>();
                    int length = optJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        arrayList.add(optJSONArray.optString(i));
                    }
                    LogUtil.d("LogKitUtil", "attachments: " + arrayList.size());
                    bundle.putStringArrayList("attachmentList", arrayList);
                }
                String optString4 = jSONObject.optString("contactInfo");
                StringBuilder sb4 = new StringBuilder();
                sb4.append("contactInfo: ");
                Intrinsics.checkNotNullExpressionValue(optString4, "contactInfo");
                if (optString4.length() > 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                sb4.append(z7);
                LogUtil.d("LogKitUtil", sb4.toString());
                if (optString4.length() <= 0) {
                    z8 = false;
                }
                if (z8) {
                    bundle.putString("contactInfo", optString4);
                }
                xeo.b(bundle);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r14 = Result.m102exceptionOrNullimpl(obj);
            if (r14 != null) {
                LogUtil.e("LogKitUtil", "sendLog error:" + r14.getMessage());
            }
            Result.m98boximpl(obj);
        }
    }

    @JavascriptInterface
    public void setStatusAndNavColor(String str, String str2, String str3, String str4) {
        StringBuilder a2 = xdo.a("h5 setStatusAndNavColor: ", str, ", ", str2, ", ");
        a2.append(str3);
        a2.append(", ");
        a2.append(str4);
        LogUtil.d("HeaderInterface", a2.toString());
        int parseColor = Color.parseColor(str);
        int parseColor2 = Color.parseColor(str2);
        int parseColor3 = Color.parseColor(str3);
        int parseColor4 = Color.parseColor(str4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(Integer.valueOf(parseColor));
        arrayList.add(Integer.valueOf(parseColor2));
        arrayList.add(Integer.valueOf(parseColor3));
        arrayList.add(Integer.valueOf(parseColor4));
        Activity activity = this.f11214a;
        if (activity != null) {
            FeedbackActivity feedbackActivity = (FeedbackActivity) activity;
            feedbackActivity.runOnUiThread(new Runnable(feedbackActivity, arrayList) { // from class: com.oplus.aiunit.vision.ueo
                public final /* synthetic */ FeedbackActivity b;
                public final /* synthetic */ ArrayList c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    veo veo = veo.this;
                    veo.getClass();
                    this.b.setStatusBarAndNav(seo.j(), this.c, veo.b);
                }
            });
            return;
        }
        LogUtil.e("HeaderInterface", "setStatusAndNavColor mActivity is null");
    }

    @JavascriptInterface
    public void showInputMethod() {
        LogUtil.d("HeaderInterface", "showInputMethod");
        Activity activity = this.f11214a;
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(activity.getCurrentFocus(), 0);
        }
    }

    @JavascriptInterface
    public void showLoading() {
        Activity activity = this.f11214a;
        if (activity != null) {
            LogUtil.d("HeaderInterface", "showLoading");
            Message obtain = Message.obtain();
            obtain.what = 0;
            ((FeedbackActivity) activity).getHandler().sendMessage(obtain);
        }
    }

    @JavascriptInterface
    public void showToast(String str) {
        LogUtil.d("HeaderInterface", " showToast " + str);
        Context applicationContext = this.f11214a.getApplicationContext();
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        Toast toast = ita.c;
        if (toast != null) {
            toast.cancel();
        }
        Toast makeText = Toast.makeText(applicationContext.getApplicationContext(), str, 0);
        ita.c = makeText;
        if (makeText != null) {
            makeText.show();
        }
    }

    @JavascriptInterface
    @SuppressLint({"UnsafeImplicitIntentLaunch"})
    public void toNoticePage(String str) {
        boolean z;
        LogUtil.d("HeaderInterface", "toNoticePage -> " + str);
        Activity activity = this.f11214a;
        if (activity != null) {
            FeedbackActivity feedbackActivity = (FeedbackActivity) activity;
            if (!TextUtils.isEmpty(str) && (str.startsWith(ProxyConfig.MATCH_HTTPS) || str.startsWith(ProxyConfig.MATCH_HTTP) || str.startsWith("file://"))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                feedbackActivity.jumpToNoticePage(str);
                return;
            }
            try {
                feedbackActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception e2) {
                LogUtil.e("HeaderInterface", "toNoticePage :" + e2);
            }
        }
    }
}
