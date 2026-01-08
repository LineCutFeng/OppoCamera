package com.heytap.cloudkit.libsync.cloudswitch.datasource.http;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SetSwitchStateResult;
import com.heytap.cloudkit.libsync.cloudswitch.log.CloudSwitchLogger;
import com.heytap.cloudkit.libsync.netrequest.CloudSwitchService;
import com.oplus.aiunit.vision.fv3;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.xf3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudHttpSwitchRepository {
    private static final String TAG = "CloudHttpSwitchRepository";

    private CloudHttpSwitchRepository() {
    }

    private static CloudHttpSwitchRequest getSwitchRequest(List<CloudSwitchState> list) {
        CloudHttpSwitchRequest cloudHttpSwitchRequest = new CloudHttpSwitchRequest();
        ArrayList arrayList = new ArrayList();
        long a2 = fv3.a();
        for (CloudSwitchState cloudSwitchState : list) {
            CloudHttpSwitchState cloudHttpSwitchState = new CloudHttpSwitchState();
            cloudHttpSwitchState.setSwitchState(cloudSwitchState.getSwitchState());
            cloudHttpSwitchState.setSwitchName(cloudSwitchState.getSwitchName());
            cloudHttpSwitchState.setSwitchUpdateTime(a2);
            arrayList.add(cloudHttpSwitchState);
        }
        cloudHttpSwitchRequest.setPostTime(a2);
        cloudHttpSwitchRequest.setSwitchList(arrayList);
        CloudSwitchLogger.d(TAG, "uploadSwitchState request = " + t65.d(cloudHttpSwitchRequest));
        return cloudHttpSwitchRequest;
    }

    private static SetSwitchStateResult getSwitchStateResult(CloudBaseResponse<CloudHttpSwitchResponse> cloudBaseResponse) {
        CloudSwitchLogger.d(TAG, "uploadSwitchState result = " + t65.d(cloudBaseResponse));
        int i = cloudBaseResponse.code;
        if (i == 200) {
            return new SetSwitchStateResult(CloudKitError.createSuccess());
        }
        return new SetSwitchStateResult(CloudKitError.createByFormat(CloudKitError.SWITCH_RESPONSE_FAIL, String.valueOf(i), cloudBaseResponse.errmsg));
    }

    @WorkerThread
    public static SetSwitchStateResult uploadSwitchState(CloudSwitchState cloudSwitchState) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cloudSwitchState);
        return uploadSwitchState(arrayList);
    }

    @WorkerThread
    public static SetSwitchStateResult uploadSwitchState(@NonNull List<CloudSwitchState> list) {
        return getSwitchStateResult(CloudHttpProxy.execute(((CloudSwitchService) xf3.a(CloudSwitchService.class)).uploadSwitchState(getSwitchRequest(list))));
    }
}
