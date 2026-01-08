package com.platform.usercenter.account.ams.clients;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.common.util.AcLogUtil;

/* loaded from: classes4.dex */
public interface IAcAccountClient {
    public static final String TAG = "IAcAccountClient";

    void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> acCallback);

    @WorkerThread
    AcApiResponse<AcAccountToken> getAccountToken();

    void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    void getH5Token(AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    @Deprecated
    AcApiResponse<String> getId();

    void getSdkToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    boolean isTokenExist();

    void login(Context context, boolean z, AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    default void loginWithParam(Context context, boolean z, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        AcLogUtil.i(TAG, "loginWithParam default method invoked");
        login(context, z, acCallback);
    }

    void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback);

    boolean switchEnv(int i, Boolean bool);
}
