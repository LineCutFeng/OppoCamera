package com.heytap.usercenter.accountsdk.http;

import androidx.lifecycle.LiveData;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.xv2;
import com.platform.usercenter.basic.core.mvvm.ApiResponse;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;

/* loaded from: classes6.dex */
public interface UCServiceApi {
    @toe("api/profile/v8.0/sdk/basic-info")
    LiveData<ApiResponse<CoreResponse<BasicUserInfo>>> queryUserBasicInfo(@b92 AccountBasicParam accountBasicParam);

    @toe("api/profile/v8.0/sdk/basic-info")
    xv2<CoreResponse<BasicUserInfo>> reqSignInAccount(@b92 AccountBasicParam accountBasicParam);
}
