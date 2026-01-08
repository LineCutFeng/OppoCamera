package com.heytap.cloudkit.libsync.io;

import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.el3;

/* loaded from: classes6.dex */
public class CloudIOLogger {
    private static final String PRE_TAG = "IO.";

    public static void d(String str, String str2) {
        el3.a(PRE_TAG + str, str2);
    }

    public static void e(String str, String str2) {
        el3.b(PRE_TAG + str, str2);
    }

    public static String getPrintLog(CloudIOFile cloudIOFile) {
        if (cloudIOFile == null) {
            return "";
        }
        return " recordId:" + cloudIOFile.getRecordId() + " cloudId:" + cloudIOFile.getCloudId() + " module:" + cloudIOFile.getModule() + " zone:" + cloudIOFile.getZone() + " type:" + cloudIOFile.getType() + " size:" + cloudIOFile.getFileSize() + " fileUri:" + cloudIOFile.getFileUri() + " filePath:" + cloudIOFile.getFilePath() + " md5:" + cloudIOFile.getMd5() + " shareInfo:" + cloudIOFile.getShareInfo() + " thumbInfo:" + cloudIOFile.getCloudThumbInfo() + " ignoreSpaceLogic:" + cloudIOFile.getIgnoreSpaceLogic() + " cacheUri:" + cloudIOFile.getCacheUri();
    }

    public static void i(String str, String str2) {
        el3.d(PRE_TAG + str, str2);
    }

    public static void w(String str, String str2) {
        el3.h(PRE_TAG + str, str2);
    }

    public static String getPrintLog(CloudDataType cloudDataType, CloudIOFile cloudIOFile) {
        if (cloudIOFile == null) {
            return "";
        }
        return cloudDataType + getPrintLog(cloudIOFile);
    }
}
