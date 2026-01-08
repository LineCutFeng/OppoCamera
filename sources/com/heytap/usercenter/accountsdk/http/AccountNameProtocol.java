package com.heytap.usercenter.accountsdk.http;

import android.text.TextUtils;
import com.heytap.usercenter.accountsdk.AccountResult;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.http.UCCommonResponse;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.tools.UCStatisticsHelper;
import com.heytap.usercenter.accountsdk.utils.GsonUtil;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.oplus.aiunit.vision.ax2;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.xv2;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.annotation.NoSign;
import com.platform.usercenter.basic.annotation.Path;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.algorithm.UCSignHelper;
import com.platform.usercenter.tools.log.UCLogUtil;
import org.json.JSONObject;

@Keep
@Deprecated
/* loaded from: classes6.dex */
public class AccountNameProtocol {
    private static final String OP_INVALID_TOKEN_MD5 = "op_invalid_token_md5";
    private static final String TAG = "AccountNameProtocol";

    @Path(path = "v5.0/userinfo/basic")
    @Deprecated
    @Keep
    /* loaded from: classes6.dex */
    public static class AccountNameParam extends UCAccountHostParam {
        private String userToken;
        private long timestamp = System.currentTimeMillis();
        @NoSign
        public String sign = MD5Util.md5Hex(UCSignHelper.signWithAnnotation(this));

        public AccountNameParam(String str) {
            this.userToken = str;
        }
    }

    /* loaded from: classes6.dex */
    public class a extends UCCommonResponse<BasicUserInfo> {
        /* renamed from: a */
        public BasicUserInfo parserData(JSONObject jSONObject) {
            return null;
        }
    }

    /* loaded from: classes6.dex */
    public class b implements ax2<CoreResponse<BasicUserInfo>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountNameTask.onReqAccountCallback f1579a;
        final /* synthetic */ String b;
        final /* synthetic */ UCStatisticsHelper.StatBuilder c;

        /* loaded from: classes6.dex */
        public class a extends UCCommonResponse<BasicUserInfo> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ nyi f1580a;

            public a(nyi nyi) {
                this.f1580a = nyi;
            }

