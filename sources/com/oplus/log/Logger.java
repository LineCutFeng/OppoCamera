package com.oplus.log;

import a.a.a.h.c.e;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.cbo;
import com.oplus.aiunit.vision.cco;
import com.oplus.aiunit.vision.fdo;
import com.oplus.aiunit.vision.hco;
import com.oplus.aiunit.vision.jco;
import com.oplus.aiunit.vision.kco;
import com.oplus.aiunit.vision.kdo;
import com.oplus.aiunit.vision.ndo;
import com.oplus.aiunit.vision.rdo;
import com.oplus.aiunit.vision.tco;
import com.oplus.aiunit.vision.v83;
import com.oplus.aiunit.vision.vfo;
import com.oplus.aiunit.vision.wao;
import com.oplus.aiunit.vision.wce;
import com.oplus.aiunit.vision.zdo;
import com.oplus.log.Settings;
import com.oplus.log.uploader.IHttpDelegate;
import com.oplus.log.uploader.UploadManager;
import com.usertrace.cdo.usertrace.domain.dto.UserTraceConfigDto;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes11.dex */
public final class Logger {
    private static boolean mLogPrint = false;
    private static boolean sIsDebug = false;
    private wao mActivityMonitor;
    private tco mCollectLog;
    private fdo mConfig;
    private Context mContext;
    private hco mCrashHandler;
    private ndo mLogAppender;
    private e mNetworkChangeMonitor;
    private rdo mSimpleLog;
    private UploadManager mUploadManager;

    /* loaded from: classes11.dex */
    public static class Builder {
        private Settings mSettings = new Settings();

        private String createPathWithProcessName(Context context, String str) {
            String str2;
            String str3;
            if (kco.b.isEmpty()) {
                if (TextUtils.isEmpty(vfo.f11241a)) {
                    int myPid = Process.myPid();
                    List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
                    if (runningAppProcesses != null && !runningAppProcesses.isEmpty()) {
                        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                            if (runningAppProcessInfo.pid == myPid) {
                                str3 = runningAppProcessInfo.processName;
                                break;
                            }
                        }
                    }
                    str3 = null;
                    vfo.f11241a = str3;
                }
                str2 = vfo.f11241a;
            } else {
                str2 = kco.b;
            }
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            return v83.a(str, "/", str2, "/");
        }

        public Builder consoleLogLevel(int i) {
            this.mSettings.setConsoleLogLevel(i);
            return this;
        }

        public Logger create(Context context) {
            if (TextUtils.isEmpty(this.mSettings.getPath()) || context == null || context.getFilesDir() == null) {
                return null;
            }
            String cacheDir = this.mSettings.getCacheDir();
            if (cacheDir == null || cacheDir.isEmpty()) {
                this.mSettings.setCacheDir(createPathWithProcessName(context, context.getFilesDir().getAbsolutePath()));
            } else {
                this.mSettings.setCacheDir(createPathWithProcessName(context, cacheDir));
            }
            Logger logger = new Logger();
            logger.init(context, this.mSettings);
            return logger;
        }

        public Builder fileExpireDays(int i) {
            this.mSettings.setFileExpireDays(i);
            return this;
        }

        public Builder fileLogLevel(int i) {
            this.mSettings.setFileLogLevel(i);
            return this;
        }

        public Builder logFilePath(String str) {
            this.mSettings.setPath(str);
            this.mSettings.setUploadPath(str);
            return this;
        }

        public Builder logNamePrefix(String str) {
            this.mSettings.setNamePrefix(str);
            return this;
        }

        public Builder mmapCacheDir(String str) {
            this.mSettings.setCacheDir(str);
            return this;
        }

        public Builder setImeiProvider(Settings.IImeiProvider iImeiProvider) {
            this.mSettings.setImeiProvider(iImeiProvider);
            return this;
        }

        public Builder setOpenIdProvider(Settings.IOpenIdProvider iOpenIdProvider) {
            this.mSettings.setOpenIdProvider(iOpenIdProvider);
            return this;
        }

        public Builder setProcessName(String str) {
            kco.b = str;
            return this;
        }

        public Builder setTracePkg(String str) {
            this.mSettings.setTracePkg(str);
            return this;
        }

