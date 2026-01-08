package com.client.platform.opensdk.pay.download;

import android.content.Context;
import android.os.Handler;
import android.os.StrictMode;
import android.text.TextUtils;
import com.client.platform.opensdk.pay.Constants;
import com.client.platform.opensdk.pay.IPayTaskResult;
import com.client.platform.opensdk.pay.PayTask;
import com.client.platform.opensdk.pay.XORUtils;
import com.client.platform.opensdk.pay.download.dialog.DownloadingInfoDialog;
import com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener;
import com.client.platform.opensdk.pay.download.resource.Colors;
import com.client.platform.opensdk.pay.download.resource.LanUtils;
import com.client.platform.opensdk.pay.download.task.DownloadTask;
import com.client.platform.opensdk.pay.download.util.FloatDivUtil;
import com.client.platform.opensdk.pay.download.util.LogUtil;
import com.client.platform.opensdk.pay.download.util.Util;
import com.client.platform.opensdk.pay.download.util.http.MyHttpClient;
import com.platform.usercenter.network.header.HeaderConstant;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class DownloadManager {
    private static final String GET_URL = XORUtils.encrypt(Constants.CN_DOWNLOAD_URL, 8);
    private static final String GET_URL_OVERSEAS = XORUtils.encrypt(Constants.OVER_SEA_DOWNLOAD_URL, 8);
    public static final int STATE_CANCELED = 5;
    public static final int STATE_ERROR = 3;
    public static final int STATE_NORMAL = 1;
    public static final int STATE_PAUSE = 2;
    public static final int STATE_SUCESSED = 4;
    private DownloadCallback callback;
    private Context mContext;
    private String mCountryCode;
    private DownloadTask mDownloadTask;
    private DownloadingInfoDialog mDownloadingInfoDialog;
    private IPayTaskResult mPayTaskResult;
    private int mState;
    private String mDownloadUrl = "";
    private DownloadTask.UpdateDownloadInfo mUpdateDownloadInfo = new DownloadTask.UpdateDownloadInfo() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.1
        @Override // com.client.platform.opensdk.pay.download.task.DownloadTask.UpdateDownloadInfo
        public void downloadFail() {
            DownloadManager.this.mHandler.post(new Runnable() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.1.3
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    DownloadManager downloadManager = DownloadManager.this;
                    if ("CN".equals(downloadManager.mCountryCode)) {
                        str = LanUtils.CN.HINT_DOWNLOAD_FAIL;
                    } else {
                        str = LanUtils.US.HINT_DOWNLOAD_FAIL;
                    }
                    downloadManager.chageState(3, str);
                }
            });
        }

        @Override // com.client.platform.opensdk.pay.download.task.DownloadTask.UpdateDownloadInfo
        public void downloadSuccess(String str) {
            if (DownloadManager.this.callback != null) {
                DownloadManager.this.callback.downloadSuccess();
            }
            DownloadManager.this.mHandler.post(new Runnable() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.1.2
                @Override // java.lang.Runnable
                public void run() {
                    DownloadManager.this.mDownloadingInfoDialog.dismiss();
                    StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder().build());
                    Util.installPayApk(DownloadManager.this.mContext);
                }
            });
        }

        @Override // com.client.platform.opensdk.pay.download.task.DownloadTask.UpdateDownloadInfo
        public void updateDownloadProgress(final long j, final long j2, final long j3) {
            if (DownloadManager.this.mLastProgress != j3) {
                DownloadManager.this.mLastProgress = j3;
                DownloadManager.this.mHandler.post(new Runnable() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DownloadingInfoDialog downloadingInfoDialog = DownloadManager.this.mDownloadingInfoDialog;
                        downloadingInfoDialog.setPercent((FloatDivUtil.div(j, 1048576, 2) + "M") + "/" + (FloatDivUtil.div(j2, 1048576, 2) + "M"));
                        DownloadManager.this.mDownloadingInfoDialog.setProgress((int) j3);
                    }
                });
            }
        }
    };
    private OnBottomBtnClickListener mBottomBtnClickListener = new OnBottomBtnClickListener() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.2
        @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
        public void leftBtnClicked() {
            DownloadManager.this.cancel();
            DownloadManager.this.mDownloadingInfoDialog.dismiss();
            if (DownloadManager.this.mPayTaskResult != null) {
                DownloadManager.this.mPayTaskResult.onTaskResult(PayTask.RESULT_CODE_DOWNLOAD_CANCEL, "");
            }
        }

        @Override // com.client.platform.opensdk.pay.download.dialog.OnBottomBtnClickListener
        public void rightBtnClicked() {
            String str;
            if (1 == DownloadManager.this.mState) {
                DownloadManager downloadManager = DownloadManager.this;
                if ("CN".equals(downloadManager.mCountryCode)) {
                    str = LanUtils.CN.DOWNLOAD_PAUSED;
                } else {
                    str = LanUtils.US.DOWNLOAD_PAUSED;
                }
                downloadManager.chageState(2, str);
                return;
            }
            int i = DownloadManager.this.mState;
            String str2 = LanUtils.CN.DOWNLOADING;
            if (2 == i) {
                DownloadManager downloadManager2 = DownloadManager.this;
                if (!"CN".equals(downloadManager2.mCountryCode)) {
                    str2 = LanUtils.US.DOWNLOADING;
                }
                downloadManager2.chageState(1, str2);
            } else if (3 == DownloadManager.this.mState) {
                DownloadManager downloadManager3 = DownloadManager.this;
                if (!"CN".equals(downloadManager3.mCountryCode)) {
                    str2 = LanUtils.US.DOWNLOADING;
                }
                downloadManager3.chageState(1, str2);
            }
        }
    };
    private Handler mHandler = new Handler();
    private long mLastProgress = -1;

    /* loaded from: classes5.dex */
    public interface DownloadCallback {
        void downloadSuccess();
    }

    public DownloadManager(Context context, String str, IPayTaskResult iPayTaskResult) {
        this.mPayTaskResult = iPayTaskResult;
        this.mContext = context;
        DownloadingInfoDialog downloadingInfoDialog = new DownloadingInfoDialog(context);
        this.mDownloadingInfoDialog = downloadingInfoDialog;
        downloadingInfoDialog.setBottomBtnClickedListener(this.mBottomBtnClickListener);
        this.mCountryCode = str;
    }

    /* access modifiers changed from: private */
    public void cancel() {
        this.mState = 5;
        DownloadTask downloadTask = this.mDownloadTask;
        if (downloadTask != null) {
            downloadTask.stopDownload();
        }
        this.mLastProgress = -1;
    }

    private void getDownloadUrl() {
        new Thread() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.3
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                String str;
                try {
                    new HashMap().put("content-type", HeaderConstant.HEAD_V_APPLICATION_JSON);
                    if ("CN".equals(DownloadManager.this.mCountryCode)) {
                        str = DownloadManager.GET_URL;
                    } else {
                        str = DownloadManager.GET_URL_OVERSEAS + DownloadManager.this.mCountryCode;
                    }
                    HttpURLConnection urlConnecttion = MyHttpClient.getUrlConnecttion(DownloadManager.this.mContext, str);
                    urlConnecttion.setConnectTimeout(30000);
                    urlConnecttion.setReadTimeout(30000);
                    urlConnecttion.setDoInput(true);
                    urlConnecttion.setDoOutput(true);
                    urlConnecttion.setRequestMethod("POST");
                    urlConnecttion.setRequestProperty("content-type", "application/json; charset=UTF-8");
                    OutputStream outputStream = urlConnecttion.getOutputStream();
                    outputStream.write("hail{\"createtime\":\"\",\"ext1\":\"\",\"ext2\":\"\",\"sign\":\"\",\"status\":\"0\",\"type\":\"0\",\"url\":\"\"}ng".getBytes());
                    outputStream.flush();
                    outputStream.close();
                    if (200 == urlConnecttion.getResponseCode()) {
                        InputStream inputStream = urlConnecttion.getInputStream();
                        byte[] bArr = new byte[1012];
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int read = inputStream.read(bArr);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, read);
                        }
                        final String str2 = new String(byteArrayOutputStream.toByteArray());
                        LogUtil.d("mDownloadUrl is " + str2);
                        if (!(5 == DownloadManager.this.mState || 2 == DownloadManager.this.mState)) {
                            DownloadManager.this.mHandler.post(new Runnable() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    String str3;
                                    if (!TextUtils.isEmpty(str2)) {
                                        DownloadManager.this.mDownloadUrl = str2;
                                        DownloadManager.this.chageState(1, "");
                                        return;
                                    }
                                    DownloadManager downloadManager = DownloadManager.this;
                                    if ("CN".equals(downloadManager.mCountryCode)) {
                                        str3 = LanUtils.CN.HINT_DOWNLOAD_FAIL;
                                    } else {
                                        str3 = LanUtils.US.HINT_DOWNLOAD_FAIL;
                                    }
                                    downloadManager.chageState(3, str3);
                                }
                            });
                        }
                        inputStream.close();
                    } else {
                        DownloadManager.this.mHandler.post(new Runnable() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                String str3;
                                DownloadManager downloadManager = DownloadManager.this;
                                if ("CN".equals(downloadManager.mCountryCode)) {
                                    str3 = LanUtils.CN.HINT_DOWNLOAD_FAIL;
                                } else {
                                    str3 = LanUtils.US.HINT_DOWNLOAD_FAIL;
                                }
                                downloadManager.chageState(3, str3);
                            }
                        });
                    }
                    urlConnecttion.disconnect();
                } catch (IOException e) {
                    e.printStackTrace();
                    DownloadManager.this.mHandler.post(new Runnable() { // from class: com.client.platform.opensdk.pay.download.DownloadManager.3.3
                        @Override // java.lang.Runnable
                        public void run() {
                            String str3;
                            DownloadManager downloadManager = DownloadManager.this;
                            if ("CN".equals(downloadManager.mCountryCode)) {
                                str3 = LanUtils.CN.HINT_DOWNLOAD_FAIL;
                            } else {
                                str3 = LanUtils.US.HINT_DOWNLOAD_FAIL;
                            }
                            downloadManager.chageState(3, str3);
                        }
                    });
                }
            }
        }.start();
    }

    private void pause() {
        DownloadTask downloadTask = this.mDownloadTask;
        if (downloadTask != null) {
            downloadTask.pause();
        }
    }

    private void startDownlad() {
        DownloadTask downloadTask = new DownloadTask(this.mContext, this.mUpdateDownloadInfo, this.mDownloadUrl);
        this.mDownloadTask = downloadTask;
        downloadTask.execute(new Void[0]);
    }

    public void chageState(int i, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        this.mState = i;
        String str6 = LanUtils.CN.CANCEL;
        if (i != 1) {
            String str7 = LanUtils.CN.RESUME_DOWNLOAD;
            if (i == 2) {
                DownloadingInfoDialog downloadingInfoDialog = this.mDownloadingInfoDialog;
                if (!"CN".equals(this.mCountryCode)) {
                    str6 = LanUtils.US.CANCEL;
                }
                downloadingInfoDialog.setLeftBtnText(str6);
                DownloadingInfoDialog downloadingInfoDialog2 = this.mDownloadingInfoDialog;
                if (!"CN".equals(this.mCountryCode)) {
                    str7 = LanUtils.US.RESUME_DOWNLOAD;
                }
                downloadingInfoDialog2.setRightBtnText(str7);
                DownloadingInfoDialog downloadingInfoDialog3 = this.mDownloadingInfoDialog;
                if ("CN".equals(this.mCountryCode)) {
                    str4 = LanUtils.CN.DOWNLOAD_PAUSED;
                } else {
                    str4 = LanUtils.US.DOWNLOAD_PAUSED;
                }
                downloadingInfoDialog3.setState(str4);
                this.mDownloadingInfoDialog.setStateTextColor(Colors.new_main_color);
                pause();
            } else if (i == 3) {
                DownloadingInfoDialog downloadingInfoDialog4 = this.mDownloadingInfoDialog;
                if (!"CN".equals(this.mCountryCode)) {
                    str6 = LanUtils.US.CANCEL;
                }
                downloadingInfoDialog4.setLeftBtnText(str6);
                DownloadingInfoDialog downloadingInfoDialog5 = this.mDownloadingInfoDialog;
                if (!"CN".equals(this.mCountryCode)) {
                    str7 = LanUtils.US.RESUME_DOWNLOAD;
                }
                downloadingInfoDialog5.setRightBtnText(str7);
                DownloadingInfoDialog downloadingInfoDialog6 = this.mDownloadingInfoDialog;
                if ("CN".equals(this.mCountryCode)) {
                    str5 = LanUtils.CN.HINT_DOWNLOAD_FAIL;
                } else {
                    str5 = LanUtils.US.HINT_DOWNLOAD_FAIL;
                }
                downloadingInfoDialog6.setState(str5);
                this.mDownloadingInfoDialog.setStateTextColor(Colors.error);
                pause();
            }
        } else {
            DownloadingInfoDialog downloadingInfoDialog7 = this.mDownloadingInfoDialog;
            if (!"CN".equals(this.mCountryCode)) {
                str6 = LanUtils.US.CANCEL;
            }
            downloadingInfoDialog7.setLeftBtnText(str6);
            DownloadingInfoDialog downloadingInfoDialog8 = this.mDownloadingInfoDialog;
            if ("CN".equals(this.mCountryCode)) {
                str2 = LanUtils.CN.PAUSE;
            } else {
                str2 = LanUtils.US.PAUSE;
            }
            downloadingInfoDialog8.setRightBtnText(str2);
            DownloadingInfoDialog downloadingInfoDialog9 = this.mDownloadingInfoDialog;
            if ("CN".equals(this.mCountryCode)) {
                str3 = LanUtils.CN.DOWNLOADING;
            } else {
                str3 = LanUtils.US.DOWNLOADING;
            }
            downloadingInfoDialog9.setState(str3);
            this.mDownloadingInfoDialog.setStateTextColor(Colors.new_main_color);
            if (TextUtils.isEmpty(this.mDownloadUrl)) {
                getDownloadUrl();
            } else {
                startDownlad();
            }
        }
    }

    public void setDownloadCallback(DownloadCallback downloadCallback) {
        this.callback = downloadCallback;
    }

    public void start() {
        chageState(1, "");
        this.mDownloadingInfoDialog.show();
    }
}