            /* renamed from: a */
            public BasicUserInfo parserData(JSONObject jSONObject) {
                T t;
                if (!this.f1580a.b() || (t = this.f1580a.b) == 0) {
                    return null;
                }
                return (BasicUserInfo) ((CoreResponse) t).data;
            }
        }

        /* renamed from: com.heytap.usercenter.accountsdk.http.AccountNameProtocol$b$b  reason: collision with other inner class name */
        /* loaded from: classes6.dex */
        public class C0075b extends UCCommonResponse<BasicUserInfo> {
            public C0075b() {
            }

            /* renamed from: a */
            public BasicUserInfo parserData(JSONObject jSONObject) {
                return null;
            }
        }

        public b(AccountNameTask.onReqAccountCallback onreqaccountcallback, String str, UCStatisticsHelper.StatBuilder statBuilder) {
            this.f1579a = onreqaccountcallback;
            this.b = str;
            this.c = statBuilder;
        }

        @Override // com.oplus.aiunit.vision.ax2
        public void onFailure(xv2<CoreResponse<BasicUserInfo>> xv2, Throwable th) {
            try {
                C0075b bVar = new C0075b();
                bVar.setSuccess(false);
                bVar.error.message = th.getMessage();
                this.f1579a.onReqFinish(bVar);
                this.c.putInfo("onFailure", th.getMessage()).statistics();
            } catch (Exception e) {
                UCLogUtil.e(e);
            }
        }

        /* JADX WARN: Type inference failed for: r0v15, types: [T] */
        @Override // com.oplus.aiunit.vision.ax2
        public void onResponse(xv2<CoreResponse<BasicUserInfo>> xv2, nyi<CoreResponse<BasicUserInfo>> nyi) {
            a aVar = new a(nyi);
            boolean b = nyi.b();
            CoreResponse<BasicUserInfo> coreResponse = nyi.b;
            if (!b || coreResponse == null) {
                aVar.setSuccess(false);
                UCCommonResponse.ErrorResp errorResp = new UCCommonResponse.ErrorResp();
                aVar.error = errorResp;
                errorResp.code = String.valueOf(coreResponse);
                aVar.error.message = nyi.c();
            } else {
                aVar.setSuccess(coreResponse.isSuccess());
                aVar.data = coreResponse.data;
                if (coreResponse.error != null) {
                    UCCommonResponse.ErrorResp errorResp2 = new UCCommonResponse.ErrorResp();
                    aVar.error = errorResp2;
                    errorResp2.code = String.valueOf(coreResponse.error.code);
                    aVar.error.message = coreResponse.error.message;
                }
            }
            this.f1579a.onReqFinish(aVar);
            UCCommonResponse.ErrorResp errorResp3 = aVar.error;
            if (errorResp3 != null && StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID.equals(errorResp3.code)) {
                UCLogUtil.e(AccountNameProtocol.TAG, "token invalid, cache authToken");
                AccountPrefUtils.setString(BaseApp.mContext, "op_invalid_token_md5", MD5Util.md5Hex(this.b));
            }
            if (!nyi.b()) {
                UCStatisticsHelper.StatBuilder statBuilder = this.c;
                statBuilder.putInfo("response", nyi.a() + "  " + nyi.c()).statistics();
            } else if (coreResponse != null && coreResponse.error != null) {
                UCStatisticsHelper.StatBuilder statBuilder2 = this.c;
                statBuilder2.putInfo("response", coreResponse.error.code + "  " + coreResponse.error.message).statistics();
            }
        }
    }

    private static AccountResult formatByBasicInfo(BasicUserInfo basicUserInfo, int i, boolean z) {
        if (basicUserInfo == null) {
            return null;
        }
        AccountResult accountResult = new AccountResult();
        accountResult.setResultCode(30001001);
        accountResult.setResultMsg("success");
        accountResult.setOldUserName(basicUserInfo.userName);
        accountResult.setAccountName(basicUserInfo.accountName);
        boolean z2 = true;
        accountResult.setNameModified(!basicUserInfo.userNameNeedModify);
        accountResult.setNeedBind(TextUtils.isEmpty(basicUserInfo.boundPhone));
        if (i <= 330) {
            z2 = false;
        }
        accountResult.setCanJump2Bind(z2);
        formatByExp(z, accountResult, basicUserInfo, i);
        return accountResult;
    }

    private static void formatByExp(boolean z, AccountResult accountResult, BasicUserInfo basicUserInfo, int i) {
        if (accountResult != null && basicUserInfo != null && z && i < 500) {
            accountResult.setNameModified(true);
            if (!TextUtils.isEmpty(accountResult.getAccountName())) {
                return;
            }
            if (!TextUtils.isEmpty(basicUserInfo.boundEmail)) {
                accountResult.setAccountName(basicUserInfo.boundEmail);
            } else {
                accountResult.setAccountName(basicUserInfo.userName);
            }
        }
    }

    public static void requestTask(String str, AccountNameTask.onReqAccountCallback<UCCommonResponse<BasicUserInfo>> onreqaccountcallback) {
        if (onreqaccountcallback != null) {
            onreqaccountcallback.onReqStart();
            onreqaccountcallback.onReqLoading();
            UCStatisticsHelper.StatBuilder eventId = new UCStatisticsHelper.StatBuilder().logTag(UCStatisticsHelper.LOG_TAG_106).eventId(TAG);
            AccountBasicParam accountBasicParam = new AccountBasicParam(str);
            eventId.putInfo("param", GsonUtil.toJson(accountBasicParam));
            if (TextUtils.equals(MD5Util.md5Hex(str), AccountPrefUtils.getString(BaseApp.mContext, "op_invalid_token_md5"))) {
                UCLogUtil.e(TAG, "token invalid, return and callback");
                a aVar = new a();
                aVar.setSuccess(false);
                UCCommonResponse.ErrorResp errorResp = new UCCommonResponse.ErrorResp();
                aVar.error = errorResp;
                errorResp.code = StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID;
                errorResp.message = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID);
                onreqaccountcallback.onReqFinish(aVar);
                return;
            }
            ((UCServiceApi) UCProviderRepository.provideAccountService(UCServiceApi.class)).reqSignInAccount(accountBasicParam).W7(new b(onreqaccountcallback, str, eventId));
        }
    }
}
