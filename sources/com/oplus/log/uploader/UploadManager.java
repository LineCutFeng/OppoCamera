package com.oplus.log.uploader;

import a.a.a.j.f;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ado;
import com.oplus.aiunit.vision.deo;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.kco;
import com.oplus.aiunit.vision.kdo;
import com.oplus.aiunit.vision.lbo;
import com.oplus.aiunit.vision.ndo;
import com.oplus.aiunit.vision.uco;
import com.oplus.aiunit.vision.vdo;
import com.oplus.log.ISimpleLog;
import com.oplus.log.Logger;
import com.oplus.log.Settings;
import com.oplus.log.log.AndroidLog;
import com.oplus.tblplayer.IMediaPlayer;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import java.io.File;
import java.io.IOException;

/* loaded from: classes11.dex */
public class UploadManager {
    private static final String REPORT_TAG = "report_log_info";
    private static final String UPLOAD_TAG = "upload_log_info";
    private ado mAppender;
    private UploadHandler mHandler;
    private IHttpDelegate mIHttpDelegate;
    private ReportUploaderListener mReportUploaderListener;
    private Settings mSettings;
    private UploaderListener mUploaderListener;
    private String zipLogPath;
    private ISimpleLog mLog = new AndroidLog();
    private int mCount = 0;

    /* loaded from: classes11.dex */
    public static class ReportBody {
        public String MDPName;
        public String MDPValue;
        public String business;
        public long endTime;
        public String reportReason;
        public String specificId;
        public long startTime;
        public String subType;
        public boolean useWifi;

        public ReportBody(String str, long j, long j2, boolean z, String str2, String str3, String str4, String str5, String str6) {
            this.business = str;
            this.startTime = j;
            this.endTime = j2;
            this.useWifi = z;
            this.specificId = str2;
            this.subType = str3;
            this.MDPName = str4;
            this.reportReason = str5;
            this.MDPValue = str6;
        }
    }

    /* loaded from: classes11.dex */
    public interface ReportUploaderListener {
        void onReporterFailed(String str, ReportBody reportBody);

        void onReporterSuccess(ResponseWrapper responseWrapper);
    }

    /* loaded from: classes11.dex */
    public static class UploadBody {
        public String business;
        public long endTime;
        public long startTime;
        public String subType;
        public String traceId;
        public boolean useWifi;

        public UploadBody(String str, long j, long j2, boolean z, String str2, String str3) {
            this.business = str;
            this.startTime = j;
            this.endTime = j2;
            this.useWifi = z;
            this.traceId = str2;
            this.subType = str3;
        }
    }

    /* loaded from: classes11.dex */
    public class UploadCheckBody {
        public String business;
        public String subType;
        public UploadCheckerListener uploadCheckerListener;

        public UploadCheckBody(String str, String str2) {
            this.business = str;
            this.subType = str2;
        }

        public void setUploadCheckerListener(UploadCheckerListener uploadCheckerListener) {
            this.uploadCheckerListener = uploadCheckerListener;
        }
    }

    /* loaded from: classes11.dex */
    public interface UploadCheckerListener {
        void onDontNeedUpload(String str);

        void onNeedUpload(UserTraceConfigDto userTraceConfigDto);
    }

    /* loaded from: classes11.dex */
    public class UploadHandler extends Handler {
        public UploadHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            Object obj = message.obj;
            if (obj instanceof UploadBody) {
                UploadManager.this.uploadFile((UploadBody) obj);
            } else if (obj instanceof ReportBody) {
                UploadManager.this.reportUploadFile((ReportBody) obj);
            } else if (obj instanceof UploadCheckBody) {
                UploadCheckBody uploadCheckBody = (UploadCheckBody) obj;
                UploadManager.this.doUploadChecker(uploadCheckBody.business, uploadCheckBody.subType, uploadCheckBody.uploadCheckerListener);
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface UploaderListener {
        void onUploaderFailed(String str);

        void onUploaderSuccess();
    }

    /* loaded from: classes11.dex */
    public class a implements lbo.a {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ UploadBody f15938a;

        public a(UploadBody uploadBody) {
            this.f15938a = uploadBody;
        }

        @Override // com.oplus.aiunit.vision.lbo.a
        public void a(int i, File file) {
            UploadManager.this.doUpload(this.f15938a, i, file);
        }

        @Override // com.oplus.aiunit.vision.lbo.a
        public void a(int i, String str) {
            UploadManager.this.uploadFailed(this.f15938a, i, str);
        }
    }

    /* loaded from: classes11.dex */
    public class b implements f.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ReportBody f15939a;

        /* loaded from: classes11.dex */
        public class a implements lbo.a {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.lbo.a
            public void a(int i, File file) {
                b bVar = b.this;
                UploadManager.this.doReportUpload(bVar.f15939a, i, file);
            }

            @Override // com.oplus.aiunit.vision.lbo.a
            public void a(int i, String str) {
                b bVar = b.this;
                UploadManager.this.reportUploadFailed(bVar.f15939a, i, str);
            }
        }

        public b(ReportBody reportBody) {
            this.f15939a = reportBody;
        }

        @Override // a.a.a.j.f.b
        public void a() {
            ReportBody reportBody = this.f15939a;
            lbo.a(reportBody.startTime, reportBody.endTime, UploadManager.this.mSettings, UploadManager.this.zipLogPath, this.f15939a.specificId, new a());
        }
    }

