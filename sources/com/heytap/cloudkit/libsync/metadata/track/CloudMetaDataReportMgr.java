package com.heytap.cloudkit.libsync.metadata.track;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.heytap.cloudkit.libsync.io.CloudIOFileListener;
import com.heytap.cloudkit.libsync.metadata.IGetBizMetaDataDbAgent;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.heytap.cloudkit.libsync.service.ReportDbInfo;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.jd3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.yfj;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.attribute.FileTime;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes6.dex */
public class CloudMetaDataReportMgr {
    private static final String TAG = "CloudMetaDataReportMgr";

    private static void addFileToZip(ZipOutputStream zipOutputStream, File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            ZipEntry zipEntry = new ZipEntry(file.getName());
            zipEntry.setLastModifiedTime(FileTime.from(file.lastModified(), TimeUnit.MILLISECONDS));
            zipEntry.setSize(file.length());
            zipOutputStream.putNextEntry(zipEntry);
            byte[] bArr = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read >= 0) {
                    zipOutputStream.write(bArr, 0, read);
                } else {
                    zipOutputStream.closeEntry();
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void asyncReportMetaDb(final String str, final String str2, final IGetBizMetaDataDbAgent iGetBizMetaDataDbAgent, final String str3) {
        dv3.f(new Runnable() { // from class: com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataReportMgr.1
            @Override // java.lang.Runnable
            public void run() {
                String str4;
                String tmpDirPath = CloudMetaDataReportMgr.getTmpDirPath(tsb.b);
                if (TextUtils.isEmpty(tmpDirPath)) {
                    el3.b(CloudMetaDataReportMgr.TAG, "getTmpDirPath is empty");
                    return;
                }
                ReportDbInfo e = jd3.e();
                if (e == null || TextUtils.isEmpty(e.reportDbFileId)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    final File file = new File(tmpDirPath, vdo.a(sb, str3, "_report_db.zip"));
                    if (!file.exists()) {
                        List<File> allDbFileList = iGetBizMetaDataDbAgent.getAllDbFileList();
                        if (allDbFileList.isEmpty()) {
                            el3.b(CloudMetaDataReportMgr.TAG, "getAllDbFileList is empty");
                            return;
                        }
                        try {
                            CloudMetaDataReportMgr.zipFiles(file, allDbFileList);
                        } catch (Exception e2) {
                            el3.h(CloudMetaDataReportMgr.TAG, "zipFiles error:" + e2.getMessage());
                        }
                    }
                    if (!file.exists()) {
                        el3.b(CloudMetaDataReportMgr.TAG, "destZipDbFile is not exist");
                        return;
                    }
                    if (e == null) {
                        ReportDbInfo reportDbInfo = new ReportDbInfo();
                        reportDbInfo.reportId = str3;
                        reportDbInfo.module = str;
                        jd3.j(reportDbInfo);
                    }
                    if (iGetBizMetaDataDbAgent.onCheckAllowToSync() != 0) {
                        el3.h(CloudMetaDataReportMgr.TAG, "no allow to sync result:" + iGetBizMetaDataDbAgent.onCheckAllowToSync());
                        return;
                    }
                    MessageDigest messageDigest = null;
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                        byte[] bArr = new byte[8192];
                        for (int read = fileInputStream.read(bArr, 0, 8192); read > 0; read = fileInputStream.read(bArr, 0, 8192)) {
                            messageDigest.update(bArr, 0, read);
                        }
                        fileInputStream.close();
                    } catch (IOException e3) {
                        el3.b("MD5Utils", "getMD5 IOException" + e3.getMessage());
                    } catch (NoSuchAlgorithmException e4) {
                        el3.b("MD5Utils", "getMD5 NoSuchAlgorithmException" + e4.getMessage());
                    }
                    if (messageDigest != null) {
                        str4 = yfj.r(messageDigest.digest());
                    } else {
                        str4 = "";
                    }
                    CloudIOFile createUploadFile = CloudIOFile.createUploadFile(str, str2, file.toURI().toString(), str4);
                    createUploadFile.setIgnoreSpaceLogic(2);
                    CloudSyncManager.getInstance().transferFile(createUploadFile, new CloudIOFileListener() { // from class: com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataReportMgr.1.1
                        @Override // com.heytap.cloudkit.libsync.io.CloudIOFileListener
                        public void onFinish(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
                            el3.h(CloudMetaDataReportMgr.TAG, "asyncReportMetaDb upload db file" + cloudIOFile.getCloudId() + "res:" + cloudKitError.isSuccess());
                            if (!TextUtils.isEmpty(cloudIOFile.getCloudId())) {
                                if (file.exists()) {
                                    file.delete();
                                }
                                ReportDbInfo e5 = jd3.e();
                                if (e5 != null) {
                                    e5.reportDbFileId = cloudIOFile.getCloudId();
                                    jd3.j(e5);
                                }
                            }
                        }

                        @Override // com.heytap.cloudkit.libsync.io.CloudIOFileListener
                        public void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
                            el3.a(CloudMetaDataReportMgr.TAG, "asyncReportMetaDb upload db file progress:" + d);
                        }
                    });
                    return;
                }
                el3.b(CloudMetaDataReportMgr.TAG, "reportDbFileId has exist, not reportSysversion success");
            }
        });
    }

    /* access modifiers changed from: private */
    public static String getTmpDirPath(Context context) {
        File filesDir;
        if (context == null || (filesDir = context.getFilesDir()) == null || !filesDir.exists() || !filesDir.isDirectory()) {
            return null;
        }
        File file = new File(filesDir.getAbsolutePath(), "cloudkit_trackdb");
        if (file.exists() || file.mkdir()) {
            return file.getAbsolutePath();
        }
        el3.b(TAG, "getTmpDirPath make Dir failed");
        return null;
    }

    public static void zipFiles(File file, List<File> list) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
            for (File file2 : list) {
                if (file2.exists()) {
                    addFileToZip(zipOutputStream, file2);
                }
            }
            zipOutputStream.close();
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
