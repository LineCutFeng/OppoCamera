package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl;
import com.oplus.gallery.framework.abilities.ocloudsync.a;
import kotlin.Lazy;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OCloudSyncApi.kt */
/* loaded from: classes9.dex */
public final class vnd implements CloudMetaDataSyncImpl.ReportSyncEndCallBack {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f11345a;

    public vnd(String str) {
        this.f11345a = str;
    }

    @Override // com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl.ReportSyncEndCallBack
    public final void onError(CloudKitError cloudKitError) {
        kg8.o("OCloudSyncApi", "reportSyncEnd onError:" + cloudKitError, null);
    }

    @Override // com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl.ReportSyncEndCallBack
    public final void onSuccess(boolean z) {
        boolean z2;
        if (!z) {
            if (bi8.f2380a) {
                z2 = ((Boolean) ci8.Q1.getValue()).booleanValue();
            } else {
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        Lazy lazy = a.f14171a;
        kg8.b("OCloudSyncApi", 3, "trackLocalDetails");
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new wnd(this.f11345a, null), 2, null);
    }
}
