package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SyncSwitchOpenDeviceInfo;
import com.heytap.cloudkit.libsync.cloudswitch.device.CloudSyncSwitchOpenDeviceManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: CloudSyncOpenDevicesRepository.kt */
/* loaded from: classes9.dex */
public final class ys3 implements CloudSyncSwitchOpenDeviceManager.ICloudSyncSwitchOpenDeviceListCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CancellableContinuation<List<? extends SyncSwitchOpenDeviceInfo>> f12692a;

    public ys3(CancellableContinuationImpl cancellableContinuationImpl) {
        this.f12692a = cancellableContinuationImpl;
    }

    @Override // com.heytap.cloudkit.libsync.cloudswitch.device.CloudSyncSwitchOpenDeviceManager.ICloudSyncSwitchOpenDeviceListCallback
    public final void onError(CloudKitError cloudKitError) {
        Intrinsics.checkNotNullParameter(cloudKitError, "cloudKitError");
        kg8.l("CloudSyncOpenDevicesRepository", 3, "getSyncSwitchOpenDeviceList onError:" + cloudKitError, null);
        this.f12692a.resume(null, null);
    }

    @Override // com.heytap.cloudkit.libsync.cloudswitch.device.CloudSyncSwitchOpenDeviceManager.ICloudSyncSwitchOpenDeviceListCallback
    public final void onSuccess(List<? extends SyncSwitchOpenDeviceInfo> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        kg8.l("CloudSyncOpenDevicesRepository", 3, "getSyncSwitchOpenDeviceList onSuccess,size:" + list.size(), null);
        this.f12692a.resume(list, null);
    }
}
