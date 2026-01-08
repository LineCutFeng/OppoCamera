package com.oplus.account.netrequest.service;

import androidx.annotation.Keep;
import com.oplus.account.netrequest.annotation.AcIgnoreIntercept;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.oplus.account.netrequest.bean.AcGetInitHostResponse;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.uq;
import com.oplus.aiunit.vision.xv2;
import com.oplus.aiunit.vision.zq;

@Keep
/* loaded from: classes6.dex */
public interface AcInnerRequestService {
    @AcIgnoreIntercept({uq.class})
    @AcNeedEncrypt(version = "v1")
    @toe("/config-web/domain-config")
    xv2<zq<AcGetInitHostResponse, Object>> requestInitHostConfig();
}
