package com.accountservice;

import android.content.Context;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.clients.IAcAccountClient;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcGuestClient.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J,\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0016J6\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\u001c\u0010\u0011\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0016J\u001c\u0010\u0012\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0016J\u001c\u0010\u0013\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0016J\u001c\u0010\u0014\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007H\u0016J\u001c\u0010\u0016\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\b0\u0007H\u0016J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\bH\u0016J!\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/platform/usercenter/account/ams/clients/AcGuestClient;", "Lcom/platform/usercenter/account/ams/clients/IAcAccountClient;", "", "isTokenExist", "Landroid/content/Context;", "context", "isShowPage", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", Constants.METHOD_CALLBACK, "", "login", "Lcom/platform/usercenter/account/ams/bean/AcLoginParam;", SearchProtocol.ARG_REQUEST, "loginWithParam", "getAccountToken", "getAccountTokenAsync", "getSdkToken", "getH5Token", "refreshToken", "Lcom/platform/usercenter/account/ams/ipc/AcAccountInfo;", "getAccountInfo", "", "getId", "", "env", "isOpOverSea", "switchEnv", "(ILjava/lang/Boolean;)Z", "<init>", "()V", "Companion", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class m implements IAcAccountClient {
    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcGuestClient", "getAccountInfo");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<AcAccountToken> getAccountToken() {
        AcLogUtil.i("AcGuestClient", "getAccountToken");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcGuestClient", "getAccountTokenAsync");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getH5Token(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcGuestClient", "getH5Token");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<String> getId() {
        AcLogUtil.i("AcGuestClient", "getId");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getSdkToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcGuestClient", "getSdkToken");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean isTokenExist() {
        AcLogUtil.i("AcGuestClient", "isTokenExist");
        return false;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void login(Context context, boolean z, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcGuestClient", "login");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void loginWithParam(Context context, boolean z, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcGuestClient", "loginWithRequest");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcGuestClient", "refreshToken");
        ResponseEnum responseEnum = ResponseEnum.ERROR_GUEST_MODE;
        acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean switchEnv(int i, Boolean bool) {
        return false;
    }
}
