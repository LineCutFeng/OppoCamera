package com.client.platform.opensdk.pay.download.task;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.client.platform.opensdk.pay.download.util.PrefUtil;
import com.client.platform.opensdk.pay.download.util.Util;
import java.io.File;

/* loaded from: classes5.dex */
public class DownloadTask extends AsyncTask<Void, Long, Boolean> {
    private static final int BACK_SIZE = 1024;
    public static final int COMPLETE = 2;
    public static final int DOWNLOADING = 0;
    public static final int DOWNLOAD_PAUSE = 1;
    public static final int DOWNLOAD_RECOVER = 3;
    public static final int MSG_WHAT_UPDATE_PROGRESS = 111222333;
    public static final int NOTIFY_UPGRADE = 10011;
    private static final String TAG = "DownloadTask";
    private boolean isFirstDowload;
    private Context mContext;
    public int mDownladStatus;
    String mDownloadUrl;
    private UpdateDownloadInfo mListener;
    long progress;
    int retryTime = 0;
    private long fileSize = 0;
    private long downSize = 0;
    public boolean doingRequest = false;
    boolean bStop = false;

    /* loaded from: classes5.dex */
    public interface UpdateDownloadInfo {
        void downloadFail();

        void downloadSuccess(String str);

        void updateDownloadProgress(long j, long j2, long j3);
    }

    public DownloadTask(Context context, UpdateDownloadInfo updateDownloadInfo, String str) {
        this.progress = 0;
        this.isFirstDowload = true;
        this.mContext = context;
        this.mListener = updateDownloadInfo;
        this.mDownloadUrl = str;
        this.isFirstDowload = true;
        String downloadProgress = PrefUtil.getDownloadProgress(this.mContext);
        if (!TextUtils.isEmpty(downloadProgress)) {
            this.progress = Long.parseLong(downloadProgress);
        }
    }

    private void setDownLoadData() {
        Context context = this.mContext;
        PrefUtil.setDownloadProgress(context, "" + this.progress);
        Context context2 = this.mContext;
        PrefUtil.setDownloadStatus(context2, "" + this.mDownladStatus);
    }

    public void doDownFail() {
        if (this.downSize < this.fileSize) {
            this.mDownladStatus = 1;
            setDownLoadData();
            this.doingRequest = false;
        }
    }

    @Override // android.os.AsyncTask
    public void onCancelled() {
        stopDownload();
        super.onCancelled();
    }

    public void pause() {
        this.bStop = true;
    }

    public void stopDownload() {
        this.bStop = true;
        File file = new File(Util.getDownloadPath(this.mContext));
        if (file.exists()) {
            file.delete();
        }
        PrefUtil.removeDownloadFileSize(this.mContext);
        PrefUtil.removeDownloadProgress(this.mContext);
        PrefUtil.removeDownloadStatus(this.mContext);
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:(2:338|241)|314|212|240|335|241) */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x03c8  */
    /* JADX WARNING: Removed duplicated region for block: B:221:0x03f2  */
    /* JADX WARNING: Removed duplicated region for block: B:230:0x0417  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x043c  */
    /* JADX WARNING: Removed duplicated region for block: B:328:0x0402 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x0427 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:333:0x03b3 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:334:0x03dd A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Boolean doInBackground(java.lang.Void... r23) {
        /*
        // Method dump skipped, instructions count: 1116
        */
        throw new UnsupportedOperationException("Method not decompiled: com.client.platform.opensdk.pay.download.task.DownloadTask.doInBackground(java.lang.Void[]):java.lang.Boolean");
    }

    public void onPostExecute(Boolean bool) {
        if (!bool.booleanValue()) {
            try {
                this.mListener.downloadFail();
            } catch (Exception unused) {
            }
        } else if (this.mDownladStatus == 2) {
            PrefUtil.removeDownloadFileSize(this.mContext);
            PrefUtil.removeDownloadProgress(this.mContext);
            PrefUtil.removeDownloadStatus(this.mContext);
            this.mListener.downloadSuccess(Util.getDownloadPath(this.mContext));
        }
        super.onPostExecute((DownloadTask) bool);
    }

    public void onProgressUpdate(Long... lArr) {
        super.onProgressUpdate((Object[]) lArr);
    }
}
