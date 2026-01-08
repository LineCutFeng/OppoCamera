package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.cloudkitlib.file.FileTransferTaskManager;
import com.oplus.dmp.sdk.BusinessConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedFileIOManager.kt */
/* loaded from: classes11.dex */
public final class iik implements FileTransferTaskManager.b<CloudIOFile> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ soa f5513a;

    public iik(soa soa) {
        this.f5513a = soa;
    }

    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        this.f5513a.a(cloudDataType, list, list2);
    }

    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, q05 q05) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Intrinsics.checkNotNullParameter(q05, "customCloudKitError");
        this.f5513a.b(cloudIOFile, cloudDataType, q05.f8766a);
    }

    @Override // com.oplus.cloudkitlib.file.FileTransferTaskManager.b
    public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        this.f5513a.onProgress(cloudIOFile, cloudDataType, d);
    }
}
