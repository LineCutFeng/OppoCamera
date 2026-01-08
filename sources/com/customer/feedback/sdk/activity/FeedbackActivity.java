package com.customer.feedback.sdk.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.JavascriptInterface;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import androidx.annotation.Keep;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import com.customer.feedback.sdk.FeedbackThirdWebManager;
import com.customer.feedback.sdk.R;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.model.RequestData;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.customer.feedback.sdk.util.LogUtil;
import com.customer.feedback.sdk.util.NetworkUtil;
import com.customer.feedback.sdk.widget.ContainerView;
import com.oplus.aiunit.vision.c31;
import com.oplus.aiunit.vision.ffo;
import com.oplus.aiunit.vision.fhe;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.leo;
import com.oplus.aiunit.vision.neo;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.qeo;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.seo;
import com.oplus.aiunit.vision.ss7;
import com.oplus.aiunit.vision.ts7;
import com.oplus.aiunit.vision.us7;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.veo;
import com.oplus.aiunit.vision.vs7;
import com.oplus.aiunit.vision.x4i;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

@Keep
/* loaded from: classes5.dex */
public class FeedbackActivity extends Activity {
    public static final int BACK_BY_H5;
    private static final long DELAY_MILLIS;
    public static String FEEDBACK_URL;
    private static final int GET_DONE;
    public static String INDEX_URL;
    private static final String JS_ANDROID_FEEDBACK;
    private static final String NATIVE_ERR_URL;
    public static final int QUERY_QUE_NUM;
    private static final int REQUESTCODE_FILECHOOSER;
    private static final int REQUESTCODE_SHOW_FILECHOOSER;
    private static final int REQUESTCODE_SHOW_NOTICE_FILECHOOSER;
    public static final int SHOW_NO_NETWORK;
    private static final int SYSTEM_FOLDING_MODE_CLOSE;
    private static final String SYSTEM_FOLDING_MODE_KEYS;
    private static final int SYSTEM_FOLDING_MODE_OPEN;
    public static final String TAG;
    public static final int TO_NOTICE_PAGE;
    private static final int TYPE_REQUEST_IMAGE_BEHAVIOR;
    private static final int TYPE_REQUEST_INTERNET_BEHAVIOR;
    public static String sAppVersion;
    private int darkBgColor;
    private boolean isQueryNumber;
    private Context mApplicationContext;
    private FrameLayout mContainer;
    private ContainerView mContainerView;
    private String mFailingUrl;
    private ValueCallback<Uri[]> mFilePaths;
    private feedbacka.feedbackc mImageAccessAgreeStatusListener;
    private boolean mIsNightMode;
    private int mLightColor;
    private feedbacka.feedbackd mNetworkStatusListener;
    private ContainerView mNoticeContainerView;
    private ValueCallback<Uri[]> mNoticeFilePaths;
    private String mNoticeUrl;
    private OnBackInvokedCallback mOnBackInvokedCallback;
    private leo mPrivacyBehaviorAgreeDialog;
    private boolean mRedirect;
    private leo mSslErrorDialog;
    private String mTargetPage;
    private ffo mThirdWebJsInterface;
    private ValueCallback<Uri> mUploadMessage;
    private boolean mWebViewIsStarted;
    private WebView noticeWebView;
    private boolean openFeedbackRedirect;
    private Map<String, String> requestHeaderMap;
    private WebSettings webSettings;
    private WebView webView;
    private boolean onBackPressedAtShowWrong = false;
    private boolean whenDoWebviewGoback = false;
    private Handler handler = new feedbackq(this, 0);
    private boolean mGoneNoticePageDirect = false;
    private boolean isH5HomePage = true;
    private boolean mWaitForToken = false;
    private ContentObserver mFoldingScreenObserver = new feedbackh();
    private feedbacka.feedbacke mOnTokenChangedListener = new feedbacki();
    private WebChromeClient mWebChromeClient = new feedbackk();
    private boolean loadFailedState = false;
    private WebViewClient mWebViewClient = new feedbackl();
    private boolean[] trigBooleanTag = new boolean[2];
    private boolean loadFailForNoNetwork = false;
    private final String CUSTOMER_CENTER_JS_NAME = "HeytapTheme";

