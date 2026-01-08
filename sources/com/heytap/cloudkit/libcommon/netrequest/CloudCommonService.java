package com.heytap.cloudkit.libcommon.netrequest;

import androidx.annotation.Keep;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudCheckToken;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudExcludeInterceptors;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNeedEncrypt;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudNotInit;
import com.heytap.cloudkit.libcommon.netrequest.annotation.CloudRetry;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudIORouteData;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudInitRequest;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.heytap.cloudkit.libcommon.netrequest.bean.GetRouteAndSliceRuleRequest;
import com.heytap.cloudkit.libsync.service.CloudSpaceInfo;
import com.heytap.cloudkit.libsync.service.FunctionScopeRsp;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.ee8;
import com.oplus.aiunit.vision.eue;
import com.oplus.aiunit.vision.hq3;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.xv2;

@Keep
/* loaded from: classes6.dex */
public interface CloudCommonService {
    @CloudNeedEncrypt(version = "v1")
    @CloudCheckToken(true)
    @CloudNotInit
    @toe("/quota/space/v2/getSpaceInfo")
    xv2<CloudBaseResponse<CloudSpaceInfo>> getCloudSpaceInfo();

    @CloudExcludeInterceptors(interceptors = {hq3.class})
    @ee8("/basic/unicorn/global/v1/state")
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1"})
    @CloudNotInit
    xv2<CloudBaseResponse<FunctionScopeRsp>> getFunctionScope();

    @CloudRetry(maxRetryCount = 3, retryTypes = {"1"})
    @CloudNeedEncrypt(version = "v1")
    @toe("/oos/{container}/v1/{dataType}/getRouteAndRenewal")
    xv2<CloudBaseResponse<CloudIORouteData>> getRouteAndSliceRule(@eue("container") String str, @eue("dataType") String str2, @b92 GetRouteAndSliceRuleRequest getRouteAndSliceRuleRequest);

    @CloudNeedEncrypt(version = "v1")
    @CloudRetry(maxRetryCount = 3, retryTypes = {"1"})
    @CloudNotInit
    @toe("/basic/unicorn/sdk/v1/config")
    xv2<CloudBaseResponse<CloudServerConfig>> requestConfig();

    @CloudRetry(maxRetryCount = 3, retryTypes = {"1"})
    @CloudNeedEncrypt(version = "v1")
    @toe("/basic/unicorn/sdk/v1/init")
    xv2<CloudBaseResponse<String>> requestInit(@b92 CloudInitRequest cloudInitRequest);
}
