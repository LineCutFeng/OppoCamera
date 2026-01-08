package com.heytap.cloudkit.libsync.netrequest;

import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudForceAllow;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.http.CloudHttpSwitchRequest;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.http.CloudHttpSwitchResponse;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.xv2;

/* loaded from: classes6.dex */
public interface CloudSwitchService {
    @CloudForceAllow(true)
    @toe("/switch/ocloud_switch/v1/private/set")
    xv2<CloudBaseResponse<CloudHttpSwitchResponse>> uploadSwitchState(@b92 CloudHttpSwitchRequest cloudHttpSwitchRequest);
}