    /* loaded from: classes5.dex */
    public class feedbacka implements leo.b {
        public feedbacka() {
            FeedbackActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.leo.b
        public final void feedbacka() {
            if (FeedbackActivity.this.mContainerView != null) {
                FeedbackActivity.this.mContainerView.feedbacka(1);
            }
            if (FeedbackActivity.this.mNetworkStatusListener != null) {
                FeedbackActivity.this.mNetworkStatusListener.returnNetworkStatus(false);
            }
            if (FeedbackActivity.this.mImageAccessAgreeStatusListener != null) {
                FeedbackActivity.this.mImageAccessAgreeStatusListener.feedbacka(false);
            }
            FeedbackActivity.this.finish();
            FeedbackActivity.this.mNetworkStatusListener = null;
            FeedbackActivity.this.mImageAccessAgreeStatusListener = null;
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackb implements leo.c {
        public feedbackb() {
            FeedbackActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.leo.c
        public final void feedbacka() {
            SharedPreferences sharedPreferences;
            SharedPreferences.Editor edit;
            SharedPreferences.Editor putBoolean;
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            if (feedbackActivity != null) {
                sharedPreferences = feedbackActivity.getSharedPreferences("feedback_sp", 0);
            } else {
                sharedPreferences = null;
            }
            if (!(sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putBoolean = edit.putBoolean("key_privacy_behavior_agree", true)) == null)) {
                putBoolean.apply();
            }
            if (FeedbackActivity.this.mNetworkStatusListener != null) {
                FeedbackActivity.this.mNetworkStatusListener.returnNetworkStatus(true);
            }
            if (FeedbackActivity.this.mImageAccessAgreeStatusListener != null) {
                FeedbackActivity.this.mImageAccessAgreeStatusListener.feedbacka(true);
            }
            FeedbackActivity.this.init();
            FeedbackActivity.this.mNetworkStatusListener = null;
            FeedbackActivity.this.mImageAccessAgreeStatusListener = null;
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackc implements Runnable {
        public final /* synthetic */ Context feedbacka;
        public final /* synthetic */ Handler feedbackb;

        public feedbackc(Context context, Handler handler) {
            this.feedbacka = context;
            this.feedbackb = handler;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: SSATransform
            jadx.core.utils.exceptions.JadxRuntimeException: Not initialized variable reg: 3, insn: 0x0177: MOVE  (r6 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:43:0x0177
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVarsInBlock(SSATransform.java:171)
            	at jadx.core.dex.visitors.ssa.SSATransform.renameVariables(SSATransform.java:143)
            	at jadx.core.dex.visitors.ssa.SSATransform.process(SSATransform.java:60)
            	at jadx.core.dex.visitors.ssa.SSATransform.visit(SSATransform.java:41)
            */
        @Override // java.lang.Runnable
        public final void run() {
            /*
            // Method dump skipped, instructions count: 383
            */
            throw new UnsupportedOperationException("Method not decompiled: com.customer.feedback.sdk.activity.FeedbackActivity.feedbackc.run():void");
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackd {
        public feedbackd() {
            FeedbackActivity.this = r1;
        }

        @JavascriptInterface
        public String isNight() {
            return FeedbackActivity.this.mIsNightMode + "";
        }
    }

    /* loaded from: classes5.dex */
    public class feedbacke implements View.OnClickListener {
        public feedbacke() {
            FeedbackActivity.this = r1;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FeedbackActivity.this.mNoticeContainerView.feedbacka(0);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.setNavigationColor(feedbackActivity.mNoticeContainerView);
            String url = FeedbackActivity.this.noticeWebView.getUrl();
            if (!TextUtils.isEmpty(url)) {
                FeedbackActivity.this.noticeWebView.loadUrl(url);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackf extends WebViewClient {
        public feedbackf() {
            FeedbackActivity.this = r1;
        }

        public /* synthetic */ void feedbacka() {
            if (FeedbackActivity.this.mNoticeContainerView != null) {
                FeedbackActivity.this.mNoticeContainerView.feedbacka(1);
            }
        }

        @Override // android.webkit.WebViewClient
        public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
            super.doUpdateVisitedHistory(webView, str, z);
            FeedbackActivity.this.updateOnBackInvoked();
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            FeedbackActivity.LogUtil("Notice onPageFinished,loadFailForNoNetwork=" + FeedbackActivity.this.loadFailForNoNetwork + ",progress=" + webView.getProgress());
            super.onPageFinished(webView, str);
            if (FeedbackActivity.this.loadFailForNoNetwork) {
                LogUtil.e(FeedbackActivity.TAG, "Notice onPageFinished, loadFailForNoNetwork is true");
                FeedbackActivity.this.mNoticeContainerView.feedbacka(2);
                FeedbackActivity feedbackActivity = FeedbackActivity.this;
                feedbackActivity.setNavigationColor(feedbackActivity.mNoticeContainerView);
            } else if (webView.getProgress() != 100) {
            } else {
                if (FeedbackActivity.this.mNoticeContainerView == null) {
                    LogUtil.e(FeedbackActivity.TAG, "Notice onPageFinished, mNoticeContainerView is null");
                } else {
                    FeedbackActivity.this.mNoticeContainerView.postDelayed(new c31(this, 1), 100);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            FeedbackActivity.LogUtil("Notice onPageStarted=" + str);
            super.onPageStarted(webView, str, bitmap);
            FeedbackActivity.this.loadFailForNoNetwork = false;
            Arrays.fill(FeedbackActivity.this.trigBooleanTag, false);
            FeedbackActivity.this.trigBooleanTag[0] = true;
            FeedbackActivity.this.mNoticeContainerView.feedbacka(0);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.setNavigationColor(feedbackActivity.mNoticeContainerView);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            StringBuilder b = s13.b("Notice onReceivedError,errorCode:", i, " ;description:", str, ";failingData=");
            b.append(str2);
            FeedbackActivity.LogUtil(b.toString());
            FeedbackActivity.this.showErrorPage();
        }

        @Override // android.webkit.WebViewClient
        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (FeedbackActivity.this.noticeWebView == null) {
                return false;
            }
            ((ViewGroup) FeedbackActivity.this.noticeWebView.getParent()).removeView(FeedbackActivity.this.noticeWebView);
            FeedbackActivity.this.noticeWebView.destroy();
            FeedbackActivity.this.noticeWebView = null;
            return true;
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            FeedbackActivity.LogUtil("Notice shouldOverrideUrlLoading=" + str);
            if (str.startsWith("http://") || str.startsWith("https://")) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (str.startsWith("fat://fb/main")) {
                    intent.setPackage(FeedbackActivity.this.getPackageName());
                } else {
                    intent.addFlags(268435456);
                }
                FeedbackActivity.this.startActivity(intent);
                return true;
            } catch (Exception e) {
                LogUtil.e(FeedbackActivity.TAG, "shouldOverrideUrlLoading: " + e.getMessage());
                return true;
            }
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackh extends ContentObserver {
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public feedbackh() {
            super(null);
            FeedbackActivity.this = r1;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            FeedbackActivity.this.setScreenOrientationByConfig();
        }
    }

    /* loaded from: classes5.dex */
    public class feedbacki implements feedbacka.feedbacke {
        public feedbacki() {
            FeedbackActivity.this = r1;
        }

        public final void feedbacka(String str) {
            if (!FeedbackActivity.this.mWaitForToken) {
                return;
            }
            if (!TextUtils.isEmpty(str)) {
                LogUtil.i(FeedbackActivity.TAG, "onTokenChanged goAhead");
                FeedbackActivity.this.webView.evaluateJavascript("javascript:goAhead()", null);
                FeedbackActivity.this.mWaitForToken = false;
                return;
            }
            LogUtil.w(FeedbackActivity.TAG, "direct -> " + FeedbackActivity.this.mGoneNoticePageDirect);
            if (FeedbackActivity.this.mGoneNoticePageDirect) {
                FeedbackActivity.this.finish();
            }
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackj implements View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            return true;
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackl extends WebViewClient {
        public feedbackl() {
            FeedbackActivity.this = r1;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            FeedbackActivity.LogUtil("onPageFinished");
            super.onPageFinished(webView, str);
            if (FeedbackActivity.this.loadFailedState || FeedbackActivity.this.onBackPressedAtShowWrong) {
                FeedbackActivity.this.loadFailedState = false;
                if (FeedbackActivity.this.onBackPressedAtShowWrong) {
                    FeedbackActivity.this.mContainerView.feedbacka(1);
                    FeedbackActivity.this.onBackPressedAtShowWrong = false;
                }
            } else if (FeedbackActivity.this.mWebViewIsStarted) {
                FeedbackActivity.this.mWebViewIsStarted = false;
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            FeedbackActivity.LogUtil("onPageStarted url=" + str);
            webView.resumeTimers();
            FeedbackActivity.this.mWebViewIsStarted = true;
            if (FeedbackActivity.this.whenDoWebviewGoback) {
                FeedbackActivity.this.whenDoWebviewGoback = false;
                if (FeedbackActivity.this.onBackPressedAtShowWrong) {
                    FeedbackActivity.this.mContainerView.feedbacka(0);
                    FeedbackActivity feedbackActivity = FeedbackActivity.this;
                    feedbackActivity.setNavigationColor(feedbackActivity.mContainerView);
                    return;
                }
                return;
            }
            FeedbackActivity.this.mContainerView.feedbacka(0);
            FeedbackActivity feedbackActivity2 = FeedbackActivity.this;
            feedbackActivity2.setNavigationColor(feedbackActivity2.mContainerView);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            FeedbackActivity.LogUtil("onReceivedError,errcode=" + i + " description=" + str);
            FeedbackActivity.this.mFailingUrl = str2;
            FeedbackActivity.this.loadFailedState = true;
            FeedbackActivity.this.handler.sendEmptyMessage(112);
        }

        @Override // android.webkit.WebViewClient
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            FeedbackActivity.this.mContainerView.feedbacka(2);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.setNavigationColor(feedbackActivity.mContainerView);
            FeedbackActivity.LogUtil("onReceivedSslError:" + sslError.toString());
            FeedbackActivity.this.loadFailedState = true;
            FeedbackActivity.this.sslReceivedErrorProcess(sslErrorHandler, false);
        }

        @Override // android.webkit.WebViewClient
        public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            if (FeedbackActivity.this.webView == null) {
                return false;
            }
            ((ViewGroup) FeedbackActivity.this.webView.getParent()).removeView(FeedbackActivity.this.webView);
            FeedbackActivity.this.webView.destroy();
            FeedbackActivity.this.webView = null;
            return true;
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            FeedbackActivity.LogUtil("shouldOverrideUrlLoading url=" + str);
            return false;
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackm implements leo.a {
        public feedbackm() {
            FeedbackActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.leo.a
        public final void feedbacka() {
            FeedbackActivity.this.finish();
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackn implements leo.b {
        public feedbackn() {
            FeedbackActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.leo.b
        public final void feedbacka() {
            FeedbackActivity.this.finish();
        }
    }

    /* loaded from: classes5.dex */
    public class feedbacko implements leo.c {
        public feedbacko() {
            FeedbackActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.leo.c
        public final void feedbacka() {
            FeedbackActivity.this.mContainerView.feedbacka(0);
            FeedbackActivity feedbackActivity = FeedbackActivity.this;
            feedbackActivity.setNavigationColor(feedbackActivity.mContainerView);
            FeedbackActivity.this.getHandler().sendEmptyMessageDelayed(112, 1000);
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackp implements leo.a {
        public feedbackp() {
            FeedbackActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.leo.a
        public final void feedbacka() {
            FeedbackActivity.this.finish();
        }
    }

    /* loaded from: classes5.dex */
    public static class feedbackq extends Handler {
        public final WeakReference<FeedbackActivity> feedbacka;

        public /* synthetic */ feedbackq(FeedbackActivity feedbackActivity, int i) {
            this(feedbackActivity);
        }

        public static /* synthetic */ void feedbacka(FeedbackActivity feedbackActivity, String str) {
            if ("FALSE".equalsIgnoreCase(str)) {
                if (!feedbackActivity.mRedirect) {
                    feedbackActivity.whenDoWebviewGoback = true;
                }
                if (feedbackActivity.getWebView() != null) {
                    feedbackActivity.getWebView().evaluateJavascript("javascript:h5Route()", null);
                } else {
                    LogUtil.e(FeedbackActivity.TAG, "onReceiveValue: webView is null!");
                }
            } else {
                feedbackActivity.finish();
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            WeakReference<FeedbackActivity> weakReference = this.feedbacka;
            if (weakReference != null && weakReference.get() != null) {
                FeedbackActivity feedbackActivity = this.feedbacka.get();
                if (i != 0) {
                    if (i != 1) {
                        if (i == 1010) {
                            feedbackActivity.findView();
                            feedbackActivity.setWebView();
                            feedbackActivity.setBrightness();
                            feedbackActivity.loadUrl();
                        } else if (i != 1011) {
                            switch (i) {
                                case 112:
                                    feedbackActivity.showNoNetworkView(feedbackActivity.getString(R.string.no_network_connect_str));
                                    return;
                                case 113:
                                    String str = (String) message.obj;
                                    if (feedbackActivity.mNoticeContainerView == null) {
                                        feedbackActivity.createNoticeWebView(str);
                                        if (!TextUtils.isEmpty(str)) {
                                            feedbackActivity.noticeWebView.loadUrl(str);
                                            if (!TextUtils.isEmpty(com.customer.feedback.sdk.feedbacka.feedbacka()) && !str.startsWith(com.customer.feedback.sdk.feedbacka.feedbacka())) {
                                                seo.e(seo.j(), feedbackActivity.noticeWebView);
                                            }
                                        }
                                        if (feedbackActivity.isGoNoticePageDirect()) {
                                            feedbackActivity.dismissContainerView();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                case 114:
                                    if (feedbackActivity.getWebView() != null) {
                                        feedbackActivity.getWebView().evaluateJavascript("javascript:isHome()", new vs7(feedbackActivity));
                                        return;
                                    }
                                    return;
                                default:
                                    return;
                            }
                        } else {
                            feedbackActivity.openFeedbackRedirect = !((Boolean) message.obj).booleanValue();
                            feedbackActivity.isQueryNumber = true;
                            feedbackActivity.sendMessage();
                            FeedbackActivity.LogUtil("openFeedbackRedirect=" + feedbackActivity.openFeedbackRedirect);
                            feedbackActivity.updateOnBackInvoked();
                        }
                    } else if (feedbackActivity != null && feedbackActivity.getContainerView() != null) {
                        feedbackActivity.getContainerView().feedbacka(1);
                    }
                } else if (feedbackActivity != null && feedbackActivity.getContainerView() != null) {
                    feedbackActivity.getContainerView().feedbacka(0);
                    feedbackActivity.setNavigationColor(feedbackActivity.getContainerView());
                }
            }
        }

        public feedbackq(FeedbackActivity feedbackActivity) {
            this.feedbacka = new WeakReference<>(feedbackActivity);
        }
    }

    public static void LogUtil(String str) {
        LogUtil.d(TAG, str);
    }

    public void backEvent() {
        String str;
        LogUtil.d(TAG, "backEvent");
        if (this.mGoneNoticePageDirect) {
            finish();
        }
        if (!noticeWebViewGoBack()) {
            try {
                WebView webView = this.webView;
                if (webView == null) {
                    str = "";
                } else {
                    str = webView.getUrl();
                }
                if (!TextUtils.isEmpty(str) && !NATIVE_ERR_URL.equalsIgnoreCase(str) && str.startsWith(INDEX_URL)) {
                    if (this.mContainerView.getCurrentShowViewType() == 2) {
                        this.onBackPressedAtShowWrong = true;
                    }
                    this.handler.sendEmptyMessage(114);
                    return;
                }
                if (hasWindowFocus()) {
                    super.onBackPressed();
                } else {
                    finish();
                }
            } catch (Exception e) {
                LogUtil.e(TAG, "exceptionInfo：" + e);
                finish();
            }
        }
    }

    private void cancelDialogs() {
        leo leo = this.mPrivacyBehaviorAgreeDialog;
        if (leo != null) {
            leo.cancel();
        }
        leo leo2 = this.mSslErrorDialog;
        if (leo2 != null) {
            leo2.cancel();
        }
    }

    private void changeDarkModel() {
        if (isOnlineCustomer()) {
            if (this.mIsNightMode) {
                this.noticeWebView.addJavascriptInterface(new feedbackd(), "HeytapTheme");
            } else {
                this.noticeWebView.removeJavascriptInterface("HeytapTheme");
            }
        }
    }

    public void createNoticeWebView(String str) {
        this.mNoticeUrl = str;
        if (this.noticeWebView != null) {
            destroyNoticeView();
        }
        ContainerView containerView = new ContainerView(this);
        this.mNoticeContainerView = containerView;
        containerView.setOnApplyWindowInsetsListener(new qeo(this, containerView, true));
        WebView contentView = this.mNoticeContainerView.getContentView();
        this.noticeWebView = contentView;
        setWebSetting(contentView.getSettings());
        this.mThirdWebJsInterface = new ffo();
        this.noticeWebView.getSettings().setDomStorageEnabled(com.customer.feedback.sdk.feedbacka.feedbackw);
        this.noticeWebView.setOverScrollMode(2);
        changeDarkModel();
        this.noticeWebView.addJavascriptInterface(new veo(this, this.mNoticeContainerView), JS_ANDROID_FEEDBACK);
        this.noticeWebView.addJavascriptInterface(this.mThirdWebJsInterface, FeedbackThirdWebManager.getInstance().getThirdWebInterfaceName());
        this.mNoticeContainerView.feedbackc(this.mIsNightMode);
        this.mNoticeContainerView.setBackClick(new us7(this, 0));
        this.mNoticeContainerView.setReloadListener(new feedbacke());
        this.noticeWebView.setWebViewClient(new feedbackf());
        this.noticeWebView.setWebChromeClient(new feedbackg());
        this.mContainer.addView(this.mNoticeContainerView, new FrameLayout.LayoutParams(-1, -1));
        updateOnBackInvoked();
    }

    private void destroyLeakReference() {
        this.webView = null;
        this.webSettings = null;
        this.mThirdWebJsInterface = null;
        this.mContainerView = null;
        this.mNetworkStatusListener = null;
    }

    private void destroyNoticeView() {
        WebView webView = this.noticeWebView;
        if (webView != null) {
            webView.clearFormData();
            this.noticeWebView.clearHistory();
            this.noticeWebView.clearFocus();
            this.noticeWebView.destroy();
            ContainerView containerView = this.mNoticeContainerView;
            if (containerView != null) {
                containerView.removeView(containerView.feedbackh);
                this.mContainer.removeView(this.mNoticeContainerView);
            }
            this.noticeWebView = null;
            this.mNoticeContainerView = null;
            this.mNoticeUrl = null;
        }
        updateOnBackInvoked();
    }

    public void findView() {
        WebView webView = this.webView;
        if (webView != null) {
            this.webSettings = webView.getSettings();
            this.requestHeaderMap = HeaderInfoHelper.getHeader(this.mApplicationContext);
        }
    }

    private void getFAQNum() {
        INDEX_URL = fhe.f4138a;
        FEEDBACK_URL = vdo.a(new StringBuilder(), fhe.f4138a, "/feedback?homeNull=true");
        newThreadExec(getApplicationContext(), getHandler());
    }

    public void init() {
        this.mContainerView.setVisibility(0);
        this.mContainerView.feedbacka(0);
        setNavigationColor(this.mContainerView);
        if (!NetworkUtil.hasNetworkConnect(this.mApplicationContext)) {
            this.handler.sendEmptyMessageDelayed(112, 1000);
            return;
        }
        initParam();
        getFAQNum();
    }

    private void initParam() {
        String str;
        String str2;
        Intent intent = getIntent();
        String str3 = "";
        try {
            str = intent.getStringExtra("AppCode");
        } catch (Exception e) {
            try {
                LogUtil.e("FbUtils", " getStringFromIntent error " + e.getMessage());
                str = str3;
            } catch (Exception e2) {
                e = e2;
                LogUtil.e(TAG, "exceptionInfo：" + e);
                str = str3;
                HeaderInfoHelper.setAppCode(str);
                LogUtil("initParam AppCode = " + str);
            }
        }
        try {
            this.mRedirect = seo.f(intent, "redirect_to_feedback");
            try {
                str2 = intent.getStringExtra("target_page");
            } catch (Exception e3) {
                LogUtil.e("FbUtils", " getStringFromIntent error " + e3.getMessage());
                str2 = str3;
            }
            this.mTargetPage = str2;
            try {
                str3 = intent.getStringExtra("intent_app_version");
            } catch (Exception e4) {
                LogUtil.e("FbUtils", " getStringFromIntent error " + e4.getMessage());
            }
            sAppVersion = str3;
            if (getIntent().getData() != null) {
                String queryParameter = getIntent().getData().getQueryParameter(TypedValues.AttributesType.S_TARGET);
                LogUtil.d(TAG, "targetPage -> " + queryParameter);
                if (RequestData.TYPE_FEEDBACK.equals(queryParameter)) {
                    this.mRedirect = true;
                    this.mTargetPage = "/feedback?homeNull=true&ignoreOnlineService=true";
                }
            }
        } catch (Exception e5) {
            e = e5;
            str3 = str;
            LogUtil.e(TAG, "exceptionInfo：" + e);
            str = str3;
            HeaderInfoHelper.setAppCode(str);
            LogUtil("initParam AppCode = " + str);
        }
        HeaderInfoHelper.setAppCode(str);
        LogUtil("initParam AppCode = " + str);
    }

    private boolean isKeyboardIsShowing() {
        int height = getWindow().getDecorView().getHeight();
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        if ((height * 2) / 3 > rect.bottom) {
            return true;
        }
        return false;
    }

    public boolean isOnlineCustomer() {
        if (TextUtils.isEmpty(this.mNoticeUrl) || TextUtils.isEmpty(com.customer.feedback.sdk.feedbacka.feedbacka()) || !this.mNoticeUrl.startsWith(com.customer.feedback.sdk.feedbacka.feedbacka())) {
            return false;
        }
        return true;
    }

    public /* synthetic */ void lambda$createNoticeWebView$2(View view) {
        onBackPressed();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        if (NetworkUtil.isMobileDataConnected(this.mApplicationContext) || NetworkUtil.isWifiConnected(this.mApplicationContext)) {
            this.loadFailedState = false;
            this.onBackPressedAtShowWrong = false;
        }
        init();
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        onBackPressed();
    }

    public void loadUrl() {
        LogUtil("mRedirect=" + this.mRedirect);
        if (seo.f(getIntent(), "fromNotification")) {
            String a2 = vdo.a(new StringBuilder(), fhe.f4138a, "/myFeedback?isFromNotification=true");
            WebView webView = this.webView;
            if (webView != null) {
                webView.loadUrl(a2, this.requestHeaderMap);
            }
        } else if (!this.mRedirect) {
            WebView webView2 = this.webView;
            if (webView2 != null) {
                webView2.loadUrl(INDEX_URL, this.requestHeaderMap);
            }
        } else if (this.webView != null) {
            String str = this.mTargetPage;
            if (TextUtils.isEmpty(str)) {
                str = "/feedback?homeNull=true";
            }
            String a3 = vdo.a(new StringBuilder(), fhe.f4138a, str);
            LogUtil.d(TAG, "redirect url -> " + a3);
            this.webView.loadUrl(a3, this.requestHeaderMap);
        }
    }

    private static void newThreadExec(Context context, Handler handler) {
        new Thread(new feedbackc(context, handler)).start();
    }

    private boolean noticeWebViewGoBack() {
        WebView webView = this.noticeWebView;
        if (webView == null) {
            return false;
        }
        if (webView.canGoBack()) {
            this.noticeWebView.goBack();
            return true;
        }
        destroyNoticeView();
        WebView webView2 = this.webView;
        if (webView2 == null) {
            return true;
        }
        webView2.evaluateJavascript("javascript:setGlobalLife('onResume')", null);
        return true;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(16:11|(13:41|13|20|(1:22)(2:23|(1:25))|26|(1:28)|29|(1:31)|32|(1:34)|35|(1:37)|38)|16|43|17|20|(0)(0)|26|(0)|29|(0)|32|(0)|35|(0)|38) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0065, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0066, code lost:
        com.customer.feedback.sdk.util.LogUtil.e("FbUtils", "exceptionInfo：" + r0);
        r0 = "";
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00cf  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00f0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void requestPrivacyBehaviorAgreeDialog(int r10) {
        /*
        // Method dump skipped, instructions count: 266
        */
        throw new UnsupportedOperationException("Method not decompiled: com.customer.feedback.sdk.activity.FeedbackActivity.requestPrivacyBehaviorAgreeDialog(int):void");
    }

    public void sendMessage() {
        if (this.isQueryNumber) {
            this.isQueryNumber = false;
            if (!this.mRedirect && this.openFeedbackRedirect) {
                this.mRedirect = true;
            }
            this.handler.sendEmptyMessage(1010);
        }
    }

    public void setBrightness() {
        if (seo.f(getIntent(), "isOpen")) {
            int i = 100;
            try {
                i = getIntent().getIntExtra("bright", 100);
            } catch (Exception e) {
                LogUtil.e("FbUtils", " getIntFromIntent error " + e.getMessage());
            }
            Window window = getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = ((float) i) / 255.0f;
            window.setAttributes(attributes);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        if (r0 == false) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setNavigationColor(com.customer.feedback.sdk.widget.ContainerView r4) {
        /*
            r3 = this;
            boolean r0 = com.oplus.aiunit.vision.seo.k(r3)
            r1 = 0
            if (r0 == 0) goto L_0x001a
            android.content.ContentResolver r0 = r3.getContentResolver()
            java.lang.String r2 = "enable_launcher_taskbar"
            int r0 = android.provider.Settings.System.getInt(r0, r2, r1)
            r2 = 1
            if (r0 != r2) goto L_0x0016
            r0 = r2
            goto L_0x0017
        L_0x0016:
            r0 = r1
        L_0x0017:
            if (r0 != 0) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r2 = r1
        L_0x001b:
            if (r2 == 0) goto L_0x0025
            android.view.Window r3 = r3.getWindow()
            r3.setNavigationBarColor(r1)
            goto L_0x0066
        L_0x0025:
            int r0 = r4.getCurrentShowViewType()
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            if (r0 == 0) goto L_0x004b
            r2 = 2
            if (r0 == r2) goto L_0x0038
            java.lang.String r3 = "FeedbackActivity"
            java.lang.String r4 = "ignore"
            com.customer.feedback.sdk.util.LogUtil.i(r3, r4)
            goto L_0x0066
        L_0x0038:
            boolean r0 = com.oplus.aiunit.vision.seo.j()
            if (r0 == 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r1 = -1
        L_0x0040:
            android.view.Window r3 = r3.getWindow()
            r3.setNavigationBarColor(r1)
            r4.setNavigationBarBackground(r1)
            goto L_0x0066
        L_0x004b:
            boolean r0 = com.oplus.aiunit.vision.seo.j()
            if (r0 == 0) goto L_0x0052
            goto L_0x005c
        L_0x0052:
            android.content.res.Resources r0 = r3.getResources()
            int r1 = com.customer.feedback.sdk.R.color.feedback_background_color
            int r1 = r0.getColor(r1)
        L_0x005c:
            android.view.Window r3 = r3.getWindow()
            r3.setNavigationBarColor(r1)
            r4.setNavigationBarBackground(r1)
        L_0x0066:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.customer.feedback.sdk.activity.FeedbackActivity.setNavigationColor(com.customer.feedback.sdk.widget.ContainerView):void");
    }

    private void setWebSetting(WebSettings webSettings) {
        if (webSettings != null) {
            String version = HeaderInfoHelper.getVersion();
            Context context = com.customer.feedback.sdk.feedbacka.f1359feedbackf;
            String a2 = if3.a("/FB-OS ", version, "/FB-SDK-VERSION 16.1.5");
            LogUtil("ua -> " + a2);
            webSettings.setUserAgentString(webSettings.getUserAgentString() + a2);
            webSettings.setJavaScriptEnabled(true);
            webSettings.setJavaScriptCanOpenWindowsAutomatically(true);
            webSettings.setSaveFormData(true);
            webSettings.setCacheMode(-1);
            webSettings.setAllowContentAccess(false);
            webSettings.setAllowFileAccess(false);
            webSettings.setAllowUniversalAccessFromFileURLs(false);
            webSettings.setAllowFileAccessFromFileURLs(false);
            webSettings.setTextSize(WebSettings.TextSize.NORMAL);
            webSettings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        }
    }

    public void setWebView() {
        setWebSetting(this.webSettings);
        WebView webView = this.webView;
        if (webView != null) {
            webView.setFocusableInTouchMode(true);
            this.webView.setFocusable(true);
            this.webView.requestFocus();
            this.webView.addJavascriptInterface(new veo(this, this.mContainerView), JS_ANDROID_FEEDBACK);
            this.webView.setWebChromeClient(this.mWebChromeClient);
            this.webView.setWebViewClient(this.mWebViewClient);
            this.webView.setScrollBarStyle(0);
            this.webView.setForceDarkAllowed(false);
            this.webView.setOverScrollMode(2);
        }
    }

    public synchronized void showErrorPage() {
        if (!this.loadFailForNoNetwork) {
            this.loadFailForNoNetwork = true;
            this.mNoticeContainerView.feedbacka(2);
            setNavigationColor(this.mNoticeContainerView);
        }
    }

    public void showNoNetworkView(String str) {
        LogUtil("showNoNetworkView");
        ContainerView containerView = this.mContainerView;
        if (containerView != null) {
            containerView.feedbacka(2);
            setNavigationColor(this.mContainerView);
        }
    }

    public void sslReceivedErrorProcess(SslErrorHandler sslErrorHandler, boolean z) {
        if (this.mSslErrorDialog == null) {
            String string = getString(R.string.color_runtime_sslverify_title);
            String string2 = getString(R.string.color_runtime_sslverify_msg);
            String string3 = getString(R.string.color_runtime_sslverify_continue);
            String string4 = getString(R.string.color_runtime_sslverify_cancel);
            feedbacko feedbacko2 = new feedbacko();
            feedbackn feedbackn2 = new feedbackn();
            feedbackm feedbackm2 = new feedbackm();
            leo leo = new leo(this);
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(string)) {
                bundle.putString("TITLE", string);
            }
            if (!TextUtils.isEmpty(string2)) {
                bundle.putString("MESSAGE", string2);
            }
            if (!TextUtils.isEmpty(string3)) {
                bundle.putString("POSITIVE", string3);
            }
            if (!TextUtils.isEmpty(string4)) {
                bundle.putString("NEGATIVE", string4);
            }
            leo.f6734a = bundle;
            leo.c = feedbackn2;
            leo.b = feedbacko2;
            leo.d = feedbackm2;
            this.mSslErrorDialog = leo;
        }
        this.mSslErrorDialog.show();
        this.mSslErrorDialog.c(this.mIsNightMode);
        this.mSslErrorDialog.b(this);
    }

    private void switchDialogsDarkMode(boolean z) {
        leo leo = this.mPrivacyBehaviorAgreeDialog;
        if (leo != null) {
            leo.c(z);
        }
        leo leo2 = this.mSslErrorDialog;
        if (leo2 != null) {
            leo2.c(z);
        }
    }

    @SuppressLint({"NewApi"})
    public void updateOnBackInvoked() {
        boolean z;
        String str;
        if (Build.VERSION.SDK_INT >= 36) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LogUtil.d(TAG, "updateOnBackInvoked mGoneNoticePageDirect: " + this.mGoneNoticePageDirect + "  noticeWebView: " + this.noticeWebView + "  isH5HomePage: " + this.isH5HomePage);
            if (this.mOnBackInvokedCallback == null) {
                this.mOnBackInvokedCallback = neo.a(new x4i(this, 2));
            }
            if (this.mGoneNoticePageDirect) {
                neo.c(getOnBackInvokedDispatcher(), this.mOnBackInvokedCallback);
            } else if (this.noticeWebView != null) {
                neo.b(getOnBackInvokedDispatcher(), 0, this.mOnBackInvokedCallback);
            } else {
                WebView webView = this.webView;
                if (webView == null) {
                    str = "";
                } else {
                    str = webView.getUrl();
                }
                if (TextUtils.isEmpty(str) || NATIVE_ERR_URL.equalsIgnoreCase(str) || !str.startsWith(INDEX_URL)) {
                    neo.c(getOnBackInvokedDispatcher(), this.mOnBackInvokedCallback);
                } else if (this.isH5HomePage) {
                    neo.c(getOnBackInvokedDispatcher(), this.mOnBackInvokedCallback);
                } else {
                    neo.b(getOnBackInvokedDispatcher(), 0, this.mOnBackInvokedCallback);
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Locale d = seo.d();
        Locale.setDefault(d);
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(d);
        super.attachBaseContext(context.createConfigurationContext(configuration));
    }

    public void checkPermissions() {
        boolean z;
        if (!seo.h() || com.customer.feedback.sdk.feedbacka.feedbackn) {
            boolean z2 = com.customer.feedback.sdk.feedbacka.feedbackl;
            boolean z3 = com.customer.feedback.sdk.feedbacka.feedbackm;
            int i = 0;
            SharedPreferences sharedPreferences = getSharedPreferences("feedback_sp", 0);
            if (sharedPreferences != null) {
                z = sharedPreferences.getBoolean("key_privacy_behavior_agree", false);
            } else {
                z = false;
            }
            StringBuilder b = nx9.b("hasInternetPermission: ", z2, ", hasImageAccessPermission: ", z3, ", hasInnerAccess: ");
            b.append(z);
            LogUtil.d(TAG, b.toString());
            if ((!z2 || !z3) && !z) {
                if (z2) {
                    i = 2;
                } else if (z3) {
                    i = 1;
                }
                requestPrivacyBehaviorAgreeDialog(i);
                return;
            }
            init();
            return;
        }
        LogUtil.d(TAG, "isExpVersion");
        init();
    }

    public void dismissContainerView() {
        this.mContainerView.setVisibility(8);
    }

    public void enableStatusBarPadding(boolean z) {
        ContainerView containerView = this.mNoticeContainerView;
        int i = 0;
        if (containerView == null || !containerView.isShown()) {
            ContainerView containerView2 = this.mContainerView;
            if (containerView2 != null && containerView2.isShown()) {
                LogUtil.d(TAG, "ContainerView enableStatusBarPadding");
                ContainerView containerView3 = this.mContainerView;
                if (z != containerView3.feedbackq && containerView3.feedbackj.getVisibility() != 0) {
                    containerView3.feedbackq = z;
                    int paddingStart = containerView3.getPaddingStart();
                    if (containerView3.feedbackq) {
                        i = seo.i(containerView3.getContext());
                    }
                    containerView3.setPadding(paddingStart, i, containerView3.getPaddingEnd(), containerView3.getPaddingBottom());
                    return;
                }
                return;
            }
            return;
        }
        LogUtil.d(TAG, "NoticeContainerView enableStatusBarPadding");
        ContainerView containerView4 = this.mNoticeContainerView;
        if (z != containerView4.feedbackq && containerView4.feedbackj.getVisibility() != 0) {
            containerView4.feedbackq = z;
            int paddingStart2 = containerView4.getPaddingStart();
            if (containerView4.feedbackq) {
                i = seo.i(containerView4.getContext());
            }
            containerView4.setPadding(paddingStart2, i, containerView4.getPaddingEnd(), containerView4.getPaddingBottom());
        }
    }

    public ContainerView getContainerView() {
        return this.mContainerView;
    }

    public Handler getHandler() {
        return this.handler;
    }

    public WebView getNoticeWebView() {
        return this.noticeWebView;
    }

    public WebView getWebView() {
        return this.webView;
    }

    public boolean isGoNoticePageDirect() {
        return this.mGoneNoticePageDirect;
    }

    public boolean isLoadFailedState() {
        return this.loadFailedState;
    }

    public void jumpToNoticePage(String str) {
        Message obtain = Message.obtain();
        obtain.what = 113;
        obtain.obj = str;
        this.handler.sendMessage(obtain);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri uri;
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            if (this.mUploadMessage != null) {
                if (intent == null || i2 != -1) {
                    uri = null;
                } else {
                    uri = intent.getData();
                }
                this.mUploadMessage.onReceiveValue(uri);
                this.mUploadMessage = null;
            }
        } else if (i == 2) {
            if (this.mFilePaths != null) {
                this.mFilePaths.onReceiveValue((intent == null || i2 != -1 || intent.getData() == null) ? null : new Uri[]{intent.getData()});
                this.mFilePaths = null;
            }
        } else if (i == 3 && this.mNoticeFilePaths != null) {
            this.mNoticeFilePaths.onReceiveValue((intent == null || i2 != -1 || intent.getData() == null) ? null : new Uri[]{intent.getData()});
            this.mNoticeFilePaths = null;
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        LogUtil.d(TAG, "onBackPressed");
        backEvent();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002d, code lost:
        if ((r4.uiMode & 48) == 32) goto L_0x0031;
     */
    @Override // android.app.Activity, android.content.ComponentCallbacks
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onConfigurationChanged(android.content.res.Configuration r4) {
        /*
            r3 = this;
            super.onConfigurationChanged(r4)
            java.lang.String r0 = "onConfigurationChanged"
            LogUtil(r0)
            int r0 = com.customer.feedback.sdk.feedbacka.feedbacki
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " isNightMode ,mode = "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FbUtils"
            com.customer.feedback.sdk.util.LogUtil.d(r2, r1)
            r1 = 1
            if (r0 == 0) goto L_0x0031
            r2 = 0
            if (r0 == r1) goto L_0x0030
            java.lang.String r0 = com.oplus.aiunit.vision.meo.f7154a
            if (r4 == 0) goto L_0x0030
            int r4 = r4.uiMode
            r4 = r4 & 48
            r0 = 32
            if (r4 != r0) goto L_0x0030
            goto L_0x0031
        L_0x0030:
            r1 = r2
        L_0x0031:
            boolean r4 = r3.mIsNightMode
            r4 = r4 ^ r1
            if (r4 == 0) goto L_0x0044
            com.oplus.aiunit.vision.leo r4 = r3.mPrivacyBehaviorAgreeDialog
            if (r4 == 0) goto L_0x003d
            r4.c(r1)
        L_0x003d:
            com.oplus.aiunit.vision.leo r4 = r3.mSslErrorDialog
            if (r4 == 0) goto L_0x0044
            r4.c(r1)
        L_0x0044:
            android.webkit.WebView r4 = r3.webView
            if (r4 == 0) goto L_0x009d
            boolean r4 = r3.mIsNightMode
            if (r1 == r4) goto L_0x009d
            java.lang.String r4 = "FeedbackActivity"
            java.lang.String r0 = "javascript:setWebNightMode()"
            com.customer.feedback.sdk.util.LogUtil.d(r4, r0)
            android.webkit.WebView r4 = r3.webView
            r2 = 0
            r4.evaluateJavascript(r0, r2)
            com.customer.feedback.sdk.widget.ContainerView r4 = r3.mContainerView
            r3.setStatusBarAndNav(r1, r2, r4)
            com.customer.feedback.sdk.widget.ContainerView r4 = r3.mContainerView
            r4.feedbackc(r1)
            com.customer.feedback.sdk.widget.ContainerView r4 = r3.mNoticeContainerView
            if (r4 == 0) goto L_0x0070
            r4.feedbackc(r1)
            com.customer.feedback.sdk.widget.ContainerView r4 = r3.mNoticeContainerView
            r3.setNavigationColor(r4)
            goto L_0x0075
        L_0x0070:
            com.customer.feedback.sdk.widget.ContainerView r4 = r3.mContainerView
            r3.setNavigationColor(r4)
        L_0x0075:
            r3.mIsNightMode = r1
            android.widget.FrameLayout r4 = r3.mContainer
            if (r1 == 0) goto L_0x007e
            int r0 = r3.darkBgColor
            goto L_0x0080
        L_0x007e:
            int r0 = r3.mLightColor
        L_0x0080:
            r4.setBackgroundColor(r0)
            boolean r4 = r3.isOnlineCustomer()
            if (r4 == 0) goto L_0x0096
            android.webkit.WebView r4 = r3.noticeWebView
            if (r4 == 0) goto L_0x0096
            r3.changeDarkModel()
            android.webkit.WebView r4 = r3.noticeWebView
            r4.reload()
            goto L_0x009d
        L_0x0096:
            boolean r4 = r3.mIsNightMode
            android.webkit.WebView r0 = r3.noticeWebView
            com.oplus.aiunit.vision.seo.e(r4, r0)
        L_0x009d:
            com.oplus.aiunit.vision.leo r4 = r3.mPrivacyBehaviorAgreeDialog
            if (r4 == 0) goto L_0x00a4
            r4.b(r3)
        L_0x00a4:
            com.oplus.aiunit.vision.leo r4 = r3.mSslErrorDialog
            if (r4 == 0) goto L_0x00ab
            r4.b(r3)
        L_0x00ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.customer.feedback.sdk.activity.FeedbackActivity.onConfigurationChanged(android.content.res.Configuration):void");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        this.mApplicationContext = getApplicationContext();
        setScreenOrientationByConfig();
        getContentResolver().registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, this.mFoldingScreenObserver);
        LogUtil("onCreate");
        this.mIsNightMode = seo.j();
        setContentView(R.layout.feedback_activity);
        this.mContainer = (FrameLayout) findViewById(R.id.container);
        this.mContainerView = (ContainerView) findViewById(R.id.containerview);
        this.mLightColor = getResources().getColor(R.color.feedback_background_color);
        setStatusBarAndNav(this.mIsNightMode, null, this.mContainerView);
        WebView.setWebContentsDebuggingEnabled(com.customer.feedback.sdk.feedbacka.e);
        this.webView = this.mContainerView.getContentView();
        this.mContainerView.feedbackc(this.mIsNightMode);
        getWindow().getDecorView().setForceDarkAllowed(false);
        FrameLayout frameLayout = this.mContainer;
        if (this.mIsNightMode) {
            i = ViewCompat.MEASURED_STATE_MASK;
        } else {
            i = this.mLightColor;
        }
        frameLayout.setBackgroundColor(i);
        this.mContainerView.setReloadListener(new ss7(this, 0));
        this.mContainerView.setBackClick(new ts7(this, 0));
        checkPermissions();
        ContainerView containerView = this.mContainerView;
        containerView.setOnApplyWindowInsetsListener(new qeo(this, containerView, false));
        com.customer.feedback.sdk.feedbacka.g = this.mOnTokenChangedListener;
        updateOnBackInvoked();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        LogUtil("onDestroy");
        super.onDestroy();
        cancelDialogs();
        HeaderInfoHelper.setAppCode(null);
        try {
            WebView webView = this.webView;
            if (webView != null) {
                webView.stopLoading();
                this.webView.setWebChromeClient(null);
                this.webView.setWebViewClient(null);
                this.webView.clearFormData();
                this.webView.clearHistory();
                this.webView.clearFocus();
                ContainerView containerView = this.mContainerView;
                containerView.removeView(containerView.feedbackh);
                this.webView.destroy();
                this.webView = null;
            }
            destroyNoticeView();
            destroyLeakReference();
        } catch (Exception e) {
            LogUtil.e(TAG, "exceptionInfo：" + e);
        }
        getContentResolver().unregisterContentObserver(this.mFoldingScreenObserver);
        com.customer.feedback.sdk.feedbacka.g = null;
    }

    public void onHomePage(boolean z) {
        this.isH5HomePage = z;
        updateOnBackInvoked();
    }

    @Override // android.app.Activity
    public void onResume() {
        LogUtil.d(TAG, "onResume");
        super.onResume();
        boolean j = seo.j();
        this.mIsNightMode = j;
        switchDialogsDarkMode(j);
        boolean z = this.mIsNightMode;
        ContainerView containerView = this.mContainerView;
        if (containerView.feedbackp ^ z) {
            containerView.feedbackc(z);
        }
    }

    public void setGoNoticePageDirect(boolean z) {
        this.mGoneNoticePageDirect = z;
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        super.setRequestedOrientation(i);
    }

    public void setScreenOrientationByConfig() {
        com.customer.feedback.sdk.feedbacka feedbackb2 = com.customer.feedback.sdk.feedbacka.feedbackb(this.mApplicationContext);
        if (Settings.Global.getInt(getContentResolver(), "oplus_system_folding_mode", 0) == 1) {
            setRequestedOrientation(feedbackb2.feedbacke);
        } else {
            setRequestedOrientation(feedbackb2.feedbackd);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0072, code lost:
        if (r7 == false) goto L_0x0076;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setStatusBarAndNav(boolean r8, java.util.ArrayList<java.lang.Integer> r9, com.customer.feedback.sdk.widget.ContainerView r10) {
        /*
            r7 = this;
            int r0 = com.customer.feedback.sdk.feedbacka.feedbackb()
            r7.darkBgColor = r0
            r0 = 1
            r1 = 0
            if (r9 == 0) goto L_0x003c
            int r2 = r9.size()
            r3 = 4
            if (r2 != r3) goto L_0x003c
            java.lang.Object r2 = r9.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            java.lang.Object r3 = r9.get(r0)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r4 = 2
            java.lang.Object r4 = r9.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r5 = 3
            java.lang.Object r9 = r9.get(r5)
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r9 = r9.intValue()
            goto L_0x0042
        L_0x003c:
            int r2 = r7.mLightColor
            int r3 = r7.darkBgColor
            r4 = r2
            r9 = r3
        L_0x0042:
            java.lang.String r5 = "setStatusBar"
            LogUtil(r5)
            android.view.Window r5 = r7.getWindow()
            r6 = 67108864(0x4000000, float:1.5046328E-36)
            r5.clearFlags(r6)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r5.addFlags(r6)
            if (r8 == 0) goto L_0x0059
            r2 = r3
        L_0x0059:
            if (r8 == 0) goto L_0x005c
            goto L_0x005d
        L_0x005c:
            r9 = r4
        L_0x005d:
            boolean r3 = com.oplus.aiunit.vision.seo.k(r7)
            if (r3 == 0) goto L_0x0075
            android.content.ContentResolver r7 = r7.getContentResolver()
            java.lang.String r3 = "enable_launcher_taskbar"
            int r7 = android.provider.Settings.System.getInt(r7, r3, r1)
            if (r7 != r0) goto L_0x0071
            r7 = r0
            goto L_0x0072
        L_0x0071:
            r7 = r1
        L_0x0072:
            if (r7 != 0) goto L_0x0075
            goto L_0x0076
        L_0x0075:
            r0 = r1
        L_0x0076:
            if (r0 == 0) goto L_0x007e
            r5.setNavigationBarColor(r1)
            r7 = 5888(0x1700, float:8.251E-42)
            goto L_0x0083
        L_0x007e:
            r5.setNavigationBarColor(r9)
            r7 = 1280(0x500, float:1.794E-42)
        L_0x0083:
            r5.setStatusBarColor(r1)
            r10.setBackgroundColor(r2)
            r10.setNavigationBarBackground(r9)
            if (r8 == 0) goto L_0x0091
            r7 = r7 & -8193(0xffffffffffffdfff, float:NaN)
            goto L_0x0093
        L_0x0091:
            r7 = r7 | 8192(0x2000, float:1.148E-41)
        L_0x0093:
            android.view.View r8 = r5.getDecorView()
            r8.setSystemUiVisibility(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.customer.feedback.sdk.activity.FeedbackActivity.setStatusBarAndNav(boolean, java.util.ArrayList, com.customer.feedback.sdk.widget.ContainerView):void");
    }

    public void setWebEvaluateJS(String str) {
        if (this.webView != null) {
            LogUtil("setWebEvaluateJS," + str);
            this.webView.evaluateJavascript(str, null);
        }
    }

    public void waitForToken() {
        LogUtil.e(TAG, "waiteForToken");
        this.mWaitForToken = true;
    }

    @Override // android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onSaveInstanceState(Bundle bundle) {
    }

    /* loaded from: classes5.dex */
    public class feedbackg extends WebChromeClient {
        public feedbackg() {
            FeedbackActivity.this = r1;
        }

        @Override // android.webkit.WebChromeClient
        public final void onReceivedTitle(WebView webView, String str) {
            LogUtil.d(FeedbackActivity.TAG, "Notice onReceivedTitle: " + str);
            if (!FeedbackActivity.this.loadFailForNoNetwork && FeedbackActivity.this.isOnlineCustomer() && !str.startsWith("http://") && !str.startsWith("https://")) {
                FeedbackActivity.this.mNoticeContainerView.feedbackb(true);
                FeedbackActivity.this.mNoticeContainerView.setTitle(str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            LogUtil.d(FeedbackActivity.TAG, "Notice onShowFileChooser");
            FeedbackActivity.this.mNoticeFilePaths = valueCallback;
            String a2 = seo.a(FeedbackActivity.this.mApplicationContext);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setPackage(a2);
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType("*/*");
            Intent createChooser = Intent.createChooser(intent, "");
            try {
                LogUtil.d(FeedbackActivity.TAG, "onShowFileChooser ->noticeWebView DocPackageName:".concat(a2));
                FeedbackActivity.this.startActivityForResult(createChooser, 3);
                return true;
            } catch (SecurityException e) {
                LogUtil.e(FeedbackActivity.TAG, "onShowFileChooser ->noticeWebView startActivity error:" + e);
                return true;
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i) {
        }
    }

    /* loaded from: classes5.dex */
    public class feedbackk extends WebChromeClient {
        public feedbackk() {
            FeedbackActivity.this = r1;
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            FeedbackActivity.LogUtil(consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            LogUtil.d(FeedbackActivity.TAG, " onShowFileChooser");
            FeedbackActivity.this.mFilePaths = valueCallback;
            String a2 = seo.a(FeedbackActivity.this.mApplicationContext);
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setPackage(a2);
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(VideoUtils.IMAGE_UNSPECIFIED);
            Intent createChooser = Intent.createChooser(intent, "");
            try {
                LogUtil.d(FeedbackActivity.TAG, "onShowFileChooser -> DocPackageName:".concat(a2));
                FeedbackActivity.this.startActivityForResult(createChooser, 2);
                return true;
            } catch (SecurityException e) {
                LogUtil.e(FeedbackActivity.TAG, "onShowFileChooser -> startActivity error:" + e);
                return true;
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i) {
        }
    }
}
