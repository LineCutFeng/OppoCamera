package com.heytap.cloudkit.libsync.io.transfer.bean;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.vq3;

/* loaded from: classes6.dex */
public interface CloudSliceFileListener {
    void onFinish(CloudIOFile cloudIOFile, vq3 vq3, CloudKitError cloudKitError);

    void onProgress(CloudIOFile cloudIOFile, vq3 vq3, long j, long j2);
}
