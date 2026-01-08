package com.heytap.cloudkit.libpay.upgrade.http;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libpay.upgrade.http.request.CloudGetUpgradeActivityRequest;
import com.heytap.cloudkit.libpay.upgrade.http.request.PayResultRequest;
import com.heytap.cloudkit.libpay.upgrade.http.request.SaveOrderRequest;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudGetUpgradeResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.CloudSpaceProductResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.PayResultResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.RecommendedSpaceProductResponse;
import com.heytap.cloudkit.libpay.upgrade.http.response.SaveOrderResponse;
import com.oplus.aiunit.vision.xf3;

/* loaded from: classes6.dex */
public class CloudUpgradeRepository {
    private CloudUpgradeRepository() {
    }

    @NonNull
    @WorkerThread
    public static CloudBaseResponse<CloudSpaceProductResponse> getCloudSpaceProductInfo() {
        return CloudHttpProxy.execute(((CloudUpgradeService) xf3.a(CloudUpgradeService.class)).getCloudSpaceProductInfo());
    }

    @NonNull
    @WorkerThread
    public static CloudBaseResponse<RecommendedSpaceProductResponse> getRecommendSpaceProductInfo() {
        return CloudHttpProxy.execute(((CloudUpgradeService) xf3.a(CloudUpgradeService.class)).getRecommendSpaceProductInfo());
    }

    @NonNull
    @WorkerThread
    public static CloudBaseResponse<CloudGetUpgradeResponse> getUpgradeInfo(@NonNull CloudGetUpgradeActivityRequest cloudGetUpgradeActivityRequest) {
        return CloudHttpProxy.execute(((CloudUpgradeService) xf3.a(CloudUpgradeService.class)).getUpgradeActivity(cloudGetUpgradeActivityRequest));
    }

    @NonNull
    @WorkerThread
    public static CloudBaseResponse<PayResultResponse> queryPayResult(@NonNull PayResultRequest payResultRequest) {
        return CloudHttpProxy.execute(((CloudUpgradeService) xf3.a(CloudUpgradeService.class)).queryPayResult(payResultRequest));
    }

    @NonNull
    @WorkerThread
    public static CloudBaseResponse<SaveOrderResponse> saveOrder(@NonNull SaveOrderRequest saveOrderRequest) {
        return CloudHttpProxy.execute(((CloudUpgradeService) xf3.a(CloudUpgradeService.class)).saveOrder(saveOrderRequest));
    }
}
