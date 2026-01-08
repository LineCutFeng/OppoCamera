package com.accountservice;

import com.oplus.aiunit.vision.b92;
import com.oplus.aiunit.vision.qu9;
import com.oplus.aiunit.vision.toe;
import com.oplus.aiunit.vision.xv2;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.platform.account.net.netrequest.annotation.NoDynamicHost;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.account.ams.apis.beans.AcRefreshTokenResponse;
import com.platform.usercenter.account.ams.apis.beans.RefreshTokenRequest;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: AcIDApis.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J4\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0014\b\u0001\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¨\u0006\u000b"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/RefreshApi;", "", "", "", "headerMap", "Lcom/platform/usercenter/account/ams/apis/beans/RefreshTokenRequest;", SearchProtocol.ARG_REQUEST, "Lcom/oplus/aiunit/vision/xv2;", "Lcom/platform/account/net/netrequest/uc/CoreResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcRefreshTokenResponse;", "tokenRefresh", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public interface i {
    @NoDynamicHost
    @toe("api/token/refresh")
    xv2<CoreResponse<AcRefreshTokenResponse>> a(@qu9 Map<String, String> map, @b92 RefreshTokenRequest refreshTokenRequest);
}
