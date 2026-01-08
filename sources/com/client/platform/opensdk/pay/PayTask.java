package com.client.platform.opensdk.pay;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.widget.Toast;
import com.client.platform.opensdk.pay.download.DownloadManager;
import com.client.platform.opensdk.pay.download.dialog.AtlasPayDialog;
import com.client.platform.opensdk.pay.download.dialog.DownloadHintDialog;
import com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener;
import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.client.platform.opensdk.pay.download.util.MarketDownloadHelper;
import com.oplus.aiunit.vision.gq;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class PayTask implements DownloadManager.DownloadCallback {
    private static final String CHANNEL_WECHAT = "wxpay";
    private static final String EXTRA_CHANNEL = "extra_channel";
    private static final String EXTRA_PKG_NAME = "extra_pkg_name";
    public static final String HOST_BACKGROUND_CALL_ACTION_SERVICE = "fmizem&`g{|&xd}oaf&ik|agf&jzgilki{|&jikcozg}fl";
    public static final String HOST_BACKGROUND_CALL_ACTION_SERVICE_FIN_SHELL = "com.finshell.action.PAY_ACTION";
    public static final double Pay_Amount_MAX = 9999.99d;
    public static final double Pay_Amount_MIN = 0.01d;
    public static final int Product_Dsec_MAX_LENGTH = 120;
    public static final int Product_Name_MAX_LENGTH = 40;
    public static final int REQUEST_CODE = 1002;
    public static final int RESULT_CODE = 5896;
    public static final int RESULT_CODE_CANCEL_BU = 10041;
    public static final int RESULT_CODE_DOWNLOAD_CANCEL = 10044;
    public static final int RESULT_CODE_INSTALL_CANCEL = 10042;
    public static final int RESULT_CODE_IU_APP = 10040;
    public static final int RESULT_CODE_UPDATE_CANCEL = 10043;
    private static final String TAG = "PayTask";
    private static long mLastStartTime;
    public Context mActivity;
    public PayRequest mPayRequest;
    IPayTaskResult mPayTaskResult;
    private int mThemeValue;
    public float mChargeLimit = 0.01f;
    private boolean isForce = false;
    boolean update = false;

    /* loaded from: classes5.dex */
    public interface CancelListener {
        void onCancel();
    }

    /* loaded from: classes5.dex */
    public enum UpdateDialogType {
        EXCHANGE_RATE,
        FULL_AND_REDUCED_COUPON,
        DISCOUNT_COUPON,
        APPOTA
    }

    public PayTask(Context context, PayRequest payRequest, int i) {
        this.mThemeValue = -1;
        this.mActivity = context;
        this.mPayRequest = payRequest;
        payRequest.mRequestCode = i;
        payRequest.mPayId = UUID.randomUUID().toString().replace("-", "");
        String str = TAG;
        Log.w(str, "mPayId:" + this.mPayRequest.mPayId);
        PayRequest payRequest2 = this.mPayRequest;
        if (payRequest2.mIsSinglePay) {
            payRequest2.mToken = getRandomToken();
            Log.w(str, "mPayRequest.mToken:" + this.mPayRequest.mToken);
        }
        if (TextUtils.isEmpty(this.mPayRequest.mPackageName) && context != null) {
            this.mPayRequest.mPackageName = context.getPackageName();
        }
        this.mThemeValue = -1;
        this.mPayRequest.paySdkVersion = BuildConfig.PAY_VERSION_NAME;
    }

    private boolean doTickerWithoutNoting() {
        String str;
        Intent intent = new Intent(getPayAction());
        Bundle bundle = new Bundle();
        if (Utils.hasInstalledFPayApk(this.mActivity)) {
            str = Constants.F_PAY_PKG_NAME;
        } else if (Utils.hasInstalledNPayApk(this.mActivity)) {
            str = Constants.N_PAY_PKG_NAME;
        } else if (Utils.hasInstalledOPayApk(this.mActivity)) {
            str = Constants.O_PAY_PKG_NAME;
        } else {
            Log.i(TAG, "don't find pkgName");
            return false;
        }
        intent.setPackage(str);
        intent.putExtra("jump_plugin_id", "1001");
        bundle.putString("payParams", this.mPayRequest.convert());
        bundle.putInt("operate_type", 4);
        intent.putExtras(bundle);
        Log.i(TAG, "theme_value : " + this.mThemeValue);
        int i = this.mThemeValue;
        if (i != -1) {
            intent.putExtra("theme_value", i);
        }
        this.mActivity.startService(intent);
        return true;
    }

    private AtlasPayDialog.OnClickListener getCancelListener(final CancelListener cancelListener, UpdateDialogType updateDialogType, String str) {
        return new AtlasPayDialog.OnClickListener() { // from class: com.client.platform.opensdk.pay.PayTask.4
            @Override // com.client.platform.opensdk.pay.download.dialog.AtlasPayDialog.OnClickListener
            public void onClick(int i) {
                CancelListener cancelListener2 = cancelListener;
                if (cancelListener2 != null) {
                    cancelListener2.onCancel();
                }
            }
        };
    }

    private String getPayAction() {
        if (Utils.hasInstalledFPayApk(this.mActivity)) {
            return HOST_BACKGROUND_CALL_ACTION_SERVICE_FIN_SHELL;
        }
        return XORUtils.encrypt(HOST_BACKGROUND_CALL_ACTION_SERVICE, 8);
    }

    private String getRandomToken() {
        long nanoTime = System.nanoTime();
        long abs = (long) Math.abs(new Random().nextInt());
        StringBuilder a2 = gq.a("OFFLINE_", nanoTime, "_");
        a2.append(abs);
        return a2.toString();
    }

    private AtlasPayDialog.OnClickListener getUpdateListener(UpdateDialogType updateDialogType, String str) {
        return new AtlasPayDialog.OnClickListener() { // from class: com.client.platform.opensdk.pay.PayTask.3
            @Override // com.client.platform.opensdk.pay.download.dialog.AtlasPayDialog.OnClickListener
            public void onClick(int i) {
                PayTask.this.goUpdate();
            }
        };
    }

    public static boolean isSupportAQRCode(Context context) {
        return false;
    }

    public static boolean isSupportAQRScan(Context context) {
        return false;
    }

    public static boolean isSupportARenew(Context context) {
        if (Utils.getPayApkVersionCode(context) < 160 || !Utils.isAppInstalled(context, XORUtils.encrypt("kge&mo&iflzgal&IdaxiqOx`gfm", 8))) {
            return false;
        }
        return true;
    }

    public static boolean isSupportAppota(Context context) {
        if (Utils.getPayApkVersionCode(context) >= 2081) {
            return true;
        }
        return false;
    }

    public static boolean isSupportDiscountCoupon(Context context) {
        if (Utils.getPayApkVersionCode(context) >= 211) {
            return true;
        }
        return false;
    }

    public static boolean isSupportExchangeRate(Context context) {
        if (Utils.getPayApkVersionCode(context) >= 203) {
            return true;
        }
        return false;
    }

    public static boolean isSupportFullAndReducedCoupon(Context context) {
        if (Utils.getPayApkVersionCode(context) >= 203) {
            return true;
        }
        return false;
    }

    public static boolean isSupportWechatQRCode(Context context) {
        if (Utils.getPayApkVersionCode(context) < 161 || Utils.getMMApiLevel(context) < 8) {
            return false;
        }
        return true;
    }

    public static boolean isSupportWechatQRScan(Context context) {
        return false;
    }

    public static boolean isSupportWechatRenew(Context context) {
        if (Utils.getPayApkVersionCode(context) < 161 || !Utils.isAppInstalled(context, "com.tencent.mm")) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public void notifyAppInstallOrUpdate(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errCode", i);
            if (!TextUtils.isEmpty(this.mPayRequest.mPartnerOrder)) {
                jSONObject.put("order", this.mPayRequest.mPartnerOrder);
            }
            Intent intent = new Intent(Constants.ACTION_NOTIFY_PAY_RESULT);
            intent.putExtra("response", jSONObject.toString());
            intent.setPackage(this.mActivity.getPackageName());
            this.mActivity.sendBroadcast(intent);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        IPayTaskResult iPayTaskResult = this.mPayTaskResult;
        if (iPayTaskResult != null) {
            iPayTaskResult.onTaskResult(i, this.mPayRequest.mPartnerOrder);
        }
    }

    public static void openWechatQRCode(Context context) {
        Intent intent = new Intent(Constants.ACTION_QRCODE);
        intent.putExtra(EXTRA_CHANNEL, CHANNEL_WECHAT);
        intent.putExtra(EXTRA_PKG_NAME, context.getPackageName());
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void registInstallSucessfulCallback() {
        AppReceiver appReceiver = new AppReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REPLACED");
        intentFilter.addDataScheme("package");
        this.mActivity.registerReceiver(appReceiver, intentFilter);
    }

    private void showInstallDialog() {
        String str;
        String str2;
        String str3;
        if (!Utils.isNotSupportDownload(this.mActivity, this.mPayRequest.mCountryCode)) {
            final DownloadHintDialog downloadHintDialog = new DownloadHintDialog(this.mActivity);
            if (this.mPayRequest.mIsSinglePay) {
                downloadHintDialog.setSystemAlertFlag();
            }
            if ("CN".equals(this.mPayRequest.mCountryCode)) {
                str = LanUtils.CN.HINT_DOWNLOAD;
            } else {
                str = LanUtils.US.HINT_DOWNLOAD;
            }
            downloadHintDialog.setHint(str);
            if ("CN".equals(this.mPayRequest.mCountryCode)) {
                str2 = LanUtils.CN.CANCEL;
            } else {
                str2 = LanUtils.US.CANCEL;
            }
            downloadHintDialog.setLeftBtnText(str2);
            if ("CN".equals(this.mPayRequest.mCountryCode)) {
                str3 = LanUtils.CN.DOWNLOAD;
            } else {
                str3 = LanUtils.US.DOWNLOAD;
            }
            downloadHintDialog.setRightBtnText(str3);
            downloadHintDialog.setBottomBtnClickedListener(new OnBottomBtnClickListener() { // from class: com.client.platform.opensdk.pay.PayTask.1
                @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
                public void leftBtnClicked() {
                    downloadHintDialog.dimiss();
                    PayTask.this.notifyAppInstallOrUpdate(PayTask.RESULT_CODE_DOWNLOAD_CANCEL);
                }

                @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
                public void rightBtnClicked() {
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    downloadHintDialog.dimiss();
                    if (MarketDownloadHelper.jumpMarketItemDetail(PayTask.this.mActivity, Constants.N_PAY_PKG_NAME) || MarketDownloadHelper.jumpMarketItemDetail(PayTask.this.mActivity, Constants.O_PAY_PKG_NAME)) {
                        return;
                    }
                    if (!Utils.isNetworkAvailable(PayTask.this.mActivity)) {
                        Context applicationContext = PayTask.this.mActivity.getApplicationContext();
                        if ("CN".equals(PayTask.this.mPayRequest.mCountryCode)) {
                            str4 = LanUtils.CN.HINT_NO_NET;
                        } else {
                            str4 = LanUtils.US.HINT_NO_NET;
                        }
                        Toast.makeText(applicationContext, str4, 1).show();
                    } else if (!Utils.isWifi(PayTask.this.mActivity)) {
                        final DownloadHintDialog downloadHintDialog2 = new DownloadHintDialog(PayTask.this.mActivity);
                        if ("CN".equals(PayTask.this.mPayRequest.mCountryCode)) {
                            str5 = LanUtils.CN.HINT_GPRS;
                        } else {
                            str5 = LanUtils.US.HINT_GPRS;
                        }
                        downloadHintDialog2.setHint(str5);
                        if ("CN".equals(PayTask.this.mPayRequest.mCountryCode)) {
                            str6 = LanUtils.CN.CANCEL;
                        } else {
                            str6 = LanUtils.US.CANCEL;
                        }
                        downloadHintDialog2.setLeftBtnText(str6);
                        if ("CN".equals(PayTask.this.mPayRequest.mCountryCode)) {
                            str7 = LanUtils.CN.DOWNLOAD;
                        } else {
                            str7 = LanUtils.US.DOWNLOAD;
                        }
                        downloadHintDialog2.setRightBtnText(str7);
                        downloadHintDialog2.setBottomBtnClickedListener(new OnBottomBtnClickListener() { // from class: com.client.platform.opensdk.pay.PayTask.1.1
                            @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
                            public void leftBtnClicked() {
                                downloadHintDialog2.dimiss();
                            }

                            @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
                            public void rightBtnClicked() {
                                PayTask payTask = PayTask.this;
                                DownloadManager downloadManager = new DownloadManager(payTask.mActivity, payTask.mPayRequest.mCountryCode, payTask.mPayTaskResult);
                                downloadManager.setDownloadCallback(PayTask.this);
                                downloadManager.start();
                                PayTask.this.notifyAppInstallOrUpdate(10040);
                                downloadHintDialog2.dimiss();
                            }
                        });
                        downloadHintDialog2.show();
                    } else {
                        PayTask payTask = PayTask.this;
                        DownloadManager downloadManager = new DownloadManager(payTask.mActivity, payTask.mPayRequest.mCountryCode, payTask.mPayTaskResult);
                        downloadManager.setDownloadCallback(PayTask.this);
                        downloadManager.start();
                        PayTask.this.registInstallSucessfulCallback();
                        PayTask.this.notifyAppInstallOrUpdate(10040);
                    }
                }
            });
            downloadHintDialog.show();
        }
    }

    public boolean checkAtlasSupport() {
        if (Utils.hasInstalledPayApk(this.mActivity)) {
            return true;
        }
        if (!Utils.isMatchArea(this.mActivity, this.mPayRequest.mCountryCode)) {
            return false;
        }
        showInstallDialog();
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004e, code lost:
        if ("CN".equalsIgnoreCase(r9.mPayRequest.mCountryCode) != false) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0050, code lost:
        r10 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008b, code lost:
        if (2 == r10.mAutoRenew) goto L_0x0050;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean checkParamsValid(com.client.platform.opensdk.pay.PayRequest r10) {
        /*
        // Method dump skipped, instructions count: 331
        */
        throw new UnsupportedOperationException("Method not decompiled: com.client.platform.opensdk.pay.PayTask.checkParamsValid(com.client.platform.opensdk.pay.PayRequest):boolean");
    }

    @Deprecated
    public boolean directPay() {
        String str;
        if (!checkAtlasSupport()) {
            return false;
        }
        try {
            Intent intent = new Intent(getPayAction());
            Bundle bundle = new Bundle();
            if (Utils.hasInstalledFPayApk(this.mActivity)) {
                str = Constants.F_PAY_PKG_NAME;
            } else if (Utils.hasInstalledNPayApk(this.mActivity)) {
                str = Constants.N_PAY_PKG_NAME;
            } else if (Utils.hasInstalledOPayApk(this.mActivity)) {
                str = Constants.O_PAY_PKG_NAME;
            } else {
                Log.i(TAG, "don't find pkgName");
                return false;
            }
            intent.setPackage(str);
            intent.putExtra("jump_plugin_id", "1001");
            bundle.putString("payParams", this.mPayRequest.convert());
            bundle.putInt("operate_type", 2);
            intent.putExtras(bundle);
            int i = this.mThemeValue;
            if (i != -1) {
                intent.putExtra("theme_value", i);
            }
            String str2 = TAG;
            Log.i(str2, "goto directPay,send broadcast:" + str);
            this.mActivity.startService(intent);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            String str3 = TAG;
            Log.i(str3, "goto directPay exception:" + e);
            return true;
        }
    }

    public void goUpdate() {
        if (!MarketDownloadHelper.jumpMarketItemDetail(this.mActivity, Constants.N_PAY_PKG_NAME) && !MarketDownloadHelper.jumpMarketItemDetail(this.mActivity, Constants.O_PAY_PKG_NAME)) {
            DownloadManager downloadManager = new DownloadManager(this.mActivity, this.mPayRequest.mCountryCode, this.mPayTaskResult);
            downloadManager.setDownloadCallback(this);
            downloadManager.start();
        }
    }

    public boolean iSupportSinglePay() {
        String str;
        if (!checkAtlasSupport()) {
            return false;
        }
        try {
            doTickerWithoutNoting();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (Utils.hasInstalledFPayApk(this.mActivity)) {
                str = Constants.F_PAY_PKG_NAME;
            } else if (Utils.hasInstalledNPayApk(this.mActivity)) {
                str = Constants.N_PAY_PKG_NAME;
            } else if (Utils.hasInstalledOPayApk(this.mActivity)) {
                str = Constants.O_PAY_PKG_NAME;
            } else {
                Log.i(TAG, "don't find pkgName");
                return false;
            }
            return new JSONObject(new String(Base64.decode(this.mActivity.createPackageContext(str, 2).getSharedPreferences("single_pay_config", 0).getString(this.mPayRequest.mPackageName, ""), 0))).optBoolean("supportSiglePay");
        } catch (Exception e2) {
            String str2 = TAG;
            Log.w(str2, "catched exception: " + e2.getMessage());
            return true;
        }
    }

    public void installApkFromNet(final Context context, final String str) {
        String str2;
        String str3;
        if (!Utils.isNotSupportDownload(this.mActivity, this.mPayRequest.mCountryCode)) {
            final DownloadHintDialog downloadHintDialog = new DownloadHintDialog(context);
            if ("CN".equals(this.mPayRequest.mCountryCode)) {
                str2 = LanUtils.CN.HINT_DOWNLOAD;
            } else {
                str2 = LanUtils.US.HINT_DOWNLOAD;
            }
            downloadHintDialog.setHint(str2);
            if ("CN".equals(this.mPayRequest.mCountryCode)) {
                str3 = LanUtils.CN.CANCEL;
            } else {
                str3 = LanUtils.US.CANCEL;
            }
            downloadHintDialog.setLeftBtnText(str3);
            "CN".equals(this.mPayRequest.mCountryCode);
            downloadHintDialog.setRightBtnText(LanUtils.CN.DOWNLOAD);
            downloadHintDialog.setBottomBtnClickedListener(new OnBottomBtnClickListener() { // from class: com.client.platform.opensdk.pay.PayTask.2
                @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
                public void leftBtnClicked() {
                    downloadHintDialog.dimiss();
                    PayTask.this.notifyAppInstallOrUpdate(PayTask.RESULT_CODE_UPDATE_CANCEL);
                }

                @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
                public void rightBtnClicked() {
                    String str4;
                    String str5;
                    String str6;
                    downloadHintDialog.dimiss();
                    if (!Utils.isNetworkAvailable(context)) {
                        Context applicationContext = context.getApplicationContext();
                        if ("CN".equals(PayTask.this.mPayRequest.mCountryCode)) {
                            str4 = LanUtils.CN.HINT_NO_NET;
                        } else {
                            str4 = LanUtils.US.HINT_NO_NET;
                        }
                        Toast.makeText(applicationContext, str4, 1).show();
                    } else if (!Utils.isWifi(context)) {
                        final DownloadHintDialog downloadHintDialog2 = new DownloadHintDialog(context);
                        if ("CN".equals(PayTask.this.mPayRequest.mCountryCode)) {
                            str5 = LanUtils.CN.HINT_GPRS;
                        } else {
                            str5 = LanUtils.US.HINT_GPRS;
                        }
                        downloadHintDialog2.setHint(str5);
                        if ("CN".equals(PayTask.this.mPayRequest.mCountryCode)) {
                            str6 = LanUtils.CN.CANCEL;
                        } else {
                            str6 = LanUtils.US.CANCEL;
                        }
                        downloadHintDialog2.setLeftBtnText(str6);
                        "CN".equals(PayTask.this.mPayRequest.mCountryCode);
                        downloadHintDialog2.setRightBtnText(LanUtils.CN.DOWNLOAD);
                        downloadHintDialog2.setBottomBtnClickedListener(new OnBottomBtnClickListener() { // from class: com.client.platform.opensdk.pay.PayTask.2.1
                            @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
                            public void leftBtnClicked() {
                                downloadHintDialog2.dimiss();
                                PayTask.this.notifyAppInstallOrUpdate(PayTask.RESULT_CODE_UPDATE_CANCEL);
                            }

                            @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
                            public void rightBtnClicked() {
                                AnonymousClass2 r1 = AnonymousClass2.this;
                                new DownloadManager(context, str, PayTask.this.mPayTaskResult).start();
                                downloadHintDialog2.dimiss();
                                PayTask.this.notifyAppInstallOrUpdate(10040);
                            }
                        });
                        downloadHintDialog2.show();
                    } else {
                        new DownloadManager(context, str, PayTask.this.mPayTaskResult).start();
                        PayTask.this.notifyAppInstallOrUpdate(10040);
                    }
                }
            });
            downloadHintDialog.show();
        }
    }

    public boolean pay() {
        String str = TAG;
        Log.i(str, "pay start");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - mLastStartTime < 500) {
            return false;
        }
        mLastStartTime = currentTimeMillis;
        if (!checkParamsValid(this.mPayRequest)) {
            Log.i(str, "params invalid");
            return false;
        } else if (!checkAtlasSupport()) {
            Log.i(str, "not support");
            return false;
        } else {
            Intent intent = new Intent(Constants.SINGLE_PAY_STARTUP_ACTION);
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(this.mPayRequest.mAutoOrderChannel)) {
                intent.putExtra("single_auto_channel", this.mPayRequest.mAutoOrderChannel);
            }
            if (Utils.hasInstalledNPayApk(this.mActivity)) {
                intent.setPackage(Constants.N_PAY_PKG_NAME);
            } else if (Utils.hasInstalledFPayApk(this.mActivity)) {
                intent.setPackage(Constants.F_PAY_PKG_NAME);
            } else if (Utils.hasInstalledOPayApk(this.mActivity)) {
                intent.setPackage(Constants.O_PAY_PKG_NAME);
            }
            this.mPayRequest.sdkStartTime = System.currentTimeMillis();
            intent.putExtra("single_show_sms", this.mPayRequest.mShowCpSmsChannel);
            intent.putExtra("single_use_cache_channel", this.mPayRequest.mUseCachedChannel);
            intent.putExtra("jump_plugin_id", "1001");
            bundle.putString("payParams", this.mPayRequest.convert());
            bundle.putFloat("charge_lower_limit", this.mChargeLimit);
            intent.putExtras(bundle);
            int i = this.mThemeValue;
            if (i != -1) {
                intent.putExtra("theme_value", i);
            }
            if (!(this.mActivity instanceof Activity)) {
                intent.addFlags(268435456);
            }
            try {
                this.mActivity.startActivity(intent);
                return true;
            } catch (Exception e) {
                Log.i(TAG, e.getMessage());
                Toast.makeText(this.mActivity, "please enable Secure payment app", 0).show();
                return false;
            }
        }
    }

    @Deprecated
    public boolean queryBalance() {
        String str;
        if (!checkAtlasSupport()) {
            return false;
        }
        Intent intent = new Intent(getPayAction());
        Bundle bundle = new Bundle();
        if (Utils.hasInstalledFPayApk(this.mActivity)) {
            str = Constants.F_PAY_PKG_NAME;
        } else if (Utils.hasInstalledNPayApk(this.mActivity)) {
            str = Constants.N_PAY_PKG_NAME;
        } else if (Utils.hasInstalledOPayApk(this.mActivity)) {
            str = Constants.O_PAY_PKG_NAME;
        } else {
            Log.i(TAG, "don't find pkgName");
            return false;
        }
        intent.setPackage(str);
        intent.putExtra("jump_plugin_id", "1001");
        bundle.putString("payParams", this.mPayRequest.convert());
        bundle.putInt("operate_type", 1);
        intent.putExtras(bundle);
        Log.i(TAG, "theme_value : " + this.mThemeValue);
        int i = this.mThemeValue;
        if (i != -1) {
            intent.putExtra("theme_value", i);
        }
        this.mActivity.startService(intent);
        return true;
    }

    @Deprecated
    public boolean queryOrder(String str, String str2) {
        String str3;
        String str4 = TAG;
        Log.w(str4, "start query... payRequestId=" + str + ",partnerorder=" + str2);
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            throw new NullPointerException("payRequestId 和 partnerOrderId不能同时为空!");
        } else if (!checkAtlasSupport()) {
            return false;
        } else {
            Intent intent = new Intent(getPayAction());
            Bundle bundle = new Bundle();
            if (Utils.hasInstalledFPayApk(this.mActivity)) {
                str3 = Constants.F_PAY_PKG_NAME;
            } else if (Utils.hasInstalledNPayApk(this.mActivity)) {
                str3 = Constants.N_PAY_PKG_NAME;
            } else if (Utils.hasInstalledOPayApk(this.mActivity)) {
                str3 = Constants.O_PAY_PKG_NAME;
            } else {
                Log.i(str4, "don't find pkgName");
                return false;
            }
            intent.setPackage(str3);
            intent.putExtra("jump_plugin_id", "1001");
            bundle.putString("payParams", this.mPayRequest.convert());
            if (TextUtils.isEmpty(str)) {
                bundle.putString("payRequestId", "");
            } else {
                bundle.putString("payRequestId", str);
            }
            if (TextUtils.isEmpty(str2)) {
                bundle.putString("partnerOrder", "");
            } else {
                bundle.putString("partnerOrder", str2);
            }
            bundle.putInt("operate_type", 3);
            intent.putExtras(bundle);
            Log.i(TAG, "theme_value : " + this.mThemeValue);
            int i = this.mThemeValue;
            if (i != -1) {
                intent.putExtra("theme_value", i);
            }
            this.mActivity.startService(intent);
            return true;
        }
    }

    public void setPayTaskResultListener(IPayTaskResult iPayTaskResult) {
        this.mPayTaskResult = iPayTaskResult;
    }

    @Deprecated
    public void setTheme(int i) {
        this.mThemeValue = i;
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean shouldUpdateApk() {
        /*
            r12 = this;
            java.lang.String r0 = "versionToInstall="
            android.content.Context r1 = r12.mActivity
            android.content.res.AssetManager r1 = r1.getAssets()
            r2 = 0
            java.lang.String r3 = "opay_version"
            java.io.InputStream r1 = r1.open(r3)     // Catch: IOException -> 0x0011
            goto L_0x0012
        L_0x0011:
            r1 = r2
        L_0x0012:
            android.content.Context r3 = r12.mActivity
            boolean r3 = com.client.platform.opensdk.pay.Utils.hasInstalledFPayApk(r3)
            r4 = 0
            if (r3 == 0) goto L_0x001e
            java.lang.String r3 = com.client.platform.opensdk.pay.Constants.F_PAY_PKG_NAME
            goto L_0x0033
        L_0x001e:
            android.content.Context r3 = r12.mActivity
            boolean r3 = com.client.platform.opensdk.pay.Utils.hasInstalledNPayApk(r3)
            if (r3 == 0) goto L_0x0029
            java.lang.String r3 = com.client.platform.opensdk.pay.Constants.N_PAY_PKG_NAME
            goto L_0x0033
        L_0x0029:
            android.content.Context r3 = r12.mActivity
            boolean r3 = com.client.platform.opensdk.pay.Utils.hasInstalledOPayApk(r3)
            if (r3 == 0) goto L_0x00cc
            java.lang.String r3 = com.client.platform.opensdk.pay.Constants.O_PAY_PKG_NAME
        L_0x0033:
            android.content.Context r5 = r12.mActivity
            int r5 = com.client.platform.opensdk.pay.Utils.getVersionCode(r5, r3)
            r6 = -1
            r7 = 1
            java.io.DataInputStream r8 = new java.io.DataInputStream     // Catch: Exception -> 0x0099, all -> 0x008d
            r8.<init>(r1)     // Catch: Exception -> 0x0099, all -> 0x008d
            int r1 = r8.readInt()     // Catch: Exception -> 0x008a, all -> 0x0087
            int r2 = r8.readInt()     // Catch: Exception -> 0x008b, all -> 0x0087
            int r9 = r8.readInt()     // Catch: Exception -> 0x008b, all -> 0x0087
            java.lang.String r10 = com.client.platform.opensdk.pay.PayTask.TAG     // Catch: Exception -> 0x008b, all -> 0x0087
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: Exception -> 0x008b, all -> 0x0087
            r11.<init>(r0)     // Catch: Exception -> 0x008b, all -> 0x0087
            r11.append(r1)     // Catch: Exception -> 0x008b, all -> 0x0087
            java.lang.String r0 = ",netGameMinVersion="
            r11.append(r0)     // Catch: Exception -> 0x008b, all -> 0x0087
            r11.append(r2)     // Catch: Exception -> 0x008b, all -> 0x0087
            java.lang.String r0 = ",singleNameMinVersion="
            r11.append(r0)     // Catch: Exception -> 0x008b, all -> 0x0087
            r11.append(r9)     // Catch: Exception -> 0x008b, all -> 0x0087
            java.lang.String r0 = r11.toString()     // Catch: Exception -> 0x008b, all -> 0x0087
            android.util.Log.w(r10, r0)     // Catch: Exception -> 0x008b, all -> 0x0087
            com.client.platform.opensdk.pay.PayRequest r0 = r12.mPayRequest     // Catch: Exception -> 0x008b, all -> 0x0087
            boolean r0 = r0.mIsSinglePay     // Catch: Exception -> 0x008b, all -> 0x0087
            if (r0 == 0) goto L_0x0079
            if (r5 >= r9) goto L_0x007e
            if (r5 >= r1) goto L_0x007e
        L_0x0077:
            r4 = r7
            goto L_0x007e
        L_0x0079:
            if (r5 >= r2) goto L_0x007e
            if (r5 >= r1) goto L_0x007e
            goto L_0x0077
        L_0x007e:
            r8.close()     // Catch: Exception -> 0x0082
            goto L_0x00a4
        L_0x0082:
            r0 = move-exception
            r0.printStackTrace()
            goto L_0x00a4
        L_0x0087:
            r12 = move-exception
            r2 = r8
            goto L_0x008e
        L_0x008a:
            r1 = r6
        L_0x008b:
            r2 = r8
            goto L_0x009a
        L_0x008d:
            r12 = move-exception
        L_0x008e:
            if (r2 == 0) goto L_0x0098
            r2.close()     // Catch: Exception -> 0x0094
            goto L_0x0098
        L_0x0094:
            r0 = move-exception
            r0.printStackTrace()
        L_0x0098:
            throw r12
        L_0x0099:
            r1 = r6
        L_0x009a:
            if (r1 == r6) goto L_0x009f
            if (r5 >= r1) goto L_0x009f
            r4 = r7
        L_0x009f:
            if (r2 == 0) goto L_0x00a4
            r2.close()     // Catch: Exception -> 0x0082
        L_0x00a4:
            com.client.platform.opensdk.pay.PayRequest r0 = r12.mPayRequest
            java.lang.String r0 = r0.mCountryCode
            java.lang.String r1 = "CN"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x00cb
            android.content.Context r12 = r12.mActivity     // Catch: Exception -> 0x00c7
            android.content.pm.PackageManager r12 = r12.getPackageManager()     // Catch: Exception -> 0x00c7
            r0 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r12 = r12.getApplicationInfo(r3, r0)     // Catch: Exception -> 0x00c7
            android.os.Bundle r12 = r12.metaData     // Catch: Exception -> 0x00c7
            java.lang.String r0 = "isSupportExpPay"
            boolean r12 = r12.getBoolean(r0)     // Catch: Exception -> 0x00c7
            r4 = r12 ^ 1
            goto L_0x00cb
        L_0x00c7:
            r12 = move-exception
            r12.printStackTrace()
        L_0x00cb:
            return r4
        L_0x00cc:
            java.lang.String r12 = com.client.platform.opensdk.pay.PayTask.TAG
            java.lang.String r0 = "don't find pkgName"
            android.util.Log.i(r12, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.client.platform.opensdk.pay.PayTask.shouldUpdateApk():boolean");
    }

    public void showForcedUpdateDialog(Context context, String str, String str2, String str3, UpdateDialogType updateDialogType) {
        if (!Utils.isNotSupportDownload(this.mActivity, this.mPayRequest.mCountryCode)) {
            AtlasPayDialog create = new AtlasPayDialog.Builder(context).setTitle(str2).setCancelable(false).setSingleButton(str3, getUpdateListener(updateDialogType, str)).create();
            this.isForce = true;
            create.show();
        }
    }

    public void showOptionalUpdateDialog(Context context, String str, CancelListener cancelListener, String str2, String str3, String str4, UpdateDialogType updateDialogType) {
        if (!Utils.isNotSupportDownload(this.mActivity, this.mPayRequest.mCountryCode)) {
            AtlasPayDialog createTwoBtnDialog = AtlasPayDialog.createTwoBtnDialog(context, str2, str3, str4, getCancelListener(cancelListener, updateDialogType, str), getUpdateListener(updateDialogType, str));
            this.isForce = false;
            createTwoBtnDialog.show();
        }
    }

    public boolean singleVersionCheck() {
        InputStream inputStream;
        String str;
        int i;
        try {
            inputStream = this.mActivity.getAssets().open("opay_version");
        } catch (IOException unused) {
            inputStream = null;
        }
        boolean z = false;
        if (inputStream != null) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            if (Utils.hasInstalledFPayApk(this.mActivity)) {
                str = Constants.F_PAY_PKG_NAME;
            } else if (Utils.hasInstalledNPayApk(this.mActivity)) {
                str = Constants.N_PAY_PKG_NAME;
            } else if (Utils.hasInstalledOPayApk(this.mActivity)) {
                str = Constants.O_PAY_PKG_NAME;
            } else {
                Log.i(TAG, "don't find pkgName");
                return false;
            }
            try {
                int versionCode = Utils.getVersionCode(this.mActivity, str);
                try {
                    try {
                        i = dataInputStream.readInt();
                        try {
                            int readInt = dataInputStream.readInt();
                            int readInt2 = dataInputStream.readInt();
                            if (!this.mPayRequest.mIsSinglePay ? !(versionCode >= readInt || versionCode >= i) : !(versionCode >= readInt2 || versionCode >= i)) {
                                z = true;
                            }
                            dataInputStream.close();
                        } catch (IOException unused2) {
                            if (-1 != i) {
                                if (!this.mPayRequest.mIsSinglePay ? versionCode < i : versionCode < i) {
                                    z = true;
                                }
                            }
                            dataInputStream.close();
                            return !z;
                        }
                    } catch (Throwable th) {
                        try {
                            dataInputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        throw th;
                    }
                } catch (IOException unused3) {
                    i = -1;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        return !z;
    }

    public boolean supportSinglePayStartup() {
        List<ResolveInfo> queryIntentActivities = this.mActivity.getPackageManager().queryIntentActivities(new Intent(Constants.SINGLE_PAY_STARTUP_ACTION), 65536);
        if (queryIntentActivities == null || queryIntentActivities.size() <= 0) {
            return false;
        }
        return true;
    }

    /* loaded from: classes5.dex */
    public class AppReceiver extends BroadcastReceiver {
        public AppReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.intent.action.PACKAGE_ADDED") || intent.getAction().equals("android.intent.action.PACKAGE_REPLACED")) {
                String substring = intent.getDataString().substring(8);
                if (substring.contains(Constants.N_PAY_PKG_NAME) || substring.contains(Constants.F_PAY_PKG_NAME) || substring.contains(Constants.O_PAY_PKG_NAME)) {
                    Log.e("AppReceiver", "支付安装成功");
                    resetFilePermission(context);
                    PayTask.this.mActivity.unregisterReceiver(this);
                }
            }
        }

        private void resetFilePermission(Context context) {
        }
    }

    @Override // com.client.platform.opensdk.pay.download.DownloadManager.DownloadCallback
    public void downloadSuccess() {
    }

    public static void openAQRCode(Context context) {
    }

    public static void openAQRScan(Context context) {
    }

    public static void openWechatQRScan(Context context) {
    }
}
