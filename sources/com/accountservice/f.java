package com.accountservice;

import android.content.Context;
import com.accountservice.f;
import com.oplus.aiunit.vision.xv2;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.platform.account.net.netrequest.uc.CoreResponse;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.AcRefreshTokenResponse;
import com.platform.usercenter.account.ams.apis.beans.AcTokenBean;
import com.platform.usercenter.account.ams.apis.beans.RefreshTokenRequest;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.BasicInfoBean;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.common.constants.AcConstants;
import com.platform.usercenter.common.net.AcNetworkBase;
import com.platform.usercenter.common.util.AcAppHelper;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import com.platform.usercenter.tools.json.JsonUtil;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcRefreshTokenApi.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0004\u0012\u00020\f0\nH\u0002JJ\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016¨\u0006\u0015"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcRefreshTokenApi;", "Lcom/platform/usercenter/account/ams/apis/IRefreshTokenApi;", "Landroid/content/Context;", "context", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "authCache", "", "appId", "appKey", "traceId", "Lkotlin/Function1;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "", Constants.METHOD_CALLBACK, "refreshToken", "", "isRefreshOldToken", SearchProtocol.ARG_REQUEST, "<init>", "()V", "Companion", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final a f427a = new a();
    @Deprecated
    public static w b;

    /* compiled from: AcRefreshTokenApi.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcRefreshTokenApi$Companion;", "", "()V", "METHOD_REFRESH_API", "", "REFRESH_FREQ_CONFIG_KEY", "TAG", "feqController", "Lcom/platform/usercenter/common/feq/AcFreqController;", "getFeqController", "context", "Landroid/content/Context;", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class a {
    }

    public final void a(Context context, AuthResponse authResponse, String str, String str2, String str3, Function1<? super AcApiResponse<AuthResponse>, Unit> function1) {
        long currentTimeMillis = System.currentTimeMillis();
        String envInfo = AcEnvUtil.INSTANCE.getEnvInfo(context, str, str2, authResponse.getPkgSign(), authResponse.getDeviceId());
        String id = authResponse.getId();
        boolean z = false;
        if ((id == null || id.length() == 0) && AcRequestHelper.a(authResponse)) {
            AcRequestHelper.a(context, authResponse, str);
        }
        String id2 = authResponse.getId();
        if (id2 == null || id2.length() == 0) {
            z = true;
        }
        if (z) {
            AcLogUtil.e("AcRefreshTokenApi", "refreshToken error: parse id error!traceId: " + str3);
            ResponseEnum responseEnum = ResponseEnum.PARSE_ID_ERROR;
            ((g) function1).invoke(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
            return;
        }
        RefreshTokenRequest refreshTokenRequest = new RefreshTokenRequest(str2, id2, envInfo, authResponse.getAccessToken(), authResponse.getRefreshToken(), f0.a(context).a());
        AcChainManager.addChainNode$default(str3, context, AcTraceHelper.INSTANCE.mapOfNetRequest(str, str2, authResponse.getHost()), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REFRESH_API_REQUEST, null, MapsKt.mapOf(TuplesKt.to("i", id2), TuplesKt.to("at", refreshTokenRequest.getAccessToken()), TuplesKt.to("rt", refreshTokenRequest.getRefreshToken())).toString(), null, null, 512, null);
        HashMap hashMap = new HashMap();
        hashMap.put("X-BIZ-PACKAGE", AcEnvUtil.getPkgName(context));
        hashMap.put("X-BIZ-VERSION", AcEnvUtil.getPkgVersion(context));
        hashMap.put("X-BIZ-APPKEY", str2);
        String sdkVersionName = AcAppHelper.getSdkVersionName();
        Intrinsics.checkNotNullExpressionValue(sdkVersionName, "getSdkVersionName()");
        hashMap.put("X-SDK-VERSION", sdkVersionName);
        hashMap.put("X-SDK-TYPE", AcConstants.ID_SDK_TYPE);
        hashMap.put("X-ID-SDK-VERSION", "10301");
        xv2<CoreResponse<AcRefreshTokenResponse>> a2 = ((i) z.a(context).getRetrofitApi(authResponse.getHost(), i.class)).a(hashMap, refreshTokenRequest);
        AcLogUtil.s("AcRefreshTokenApi", "refresh token by " + refreshTokenRequest + ", sign: " + refreshTokenRequest.sign + ", traceId: " + str3);
        z.a(context).handleRetrofitCall(a2, str3, new AcNetworkBase.RequestCallBack(context, str3, str, str2, authResponse, function1, refreshTokenRequest) { // from class: com.oplus.aiunit.vision.tdo

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Context f10308a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ String d;
            public final /* synthetic */ AuthResponse e;
            public final /* synthetic */ Function1 f;
            public final /* synthetic */ RefreshTokenRequest g;

            {
                this.f10308a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // com.platform.usercenter.common.net.AcNetworkBase.RequestCallBack
            public final void call(AcApiResponse acApiResponse) {
                f.a(this.f10308a, this.b, this.c, this.d, this.e, this.f, this.g, acApiResponse);
            }
        });
    }

    public static final void a(Context context, String str, String str2, String str3, AuthResponse authResponse, Function1 function1, RefreshTokenRequest refreshTokenRequest, AcApiResponse acApiResponse) {
        AuthResponse authResponse2;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(str, "$traceId");
        Intrinsics.checkNotNullParameter(str2, "$appId");
        Intrinsics.checkNotNullParameter(str3, "$appKey");
        Intrinsics.checkNotNullParameter(authResponse, "$authCache");
        Intrinsics.checkNotNullParameter(function1, "$callback");
        Intrinsics.checkNotNullParameter(refreshTokenRequest, "$request");
        if (acApiResponse.getCode() == ResponseEnum.NET_ACCOUNT_EXPIRED.getCode()) {
            AcRequestHelper.a(context);
            AcLogUtil.d("AcRefreshTokenApi", "accountStateHandle NET_ACCOUNT_EXPIRED");
        }
        String json = JsonUtil.toJson(acApiResponse);
        AcLogUtil.s("AcRefreshTokenApi", "refresh token response " + json);
        StringBuilder sb = new StringBuilder("refresh token response, code ");
        sb.append(acApiResponse.getCode());
        sb.append(", data is null? ");
        sb.append(acApiResponse.getData() == null);
        AcLogUtil.i("AcRefreshTokenApi", sb.toString());
        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
        AcChainManager.addChainNode$default(str, context, acTraceHelper.mapOfBizResponse(str2, str3, acApiResponse.getCode(), acApiResponse.getMsg()), System.currentTimeMillis(), System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REFRESH_API_RESPONSE, null, null, acTraceHelper.mapOfRefreshResponse((AcRefreshTokenResponse) acApiResponse.getData()).toString(), null, 512, null);
        if (!acApiResponse.isSuccess() || acApiResponse.getData() == null) {
            AcLogUtil.e("AcRefreshTokenApi", "refresh token error");
            function1.invoke(new AcApiResponse(acApiResponse.getCode(), acApiResponse.getMsg(), null, 4, null));
            String json2 = JsonUtil.toJson(new j(authResponse.getAccessToken(), authResponse.getRefreshToken(), authResponse.getPkgSign(), authResponse.getDeviceId()));
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(this)");
            BasicInfoBean basicInfo = AcEnvUtil.getBasicInfo(context);
            String host = authResponse.getHost();
            String pkgName = basicInfo.getPkgName();
            String pkgVersion = basicInfo.getPkgVersion();
            long j = refreshTokenRequest.timestamp;
            int code = acApiResponse.getCode();
            String msg = acApiResponse.getMsg();
            if (msg == null) {
                msg = "none";
            }
            AcTraceHelper.networkErrorTrace(str2, str3, "refreshApi", json2, host, pkgName, pkgVersion, j, code, msg, str);
            return;
        }
        AcRefreshTokenResponse acRefreshTokenResponse = (AcRefreshTokenResponse) acApiResponse.getData();
        StringBuilder sb2 = new StringBuilder("refresh token success, v3TokenResp is null? ");
        AcTokenBean acTokenBean = null;
        sb2.append((acRefreshTokenResponse != null ? acRefreshTokenResponse.getV3TokenResp() : null) == null);
        AcLogUtil.i("AcRefreshTokenApi", sb2.toString());
        if (acRefreshTokenResponse != null) {
            acTokenBean = acRefreshTokenResponse.getV3TokenResp();
        }
        if (acTokenBean != null) {
            AcTokenBean v3TokenResp = acRefreshTokenResponse.getV3TokenResp();
            Intrinsics.checkNotNull(v3TokenResp);
            String idToken = v3TokenResp.getIdToken();
            if (idToken == null) {
                idToken = authResponse.getIdToken();
            }
            AcTokenBean v3TokenResp2 = acRefreshTokenResponse.getV3TokenResp();
            Intrinsics.checkNotNull(v3TokenResp2);
            String accessToken = v3TokenResp2.getAccessToken();
            AcTokenBean v3TokenResp3 = acRefreshTokenResponse.getV3TokenResp();
            Intrinsics.checkNotNull(v3TokenResp3);
            String refreshToken = v3TokenResp3.getRefreshToken();
            String pkgSign = authResponse.getPkgSign();
            String deviceId = authResponse.getDeviceId();
            String host2 = authResponse.getHost();
            AcTokenBean v3TokenResp4 = acRefreshTokenResponse.getV3TokenResp();
            Intrinsics.checkNotNull(v3TokenResp4);
            Long accessTokenExp = v3TokenResp4.getAccessTokenExp();
            AcTokenBean v3TokenResp5 = acRefreshTokenResponse.getV3TokenResp();
            Intrinsics.checkNotNull(v3TokenResp5);
            Long refreshTokenExp = v3TokenResp5.getRefreshTokenExp();
            AcTokenBean v3TokenResp6 = acRefreshTokenResponse.getV3TokenResp();
            Intrinsics.checkNotNull(v3TokenResp6);
            Long accessTokenRfAdv = v3TokenResp6.getAccessTokenRfAdv();
            AcTokenBean v3TokenResp7 = acRefreshTokenResponse.getV3TokenResp();
            Intrinsics.checkNotNull(v3TokenResp7);
            AuthResponse authResponse3 = new AuthResponse(idToken, accessToken, refreshToken, pkgSign, deviceId, host2, accessTokenExp, refreshTokenExp, accessTokenRfAdv, v3TokenResp7.getRefreshTokenRfAdv());
            authResponse3.setId(authResponse.getId());
            authResponse3.setBrand(authResponse.getBrand());
            authResponse3.setCountry(authResponse.getCountry());
            authResponse3.setIdc(authResponse.getIdc());
            authResponse2 = authResponse3;
        } else {
            AcLogUtil.i("AcRefreshTokenApi", "Refresh token finish: Tokens are not expired! traceId: " + str);
            authResponse2 = authResponse;
        }
        function1.invoke(new AcApiResponse(ResponseEnum.SUCCESS.getCode(), null, authResponse2, 2, null));
    }
}
