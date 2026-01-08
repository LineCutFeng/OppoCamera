package com.accountservice;

import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.ku9;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.xv2;
import com.platform.usercenter.account.ams.apis.beans.AcCheckUpgradeRequest;
import com.platform.usercenter.account.ams.apis.beans.AcCheckUpgradeResponse;
import com.platform.usercenter.common.net.newnet.data.AcIdSdkNetResponse;

/* compiled from: AcCheckUpgradeApiService.java */
/* loaded from: classes.dex */
public interface c {
    @AcNeedEncrypt(version = "v1")
    @toe("uc/v1/verification/check-upgrade")
    xv2<AcIdSdkNetResponse<AcCheckUpgradeResponse, Object>> a(@ku9("X-Biz-AppId") String str, @ku9("X-Biz-AppKey") String str2, @b92 AcCheckUpgradeRequest acCheckUpgradeRequest);
}
