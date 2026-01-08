package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.cloudkitlib.base.CloudTypeIOFile;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: CloudIOFileExt.kt */
/* loaded from: classes7.dex */
public final class cg3 {

    /* compiled from: CloudIOFileExt.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getCloudDataType: file should inherit from CloudTypeIOFile.";
        }
    }

    public static final <T extends CloudIOFile> CloudDataType a(T t) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        if (t instanceof CloudTypeIOFile) {
            return ((CloudTypeIOFile) t).getCloudDataType();
        }
        kg8.H("CloudIOFileExt", 5, a.INSTANCE);
        CloudDataType cloudDataType = CloudDataType.PRIVATE;
        Intrinsics.checkNotNull(cloudDataType);
        return cloudDataType;
    }

    public static final boolean b(CloudIOFile cloudIOFile) {
        boolean z;
        Intrinsics.checkNotNullParameter(cloudIOFile, "<this>");
        int type = cloudIOFile.getType();
        if (type == CloudIOType.UPLOAD.getType()) {
            if (cloudIOFile.getFileSize() >= 1048576) {
                return true;
            }
        } else if (type == CloudIOType.DOWNLOAD.getType()) {
            String cloudThumbInfo = cloudIOFile.getCloudThumbInfo();
            if (cloudThumbInfo == null || cloudThumbInfo.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && cloudIOFile.getFileSize() >= 1048576) {
                return true;
            }
        }
        return false;
    }
}
