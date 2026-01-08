package com.heytap.cloudkit.libsync.io.transfer.download;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.file.CloudFileIOUtil;
import com.heytap.cloudkit.libsync.push.CloudPushMessage;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.fu;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.wdo;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.File;

/* loaded from: classes6.dex */
public class CloudDownloadCacheUtil {
    private static final int MAX_FILE_NAME_LEN = 155;
    private static final String TAG = "CloudDownloadCacheUtil";

    /* loaded from: classes6.dex */
    public interface IDeleteDownloadCacheFile {
        boolean isDelete(File file);
    }

    public static long availableStorage() {
        if (!isExternalStorageAvailable()) {
            CloudIOLogger.e(TAG, "availableStorage not isExternalStorageAvailable, getExternalStorageState:" + Environment.getExternalStorageState());
            return -3;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            CloudIOLogger.e(TAG, "availableStorage getExternalCacheDir is null");
            return -2;
        }
        try {
            StatFs statFs = new StatFs(externalStorageDirectory.getPath());
            long blockSizeLong = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
            CloudIOLogger.d(TAG, "availableStorage total= " + blockSizeLong);
            return blockSizeLong;
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "availableStorage e= " + e);
            return -1;
        }
    }

    public static void deleteAllDownloadCacheFile(Context context) {
        deleteDownloadCacheFile(context, new c());
        deleteCloudKitDownloadInternalDir(context, new d());
    }

    private static int deleteCloudKitDownloadInternalDir(Context context, IDeleteDownloadCacheFile iDeleteDownloadCacheFile) {
        CloudConfig cloudConfig = tsb.c;
        if (cloudConfig == null || cloudConfig.getModuleDownloadStorageInDataDirSet().isEmpty()) {
            return 0;
        }
        int i = 0;
        for (String str : tsb.c.getModuleDownloadStorageInDataDirSet()) {
            StringBuilder sb = new StringBuilder();
            sb.append(getCloudKitCacheParentDir(context, false));
            String a2 = vdo.a(sb, File.separator, str);
            i += deleteDownloadCacheFile(context, new File(a2), iDeleteDownloadCacheFile);
            CloudIOLogger.w(TAG, "deleteExpiredDownloadCacheFile downloadDir:" + a2 + ", result:" + i);
        }
        return i;
    }

    public static void deleteDownloadCacheFile(Context context, CloudIOFile cloudIOFile) {
        if (cloudIOFile.getType() == CloudIOType.DOWNLOAD.getType()) {
            StringBuilder a2 = ddo.a("deleteDownloadCacheFile deleteFile result:", CloudFileIOUtil.deleteFile(context, cloudIOFile), SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            a2.append(CloudIOLogger.getPrintLog(cloudIOFile));
            CloudIOLogger.d(TAG, a2.toString());
        }
    }

    public static int deleteExpiredDownloadCacheFile(Context context, long j, int i) {
        long j2 = ((long) (i * 24 * 60 * 60)) * 1000;
        File oldCloudKitCacheDir = getOldCloudKitCacheDir(context);
        int deleteDownloadCacheFile = deleteDownloadCacheFile(context, oldCloudKitCacheDir, new IDeleteDownloadCacheFile(j, j2) { // from class: com.heytap.cloudkit.libsync.io.transfer.download.e

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f1535a;
            public final /* synthetic */ long b;

            {
                this.f1535a = r1;
                this.b = r3;
            }

            @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadCacheUtil.IDeleteDownloadCacheFile
            public final boolean isDelete(File file) {
                return CloudDownloadCacheUtil.lambda$deleteExpiredDownloadCacheFile$2(this.f1535a, this.b, file);
            }
        });
        CloudIOLogger.w(TAG, "deleteExpiredDownloadCacheFile oldCloudKitCacheDir:" + oldCloudKitCacheDir + ", result:" + deleteDownloadCacheFile);
        File currentCloudKitDownloadDir = getCurrentCloudKitDownloadDir(context);
        int deleteDownloadCacheFile2 = deleteDownloadCacheFile(context, currentCloudKitDownloadDir, new IDeleteDownloadCacheFile(j, j2) { // from class: com.heytap.cloudkit.libsync.io.transfer.download.f

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f1536a;
            public final /* synthetic */ long b;

            {
                this.f1536a = r1;
                this.b = r3;
            }

            @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadCacheUtil.IDeleteDownloadCacheFile
            public final boolean isDelete(File file) {
                return CloudDownloadCacheUtil.lambda$deleteExpiredDownloadCacheFile$3(this.f1536a, this.b, file);
            }
        });
        CloudIOLogger.w(TAG, "deleteExpiredDownloadCacheFile downloadDir:" + currentCloudKitDownloadDir + ", result:" + deleteDownloadCacheFile2);
        return deleteDownloadCacheFile2 + deleteCloudKitDownloadInternalDir(context, new IDeleteDownloadCacheFile(j, j2) { // from class: com.heytap.cloudkit.libsync.io.transfer.download.g

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ long f1537a;
            public final /* synthetic */ long b;

            {
                this.f1537a = r1;
                this.b = r3;
            }

            @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadCacheUtil.IDeleteDownloadCacheFile
            public final boolean isDelete(File file) {
                return CloudDownloadCacheUtil.lambda$deleteExpiredDownloadCacheFile$4(this.f1537a, this.b, file);
            }
        });
    }

    private static String getCacheParentDir(Context context, CloudIOFile cloudIOFile) {
        String cloudKitCacheParentDir = getCloudKitCacheParentDir(context, isExternalByModule(cloudIOFile));
        if (TextUtils.isEmpty(cloudKitCacheParentDir)) {
            return "";
        }
        StringBuilder a2 = wdo.a(cloudKitCacheParentDir);
        a2.append(File.separator);
        a2.append(cloudIOFile.getModule());
        String sb = a2.toString();
        File file = new File(sb);
        if (!file.exists()) {
            boolean mkdirs = file.mkdirs();
            CloudIOLogger.w(TAG, "getCachePath mkdirs moduleCachePath:" + sb + " result:" + mkdirs);
        }
        return file.getAbsolutePath();
    }

    private static String getCloudKitCacheParentDir(Context context, boolean z) {
        if (z) {
            File externalFilesDir = context.getExternalFilesDir("cloudkit_file");
            if (externalFilesDir == null) {
                CloudIOLogger.e(TAG, "getCloudKitCacheParentDir externalCacheDir is null");
                return "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(externalFilesDir);
            return vdo.a(sb, File.separator, "download");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getFilesDir());
        String str = File.separator;
        return fu.a(sb2, str, "cloudkit_file", str, "download");
    }

    private static File getCurrentCloudKitDownloadDir(Context context) {
        String cloudKitCacheParentDir = getCloudKitCacheParentDir(context, true);
        if (!TextUtils.isEmpty(cloudKitCacheParentDir)) {
            return new File(cloudKitCacheParentDir);
        }
        CloudIOLogger.e(TAG, "getCurrentCloudKitDownloadDir getCloudKitCacheParentDir is null");
        return null;
    }

    public static GetDownloadCacheFileResult getDownloadCacheFile(Context context, CloudIOFile cloudIOFile) {
        String cacheUri = cloudIOFile.getCacheUri();
        if (TextUtils.isEmpty(cacheUri) || !CloudFileIOUtil.isExist(context, Uri.parse(cacheUri))) {
            GetDownloadCacheFileResult newDownloadCacheFile = newDownloadCacheFile(context, cloudIOFile);
            CloudIOLogger.i(TAG, "newDownloadCacheFile cacheFile:" + newDownloadCacheFile.file + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
            return newDownloadCacheFile;
        }
        CloudIOLogger.i(TAG, "getDownloadCacheFile exists " + CloudIOLogger.getPrintLog(cloudIOFile));
        GetDownloadCacheFileResult getDownloadCacheFileResult = new GetDownloadCacheFileResult();
        getDownloadCacheFileResult.file = new File(Uri.parse(cloudIOFile.getCacheUri()).getPath());
        getDownloadCacheFileResult.isSuccess = true;
        getDownloadCacheFileResult.isContinue = true;
        return getDownloadCacheFileResult;
    }

    private static File getOldCloudKitCacheDir(Context context) {
        String oldCloudKitCacheParentDir = getOldCloudKitCacheParentDir(context);
        if (oldCloudKitCacheParentDir == null) {
            return null;
        }
        return new File(oldCloudKitCacheParentDir);
    }

    private static String getOldCloudKitCacheParentDir(Context context) {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            CloudIOLogger.e(TAG, "getCloudKitCacheParentDir externalCacheDir is null");
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(externalCacheDir);
        String str = File.separator;
        return fu.a(sb, str, CloudPushMessage.VALUE_MESSAGE_CHANNEL, str, BusinessConstants.AI_RECALL_RESOURCE_FILE);
    }

    private static boolean isExternalByModule(CloudIOFile cloudIOFile) {
        CloudConfig cloudConfig = tsb.c;
        if (cloudConfig == null) {
            return true;
        }
        return !cloudConfig.getModuleDownloadStorageInDataDirSet().contains(cloudIOFile.getModule());
    }

    public static boolean isExternalStorageAvailable() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$deleteAllDownloadCacheFile$0(File file) {
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$deleteAllDownloadCacheFile$1(File file) {
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$deleteExpiredDownloadCacheFile$2(long j, long j2, File file) {
        if (j - file.lastModified() > j2) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$deleteExpiredDownloadCacheFile$3(long j, long j2, File file) {
        if (j - file.lastModified() > j2) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$deleteExpiredDownloadCacheFile$4(long j, long j2, File file) {
        if (j - file.lastModified() > j2) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x015b A[Catch: IOException -> 0x0189, all -> 0x01d0, TryCatch #0 {IOException -> 0x0189, blocks: (B:30:0x014e, B:32:0x015b, B:33:0x015f), top: B:43:0x014e, outer: #1 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.heytap.cloudkit.libsync.io.transfer.download.GetDownloadCacheFileResult newDownloadCacheFile(android.content.Context r6, com.heytap.cloudkit.libsync.service.CloudIOFile r7) {
        /*
        // Method dump skipped, instructions count: 467
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadCacheUtil.newDownloadCacheFile(android.content.Context, com.heytap.cloudkit.libsync.service.CloudIOFile):com.heytap.cloudkit.libsync.io.transfer.download.GetDownloadCacheFileResult");
    }

    private static int deleteDownloadCacheFile(Context context, IDeleteDownloadCacheFile iDeleteDownloadCacheFile) {
        return deleteDownloadCacheFile(context, getCurrentCloudKitDownloadDir(context), iDeleteDownloadCacheFile);
    }

    private static int deleteDownloadCacheFile(Context context, File file, IDeleteDownloadCacheFile iDeleteDownloadCacheFile) {
        File[] listFiles;
        if (file == null || !file.exists() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return 0;
        }
        int i = 0;
        for (File file2 : listFiles) {
            File[] listFiles2 = file2.listFiles();
            if (!(listFiles2 == null || listFiles2.length == 0)) {
                for (File file3 : listFiles2) {
                    if (file3.exists() && iDeleteDownloadCacheFile.isDelete(file3)) {
                        i++;
                        CloudIOLogger.i(TAG, "deleteDownloadCacheFile delete result:" + file3.delete() + ", file:" + file3);
                    }
                }
            }
        }
        return i;
    }
}
