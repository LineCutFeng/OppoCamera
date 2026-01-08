package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import java.util.List;

/* compiled from: ITransferFilesCallBack.kt */
/* loaded from: classes7.dex */
public interface soa {
    void a(CloudDataType cloudDataType, List list, List list2);

    void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError);

    void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d);
}