        public Builder withHttpDelegate(IHttpDelegate iHttpDelegate) {
            this.mSettings.setHttpDelegate(iHttpDelegate);
            return this;
        }
    }

    private void closeCollects() {
        e eVar = this.mNetworkChangeMonitor;
        if (eVar != null) {
            try {
                this.mContext.unregisterReceiver(eVar);
            } catch (Exception e) {
                if (isDebug()) {
                    e.printStackTrace();
                }
            }
            this.mNetworkChangeMonitor = null;
        }
        wao wao = this.mActivityMonitor;
        if (wao != null) {
            Context context = this.mContext;
            if (context != null) {
                ((Application) context.getApplicationContext()).unregisterActivityLifecycleCallbacks(wao.b);
            }
            this.mActivityMonitor = null;
        }
        this.mContext = null;
    }

    private void initCollects() {
        long j;
        wao wao = new wao();
        this.mActivityMonitor = wao;
        Context context = this.mContext;
        tco tco = this.mCollectLog;
        if (context != null) {
            ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(wao.b);
            ArrayList arrayList = new ArrayList();
            wao.f11625a = arrayList;
            arrayList.add(new cbo(tco));
        }
        if (this.mCrashHandler == null) {
            hco hco = new hco(this.mCollectLog);
            this.mCrashHandler = hco;
            hco.f5021a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(hco);
        }
        e eVar = new e(this.mCollectLog);
        this.mNetworkChangeMonitor = eVar;
        Context context2 = this.mContext;
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context2.registerReceiver(eVar, intentFilter, 2);
        } catch (Throwable unused) {
        }
        tco tco2 = this.mCollectLog;
        Context context3 = this.mContext;
        HashMap hashMap = new HashMap();
        hashMap.put(ExifInterface.TAG_MODEL, Build.PRODUCT);
        hashMap.put("BrandOS_version", zdo.a());
        hashMap.put("SDK_version", Build.VERSION.RELEASE);
        hashMap.put("ROM_version", Build.DISPLAY);
        HashMap hashMap2 = new HashMap();
        try {
            Method method = Class.forName("android.os.Process").getMethod("readProcLines", String.class, String[].class, long[].class);
            if (method != null) {
                Object[] objArr = new Object[3];
                String[] strArr = wce.f11650a;
                long[] jArr = new long[7];
                jArr[0] = 30;
                jArr[1] = -30;
                objArr[0] = new String("/proc/meminfo");
                objArr[1] = strArr;
                objArr[2] = jArr;
                method.invoke(null, objArr);
                for (int i = 0; i < 7; i++) {
                    hashMap2.put(strArr[i], Long.valueOf(jArr[i]));
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | SecurityException | InvocationTargetException unused2) {
            hashMap2 = null;
        }
        hashMap.put("RAMSize", String.valueOf(hashMap2.get("MemTotal:")));
        File dataDirectory = Environment.getDataDirectory();
        if (dataDirectory == null) {
            j = -1;
        } else {
            j = dataDirectory.getUsableSpace();
        }
        hashMap.put("InternalFreeSpace", String.valueOf(j / 1024));
        hashMap.put("App_version", kco.b(context3));
        if (-1 == kco.c && context3 != null) {
            try {
                kco.c = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionCode;
            } catch (Exception e) {
                if (isDebug()) {
                    e.printStackTrace();
                }
            }
        }
        hashMap.put("App_versioncode", String.valueOf(kco.c));
        if (tco2 != null) {
            ((jco) tco2).a(new cco("BASE_INFO", "record_base_info", (byte) 4, null, hashMap));
        }
    }

    public static boolean isDebug() {
        return sIsDebug;
    }

    public static boolean isPrint() {
        return mLogPrint;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public static void setDebug(boolean z) {
        sIsDebug = z;
    }

    public static void setLogPrint(boolean z) {
        mLogPrint = z;
    }

    public void checkUpload(String str, String str2, UploadManager.UploadCheckerListener uploadCheckerListener) {
        UploadManager uploadManager = this.mUploadManager;
        if (uploadManager != null) {
            uploadManager.sendMessageForUploadChecker(str, str2, uploadCheckerListener);
        }
    }

    public void deleteLogFile() {
        File[] allFiles = getAllFiles();
        if (allFiles != null) {
            for (File file : allFiles) {
                if (file != null) {
                    file.delete();
                }
            }
        }
    }

    public void exit() {
        this.mUploadManager = null;
        this.mSimpleLog = null;
        this.mCollectLog = null;
        closeCollects();
        this.mLogAppender = null;
    }

    public void flush(boolean z) {
        ndo ndo = this.mLogAppender;
        if (ndo == null) {
            return;
        }
        if (z) {
            ndo.a();
            return;
        }
        kdo kdo = ndo.f7564a;
        if (kdo != null) {
            try {
                kdo.f6275a.a(null);
            } catch (Exception e) {
                if (isDebug()) {
                    e.printStackTrace();
                }
            }
        }
    }

    public File[] getAllFiles() {
        File file = new File(this.mConfig.b);
        if (!file.exists() || file.isFile()) {
            return null;
        }
        return file.listFiles();
    }

    public ISimpleLog getSimpleLog() {
        rdo rdo = this.mSimpleLog;
        if (rdo != null) {
            return rdo;
        }
        return new rdo(null);
    }

    public void init(Context context, Settings settings) {
        if (settings == null) {
            settings = new Settings();
        }
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            this.mContext = applicationContext;
            Object obj = kco.f6263a;
            if (applicationContext != null) {
                kco.e = applicationContext.getApplicationContext();
            }
        }
        String cacheDir = settings.getCacheDir();
        String path = settings.getPath();
        long fileExpireDays = ((long) settings.getFileExpireDays()) * TextUtil.ONE_DAY;
        String namePrefix = settings.getNamePrefix();
        byte[] bytes = "0123456789012345".getBytes();
        byte[] bytes2 = "0123456789012345".getBytes();
        fdo fdo = new fdo();
        fdo.f4091a = cacheDir;
        fdo.b = path;
        fdo.d = 2097152;
        fdo.f = 52428800;
        fdo.e = fileExpireDays;
        fdo.g = bytes;
        fdo.h = bytes2;
        fdo.c = namePrefix;
        this.mConfig = fdo;
        ndo ndo = new ndo(fdo);
        this.mLogAppender = ndo;
        rdo rdo = new rdo(ndo);
        this.mSimpleLog = rdo;
        rdo.setFileLogLevel(settings.getFileLogLevel());
        this.mSimpleLog.setConsoleLogLevel(settings.getConsoleLogLevel());
        UploadManager uploadManager = new UploadManager(settings);
        this.mUploadManager = uploadManager;
        uploadManager.setIAppender(this.mLogAppender);
        this.mCollectLog = new jco(this.mLogAppender);
        this.mSimpleLog.d("NearX-HLog", "sdk version : 4.0.9.6");
        initCollects();
    }

    public void reportUpload(String str, String str2, long j, long j2, boolean z, String str3, String str4, String str5, String str6) {
        if (this.mUploadManager != null) {
            this.mUploadManager.sendMessageForReport(new UploadManager.ReportBody(str, j, j2, z, str2, str3, str4, str5, str6), 0);
        }
    }

    public void setConsoleLogLevel(int i) {
        rdo rdo = this.mSimpleLog;
        if (rdo != null) {
            rdo.setConsoleLogLevel(i);
        }
    }

    public void setFileLogLevel(int i) {
        rdo rdo = this.mSimpleLog;
        if (rdo != null) {
            rdo.setFileLogLevel(i);
        }
    }

    public void setProcessName(String str) {
        kco.b = str;
    }

    public void setReporterListener(UploadManager.ReportUploaderListener reportUploaderListener) {
        UploadManager uploadManager = this.mUploadManager;
        if (uploadManager != null) {
            uploadManager.setReporterListener(reportUploaderListener);
        }
    }

    public void setUploaderListener(UploadManager.UploaderListener uploaderListener) {
        UploadManager uploadManager = this.mUploadManager;
        if (uploadManager != null) {
            uploadManager.setUploaderListener(uploaderListener);
        }
    }

    public boolean shouldUpload(UserTraceConfigDto userTraceConfigDto, String str, String str2) {
        if (userTraceConfigDto == null) {
            return false;
        }
        if (TextUtils.equals(str, userTraceConfigDto.getOpenId()) || TextUtils.equals(str2, userTraceConfigDto.getImei())) {
            return true;
        }
        return false;
    }

    public void upload(String str, String str2, long j, long j2, boolean z, String str3) {
        if (this.mUploadManager != null) {
            this.mUploadManager.sendMessageForUpload(new UploadManager.UploadBody(str, j, j2, z, str2, str3), 0);
        }
    }

    private Logger() {
    }
}
