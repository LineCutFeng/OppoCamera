package com.platform.account.net.netrequest.service;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.gq3;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.wf3;
import com.oplus.aiunit.vision.xv2;
import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import com.platform.account.net.netrequest.annotation.NoIntercept;
import com.platform.account.net.netrequest.bean.DynamicHostRequest;
import com.platform.account.net.netrequest.bean.DynamicHostResponse;
import com.platform.account.net.netrequest.uc.CoreResponse;

@Keep
/* loaded from: classes4.dex */
public interface CloudInnerService {
    @NoIntercept({wf3.class, gq3.class})
    @NoDynamicHost
    @toe("/api/config/domain-config")
    xv2<CoreResponse<DynamicHostResponse>> getDynamicHostConfig(@b92 DynamicHostRequest dynamicHostRequest);
}
