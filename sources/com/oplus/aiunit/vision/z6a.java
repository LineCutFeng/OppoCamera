package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudCheckToken;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNeedEncrypt;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import java.util.Map;

/* compiled from: ICloudTrackService.java */
/* loaded from: classes6.dex */
public interface z6a {
    @CloudCheckToken(true)
    @CloudNeedEncrypt
    @toe("/track/ocloudCommonReport/v1/public/report")
    xv2<CloudBaseResponse<Object>> a(@b92 Map<String, Object> map);
}
