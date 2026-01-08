package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.g5a;
import com.oplus.dmp.sdk.BusinessConstants;
import java.net.URI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedFileIOManager.kt */
/* loaded from: classes11.dex */
public final class hik implements soa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g5a f5096a;
    public final /* synthetic */ soa b;

    public hik(g5a g5a, soa soa) {
        this.f5096a = g5a;
        this.b = soa;
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        this.f5096a.close();
        this.b.a(cloudDataType, list, list2);
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        boolean z;
        g5a.e n8;
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
        if (cloudKitError.isSuccess()) {
            String cacheUri = cloudIOFile.getCacheUri();
            if (cacheUri == null || cacheUri.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (n8 = this.f5096a.n8()) != null) {
                String cloudId = cloudIOFile.getCloudId();
                Intrinsics.checkNotNullExpressionValue(cloudId, "getCloudId(...)");
                mik d = mu2.d(cloudId);
                byte[] t = pv7.t(new tt7(new URI(cloudIOFile.getCacheUri())));
                Intrinsics.checkNotNullExpressionValue(t, "fileToByte(...)");
                n8.e(d, t, new zu2(1, null, null, 0, 0.0f, 30));
            }
        }
        this.b.b(cloudIOFile, cloudDataType, cloudKitError);
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        this.b.onProgress(cloudIOFile, cloudDataType, d);
    }
}
