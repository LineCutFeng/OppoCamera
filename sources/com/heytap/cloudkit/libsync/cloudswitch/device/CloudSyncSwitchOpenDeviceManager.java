package com.heytap.cloudkit.libsync.cloudswitch.device;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.cloudswitch.bean.GetSyncSwitchOpenDeviceResponse;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchNameRequest;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SyncSwitchOpenDeviceInfo;
import com.heytap.cloudkit.libsync.cloudswitch.config.CloudKitSwitchConfig;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.lzj;
import com.oplus.aiunit.vision.xf3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudSyncSwitchOpenDeviceManager {
    private static final String TAG;

    /* loaded from: classes6.dex */
    public static class Holder {
        private static CloudSyncSwitchOpenDeviceManager sCloudSyncSwitchOpenDeviceManager = new CloudSyncSwitchOpenDeviceManager();

        private Holder() {
        }
    }

    /* loaded from: classes6.dex */
    public interface ICloudSyncSwitchOpenDeviceListCallback {
        void onError(CloudKitError cloudKitError);

        void onSuccess(List<SyncSwitchOpenDeviceInfo> list);
    }

    public static CloudSyncSwitchOpenDeviceManager getInstance() {
        return Holder.sCloudSyncSwitchOpenDeviceManager;
    }

    public static /* synthetic */ void lambda$getSyncSwitchOpenDeviceList$0(ICloudSyncSwitchOpenDeviceListCallback iCloudSyncSwitchOpenDeviceListCallback) {
        GetSyncSwitchOpenDeviceResponse getSyncSwitchOpenDeviceResponse;
        el3.d(TAG, "getSyncSwitchOpenDeviceList, start");
        String syncSwitchName = CloudKitSwitchConfig.getSyncSwitchName();
        SwitchNameRequest switchNameRequest = new SwitchNameRequest();
        switchNameRequest.setSwitchNameList(Arrays.asList(syncSwitchName));
        CloudBaseResponse execute = CloudHttpProxy.execute(((CloudHostService) xf3.a(CloudHostService.class)).getSyncSwitchOpenDeviceList(switchNameRequest));
        if (execute.code != 200 || (getSyncSwitchOpenDeviceResponse = (GetSyncSwitchOpenDeviceResponse) execute.data) == null || getSyncSwitchOpenDeviceResponse.getSwitchOpenDeviceMap() == null) {
            CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.GET_SYNC_SWITCH_OPEN_DEVICE_LIST_ERROR, String.valueOf(execute.code), execute.errmsg);
            CloudKitError.setServerRspInfo(createByFormat, execute);
            el3.b(TAG, "getSyncSwitchOpenDeviceList, error = " + createByFormat);
            iCloudSyncSwitchOpenDeviceListCallback.onError(createByFormat);
            return;
        }
        List<SyncSwitchOpenDeviceInfo> list = getSyncSwitchOpenDeviceResponse.getSwitchOpenDeviceMap().get(syncSwitchName);
        if (list == null) {
            list = new ArrayList<>();
        }
        iCloudSyncSwitchOpenDeviceListCallback.onSuccess(list);
    }

    public void getSyncSwitchOpenDeviceList(ICloudSyncSwitchOpenDeviceListCallback iCloudSyncSwitchOpenDeviceListCallback) {
        if (iCloudSyncSwitchOpenDeviceListCallback == null) {
            el3.b(TAG, "getSyncSwitchOpenDeviceList, callback is null");
        } else {
            dv3.e(new lzj(iCloudSyncSwitchOpenDeviceListCallback, 2));
        }
    }

    private CloudSyncSwitchOpenDeviceManager() {
    }
}
