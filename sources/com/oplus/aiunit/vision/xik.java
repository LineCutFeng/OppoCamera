package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.dmp.sdk.BusinessConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedSyncDM.kt */
/* loaded from: classes11.dex */
public final class xik implements soa {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ lia f12139a;

    public xik(utg utg) {
        this.f12139a = utg;
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void a(CloudDataType cloudDataType, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "successFileList");
        Intrinsics.checkNotNullParameter(list2, "errorFileList");
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        this.f12139a.c();
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void b(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDateType");
        Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
        this.f12139a.a();
    }

    @Override // com.oplus.aiunit.vision.soa
    public final void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        Intrinsics.checkNotNullParameter(cloudIOFile, BusinessConstants.AI_RECALL_RESOURCE_FILE);
        Intrinsics.checkNotNullParameter(cloudDataType, "cloudDataType");
        this.f12139a.b(d);
    }
}