    public UploadManager(Settings settings) {
        this.zipLogPath = null;
        this.mSettings = settings == null ? new Settings() : settings;
        StringBuilder sb = new StringBuilder();
        sb.append(this.mSettings.getUploadPath());
        this.zipLogPath = vdo.a(sb, File.separator, ".zip");
        if (this.mSettings.getHttpDelegate() != null) {
            this.mIHttpDelegate = this.mSettings.getHttpDelegate();
        }
        initThread();
    }

    /* access modifiers changed from: private */
    public void doReportUpload(ReportBody reportBody, int i, File file) {
        String str;
        String str2;
        ReportBody reportBody2;
        IOException e;
        String str3;
        Exception e2;
        String str4;
        String str5 = "";
        if (this.mIHttpDelegate == null) {
            str = "report upload fail : HttpDelegate is null";
        } else {
            str = str5;
        }
        if (reportBody == null) {
            str = "report upload fail : reportBody is null";
        }
        if (file == null) {
            str = "report upload fail : file is null";
        }
        if (!TextUtils.isEmpty(str)) {
            this.mLog.e(REPORT_TAG, str);
            ReportUploaderListener reportUploaderListener = this.mReportUploaderListener;
            if (reportUploaderListener != null) {
                reportUploaderListener.onReporterFailed(str, reportBody);
                return;
            }
            return;
        }
        try {
            try {
                try {
                    if (TextUtils.isEmpty(this.mSettings.getTracePkg())) {
                        Context context = kco.e;
                        if (context != null) {
                            str5 = context.getPackageName();
                        }
                    } else {
                        str5 = this.mSettings.getTracePkg();
                    }
                    String str6 = reportBody.business;
                    String str7 = reportBody.specificId;
                    String name = file.getName();
                    String str8 = reportBody.subType;
                    Settings.IImeiProvider imeiProvider = this.mSettings.getImeiProvider();
                    Settings.IOpenIdProvider openIdProvider = this.mSettings.getOpenIdProvider();
                    String str9 = reportBody.MDPName;
                    String str10 = reportBody.reportReason;
                    long j = reportBody.endTime;
                    String str11 = this.zipLogPath;
                    str3 = REPORT_TAG;
                    try {
                        try {
                            String f = deo.f(str6, str7, name, i, "", str8, imeiProvider, openIdProvider, str5, str9, str10, j, str11, reportBody.MDPValue, this.mLog);
                            this.mLog.d("NearX-HLog", "doReportUpload Code: " + f);
                            ResponseWrapper uploadFile = this.mIHttpDelegate.uploadFile(f, file);
                            if (uploadFile == null || uploadFile.getStatusCode() != 200) {
                                if (uploadFile == null) {
                                    str4 = "report upload error:response is null";
                                } else {
                                    str4 = "report upload error:response code is " + uploadFile.getStatusCode() + ", msg is " + uploadFile.getMessage();
                                }
                                reportBody2 = reportBody;
                                try {
                                    reportUploadFailed(reportBody2, IMediaPlayer.MEDIA_ERROR_TIMED_OUT, str4);
                                } catch (IOException e3) {
                                    e = e3;
                                    str2 = str3;
                                    reportUploadFailed(reportBody2, -111, e.toString());
                                    this.mLog.e(str2, "report upload network io exception:" + e.toString());
                                    if (Logger.isDebug()) {
                                        e.printStackTrace();
                                    }
                                } catch (Exception e4) {
                                    e2 = e4;
                                    reportUploadFailed(reportBody2, -111, e2.toString());
                                    this.mLog.e(str3, "report upload network exception:" + e2.toString());
                                    if (Logger.isDebug()) {
                                        e2.printStackTrace();
                                    }
                                }
                            } else {
                                reportUploadSuccess(uploadFile);
                            }
                        } catch (IOException e5) {
                            e = e5;
                            reportBody2 = reportBody;
                        } catch (Exception e6) {
                            e2 = e6;
                            reportBody2 = reportBody;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        reportBody2 = reportBody;
                    } catch (Exception e8) {
                        e2 = e8;
                        reportBody2 = reportBody;
                    }
                } catch (IOException e9) {
                    e = e9;
                    reportBody2 = reportBody;
                    str3 = REPORT_TAG;
                }
            } catch (Exception e10) {
                e2 = e10;
                reportBody2 = reportBody;
                str3 = REPORT_TAG;
            }
        } catch (IOException e11) {
            e = e11;
            reportBody2 = reportBody;
            str2 = REPORT_TAG;
        }
    }

    /* access modifiers changed from: private */
    public void doUpload(UploadBody uploadBody, int i, File file) {
        String str;
        String str2;
        String str3 = "";
        if (this.mIHttpDelegate == null) {
            str = "upload fail : HttpDelegate is null";
        } else {
            str = str3;
        }
        if (uploadBody == null) {
            str = "upload fail : uploadBody is null";
        }
        if (file == null) {
            str = "upload fail : file is null";
        }
        if (!TextUtils.isEmpty(str)) {
            this.mLog.e(UPLOAD_TAG, str);
            UploaderListener uploaderListener = this.mUploaderListener;
            if (uploaderListener != null) {
                uploaderListener.onUploaderFailed(str);
                return;
            }
            return;
        }
        try {
            if (TextUtils.isEmpty(this.mSettings.getTracePkg())) {
                Context context = kco.e;
                if (context != null) {
                    str3 = context.getPackageName();
                }
            } else {
                str3 = this.mSettings.getTracePkg();
            }
            String e = deo.e(uploadBody.business, uploadBody.traceId, file.getName(), i, "", uploadBody.subType, this.mSettings.getImeiProvider(), this.mSettings.getOpenIdProvider(), str3);
            this.mLog.d("NearX-HLog", "doUpload Code: " + e);
            ResponseWrapper uploadFile = this.mIHttpDelegate.uploadFile(e, file);
            if (uploadFile == null || uploadFile.getStatusCode() != 200) {
                if (uploadFile == null) {
                    str2 = "upload error:response is null";
                } else {
                    str2 = "upload error:response code is " + uploadFile.getStatusCode() + ", msg is " + uploadFile.getMessage();
                }
                uploadFailed(uploadBody, IMediaPlayer.MEDIA_ERROR_TIMED_OUT, str2);
                return;
            }
            uploadSuccess();
        } catch (IOException e2) {
            uploadFailed(uploadBody, -111, e2.toString());
            this.mLog.e(UPLOAD_TAG, "upload network io exception:" + e2.toString());
            if (Logger.isDebug()) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            uploadFailed(uploadBody, -111, e3.toString());
            this.mLog.e(UPLOAD_TAG, "upload network exception:" + e3.toString());
            if (Logger.isDebug()) {
                e3.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: private */
    public void doUploadChecker(String str, String str2, UploadCheckerListener uploadCheckerListener) {
        String str3;
        if (this.mIHttpDelegate == null) {
            this.mLog.e(UPLOAD_TAG, "check upload failed : HttpDelegate is null");
            return;
        }
        try {
            if (TextUtils.isEmpty(this.mSettings.getTracePkg())) {
                Context context = kco.e;
                if (context != null) {
                    str3 = context.getPackageName();
                } else {
                    str3 = "";
                }
            } else {
                str3 = this.mSettings.getTracePkg();
            }
            String d = deo.d(str, str2, this.mSettings.getImeiProvider(), this.mSettings.getOpenIdProvider(), str3);
            ISimpleLog iSimpleLog = this.mLog;
            iSimpleLog.d("NearX-HLog", "doUploadChecker: " + d);
            UserTraceConfigDto checkUpload = this.mIHttpDelegate.checkUpload(d);
            if (checkUpload == null || (TextUtils.isEmpty(checkUpload.getImei()) && TextUtils.isEmpty(checkUpload.getOpenId()))) {
                if (uploadCheckerListener != null) {
                    uploadCheckerListener.onDontNeedUpload("userTraceConfigDto or device id is empty");
                }
            } else if (uploadCheckerListener != null) {
                this.mLog.w(UPLOAD_TAG, "need upload log");
                uploadCheckerListener.onNeedUpload(checkUpload);
            }
        } catch (Exception e) {
            if (uploadCheckerListener != null) {
                uploadCheckerListener.onDontNeedUpload(e.toString());
            }
        }
    }

    private void initThread() {
        HandlerThread handlerThread = new HandlerThread(getClass().getName());
        handlerThread.start();
        this.mHandler = new UploadHandler(handlerThread.getLooper());
    }

    private void reportErrorCode(ReportBody reportBody, int i, String str) {
        String str2;
        Exception e;
        String tracePkg;
        String str3;
        String str4;
        String str5;
        Settings.IImeiProvider imeiProvider;
        Settings.IOpenIdProvider openIdProvider;
        String str6;
        String str7;
        long j;
        String str8;
        String str9;
        if (this.mIHttpDelegate == null) {
            this.mLog.e(REPORT_TAG, "upload code error : HttpDelegate is null");
        } else if (reportBody == null) {
            this.mLog.e(REPORT_TAG, "upload code error : UploadBody is null");
        } else {
            try {
                if (TextUtils.isEmpty(this.mSettings.getTracePkg())) {
                    Context context = kco.e;
                    if (context != null) {
                        tracePkg = context.getPackageName();
                    } else {
                        tracePkg = "";
                    }
                } else {
                    tracePkg = this.mSettings.getTracePkg();
                }
                str3 = reportBody.business;
                str4 = reportBody.specificId;
                str5 = reportBody.subType;
                imeiProvider = this.mSettings.getImeiProvider();
                openIdProvider = this.mSettings.getOpenIdProvider();
                str6 = reportBody.MDPName;
                str7 = reportBody.reportReason;
                j = reportBody.endTime;
                str8 = this.zipLogPath;
                str9 = reportBody.MDPValue;
                str2 = REPORT_TAG;
            } catch (Exception e2) {
                e = e2;
                str2 = REPORT_TAG;
            }
            try {
                String f = deo.f(str3, str4, "", i, str, str5, imeiProvider, openIdProvider, tracePkg, str6, str7, j, str8, str9, this.mLog);
                ISimpleLog iSimpleLog = this.mLog;
                iSimpleLog.d("NearX-HLog", "reportUpload Error Code: " + f);
                this.mIHttpDelegate.uploadCode(f);
            } catch (Exception e3) {
                e = e3;
                ISimpleLog iSimpleLog2 = this.mLog;
                iSimpleLog2.e(str2, "upload code error:" + e.toString());
            }
        }
    }

    /* access modifiers changed from: private */
    public void reportUploadFailed(ReportBody reportBody, int i, String str) {
        File a2 = e01.a(this.zipLogPath);
        if (a2 != null) {
            lbo.b(a2);
        }
        int i2 = this.mCount;
        if (i2 >= 3) {
            this.mLog.w(REPORT_TAG, "report upload failed");
            this.mCount = 0;
            ReportUploaderListener reportUploaderListener = this.mReportUploaderListener;
            if (reportUploaderListener != null) {
                reportUploaderListener.onReporterFailed("run out of retry:" + str, reportBody);
            }
            reportErrorCode(reportBody, i, str);
            return;
        }
        int i3 = i2 + 1;
        this.mCount = i3;
        sendMessageForReport(reportBody, i3 * 2000);
    }

    /* access modifiers changed from: private */
    public void reportUploadFile(ReportBody reportBody) {
        if (!reportBody.useWifi || uco.b()) {
            try {
                ado ado = this.mAppender;
                if (ado != null) {
                    b bVar = new b(reportBody);
                    kdo kdo = ((ndo) ado).f7564a;
                    if (kdo != null) {
                        try {
                            kdo.f6275a.a(bVar);
                        } catch (Exception e) {
                            if (Logger.isDebug()) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                reportUploadFailed(reportBody, -1, e2.toString());
            }
        } else {
            this.mLog.w(REPORT_TAG, "upload task need wifi connect");
            reportErrorCode(reportBody, -121, "upload task need wifi connect");
            ReportUploaderListener reportUploaderListener = this.mReportUploaderListener;
            if (reportUploaderListener != null) {
                reportUploaderListener.onReporterFailed("upload task need wifi connect", reportBody);
            }
        }
    }

    private void reportUploadSuccess(ResponseWrapper responseWrapper) {
        this.mCount = 0;
        File a2 = e01.a(this.zipLogPath);
        if (a2 != null) {
            lbo.b(a2);
        }
        ReportUploaderListener reportUploaderListener = this.mReportUploaderListener;
        if (reportUploaderListener != null) {
            reportUploaderListener.onReporterSuccess(responseWrapper);
        }
    }

    private void uploadErrorCode(UploadBody uploadBody, int i, String str) {
        String tracePkg;
        if (this.mIHttpDelegate == null) {
            this.mLog.e(UPLOAD_TAG, "upload code error : HttpDelegate is null");
        } else if (uploadBody == null) {
            this.mLog.e(UPLOAD_TAG, "upload code error : UploadBody is null");
        } else {
            try {
                if (TextUtils.isEmpty(this.mSettings.getTracePkg())) {
                    Context context = kco.e;
                    if (context != null) {
                        tracePkg = context.getPackageName();
                    } else {
                        tracePkg = "";
                    }
                } else {
                    tracePkg = this.mSettings.getTracePkg();
                }
                String e = deo.e(uploadBody.business, uploadBody.traceId, "", i, str, uploadBody.subType, this.mSettings.getImeiProvider(), this.mSettings.getOpenIdProvider(), tracePkg);
                ISimpleLog iSimpleLog = this.mLog;
                iSimpleLog.d("NearX-HLog", "upload Error Code: " + e);
                this.mIHttpDelegate.uploadCode(e);
            } catch (Exception e2) {
                ISimpleLog iSimpleLog2 = this.mLog;
                iSimpleLog2.e(UPLOAD_TAG, "upload code error:" + e2.toString());
                if (Logger.isDebug()) {
                    e2.printStackTrace();
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void uploadFailed(UploadBody uploadBody, int i, String str) {
        File a2 = e01.a(this.zipLogPath);
        if (a2 != null) {
            lbo.b(a2);
        }
        int i2 = this.mCount;
        if (i2 >= 3) {
            this.mLog.w(UPLOAD_TAG, "upload failed");
            this.mCount = 0;
            UploaderListener uploaderListener = this.mUploaderListener;
            if (uploaderListener != null) {
                uploaderListener.onUploaderFailed("run out of retry:" + str);
            }
            uploadErrorCode(uploadBody, i, str);
            return;
        }
        int i3 = i2 + 1;
        this.mCount = i3;
        sendMessageForUpload(uploadBody, i3 * 2000);
    }

    /* access modifiers changed from: private */
    public void uploadFile(UploadBody uploadBody) {
        if (!uploadBody.useWifi || uco.b()) {
            try {
                ado ado = this.mAppender;
                if (ado != null) {
                    ((ndo) ado).a();
                }
                lbo.a(uploadBody.startTime, uploadBody.endTime, this.mSettings, this.zipLogPath, uploadBody.traceId, new a(uploadBody));
            } catch (Exception e) {
                uploadFailed(uploadBody, -1, e.toString());
            }
        } else {
            this.mLog.w(UPLOAD_TAG, "upload task need wifi connect");
            uploadErrorCode(uploadBody, -121, "upload task need wifi connect");
            UploaderListener uploaderListener = this.mUploaderListener;
            if (uploaderListener != null) {
                uploaderListener.onUploaderFailed("upload task need wifi connect");
            }
        }
    }

    private void uploadSuccess() {
        this.mCount = 0;
        File a2 = e01.a(this.zipLogPath);
        if (a2 != null) {
            lbo.b(a2);
        }
        UploaderListener uploaderListener = this.mUploaderListener;
        if (uploaderListener != null) {
            uploaderListener.onUploaderSuccess();
        }
    }

    public ReportUploaderListener getReporterListener() {
        return this.mReportUploaderListener;
    }

    public UploaderListener getUploaderListener() {
        return this.mUploaderListener;
    }

    public void sendMessageForReport(ReportBody reportBody, int i) {
        Message obtain = Message.obtain();
        obtain.obj = reportBody;
        this.mHandler.sendMessageDelayed(obtain, (long) i);
    }

    public void sendMessageForUpload(UploadBody uploadBody, int i) {
        Message obtain = Message.obtain();
        obtain.obj = uploadBody;
        this.mHandler.sendMessageDelayed(obtain, (long) i);
    }

    public void sendMessageForUploadChecker(String str, String str2, UploadCheckerListener uploadCheckerListener) {
        UploadCheckBody uploadCheckBody = new UploadCheckBody(str, str2);
        uploadCheckBody.setUploadCheckerListener(uploadCheckerListener);
        Message obtain = Message.obtain();
        obtain.obj = uploadCheckBody;
        this.mHandler.sendMessage(obtain);
    }

    public void setHttpDelegate(IHttpDelegate iHttpDelegate) {
        if (iHttpDelegate != null) {
            this.mIHttpDelegate = iHttpDelegate;
        }
    }

    public void setIAppender(ado ado) {
        if (ado != null) {
            this.mAppender = ado;
        }
    }

    public void setReporterListener(ReportUploaderListener reportUploaderListener) {
        this.mReportUploaderListener = reportUploaderListener;
    }

    public void setUploaderListener(UploaderListener uploaderListener) {
        this.mUploaderListener = uploaderListener;
    }
}
