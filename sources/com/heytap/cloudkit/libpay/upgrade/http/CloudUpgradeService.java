package com.heytap.cloudkit.libpay.upgrade.http;

import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudCheckToken;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudForceAllow;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNeedEncrypt;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libpay.upgrade.http.request.CloudGetUpgradeActivityRequest;
import com.heytap.cloudkit.libpay.upgrade.http.request.PayResultRequest;
import com.heytap.cloudkit.libpay.upgrade.http.request.SaveOrderRequest;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudGetUpgradeResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudSpaceProductResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudUpgradeSpaceResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.PayResultResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.RecommendedSpaceProductResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.SaveOrderResponse;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.xv2;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public interface CloudUpgradeService {
    @CloudNeedEncrypt
    @CloudForceAllow(true)
    @CloudCheckToken(true)
    @toe("/pay/package/ck/v1/spaceProductInfo")
    xv2<CloudBaseResponse<CloudSpaceProductResponse>> getCloudSpaceProductInfo();

    @CloudNeedEncrypt
    @Deprecated
    @CloudForceAllow(true)
    @CloudCheckToken(true)
    @toe("pay/package/v1/getPayPageInfo")
    xv2<CloudBaseResponse<CloudUpgradeSpaceResponse>> getPayInfo();

    @CloudNeedEncrypt
    @CloudForceAllow(true)
    @CloudCheckToken(true)
    @toe("/pay/package/ck/v1/recommendSpaceProductInfo")
    xv2<CloudBaseResponse<RecommendedSpaceProductResponse>> getRecommendSpaceProductInfo();

    @CloudNeedEncrypt
    @Deprecated
    @CloudForceAllow(true)
    @CloudCheckToken(true)
    @toe("pay/package/v1/getSpacePackageInfo")
    xv2<CloudBaseResponse<CloudUpgradeSpaceResponse>> getSpacePackageInfo();

    @CloudNeedEncrypt
    @Deprecated
    @CloudForceAllow(true)
    @CloudCheckToken(true)
    @toe("covid/activity/v1/group/getGroup")
    xv2<CloudBaseResponse<CloudGetUpgradeResponse>> getUpgradeActivity(@b92 CloudGetUpgradeActivityRequest cloudGetUpgradeActivityRequest);

    @CloudNeedEncrypt
    @CloudForceAllow(true)
    @CloudCheckToken(true)
    @toe("/pay/order/ck/v1/payResult")
    xv2<CloudBaseResponse<PayResultResponse>> queryPayResult(@b92 PayResultRequest payResultRequest);

    @CloudNeedEncrypt
    @CloudForceAllow(true)
    @CloudCheckToken(true)
    @toe("/pay/order/ck/v1/saveOrder")
    xv2<CloudBaseResponse<SaveOrderResponse>> saveOrder(@b92 SaveOrderRequest saveOrderRequest);
}
