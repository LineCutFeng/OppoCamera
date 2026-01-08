package com.heytap.usercenter.accountsdk.http;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.usercenter.accountsdk.AccountAsyncTask;
import com.heytap.usercenter.accountsdk.helper.AccountPrefUtils;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.SignInAccount;
import com.heytap.usercenter.accountsdk.utils.StatusCodeUtil;
import com.heytap.usercenter.helper.NoNetworkUtil;
import com.oplus.aiunit.vision.ax2;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.xv2;
import com.platform.usercenter.basic.annotation.Keep;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.tools.algorithm.MD5Util;
import com.platform.usercenter.tools.log.UCLogUtil;

@Keep
@Deprecated
/* loaded from: classes6.dex */
public class UCDataRepository {
    public static final String OP_INVALID_TOKEN_MD5 = "op_invalid_token_md5";
    private static final String TAG = "UCDataRepository";
    private static final UCServiceApi sServiceApi = (UCServiceApi) UCProviderRepository.provideAccountService(UCServiceApi.class);

    /* loaded from: classes6.dex */
    public class a extends AccountAsyncTask {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f1582a;
        final /* synthetic */ AccountNameTask.onReqAccountCallback b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, String str, Context context2, AccountNameTask.onReqAccountCallback onreqaccountcallback) {
            super(context, str);
            this.f1582a = context2;
            this.b = onreqaccountcallback;
        }

        @Override // com.heytap.usercenter.accountsdk.AccountAsyncTask
        public void onPostExecute(AccountEntity accountEntity) {
            UCDataRepository.postReqAccountInfoCache(this.f1582a, accountEntity, this.b);
        }
    }

    /* loaded from: classes6.dex */
    public class b implements ax2<CoreResponse<BasicUserInfo>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AccountEntity f1583a;
        final /* synthetic */ Context b;
        final /* synthetic */ String c;
        final /* synthetic */ AccountNameTask.onReqAccountCallback d;
        final /* synthetic */ String e;

        /* loaded from: classes6.dex */
        public class a extends AccountAsyncTask {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ nyi f1584a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context, String str, nyi nyi) {
                super(context, str);
                this.f1584a = nyi;
            }

            @Override // com.heytap.usercenter.accountsdk.AccountAsyncTask
            public void onPostExecute(AccountEntity accountEntity) {
                b bVar = b.this;
                UCDataRepository.postReqAccountInfoResult(bVar.b, (CoreResponse) this.f1584a.b, accountEntity, bVar.c, bVar.d);
            }
        }

        public b(AccountEntity accountEntity, Context context, String str, AccountNameTask.onReqAccountCallback onreqaccountcallback, String str2) {
            this.f1583a = accountEntity;
            this.b = context;
            this.c = str;
            this.d = onreqaccountcallback;
            this.e = str2;
        }

        @Override // com.oplus.aiunit.vision.ax2
        public void onFailure(xv2<CoreResponse<BasicUserInfo>> xv2, Throwable th) {
            UCDataRepository.postReqAccountInfoResult(this.b, null, this.f1583a, this.c, this.d);
        }

        @Override // com.oplus.aiunit.vision.ax2
        public void onResponse(xv2<CoreResponse<BasicUserInfo>> xv2, nyi<CoreResponse<BasicUserInfo>> nyi) {
            if (this.f1583a != null || !nyi.b()) {
                UCLogUtil.i("UCDataRepository onResponse success");
                UCDataRepository.postReqAccountInfoResult(this.b, nyi.b, this.f1583a, this.c, this.d);
                return;
            }
            UCLogUtil.i("UCDataRepository onResponse failure");
            new a(this.b, this.e, nyi);
        }
    }

    public static void postReqAccountInfoCache(Context context, AccountEntity accountEntity, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        String str;
        SignInAccount signInAccount = new SignInAccount();
        if (accountEntity != null && (!TextUtils.isEmpty(accountEntity.accountName) || !TextUtils.isEmpty(accountEntity.ssoid))) {
            Log.i(TAG, "postReqAccountInfoCache account is not null");
            if (TextUtils.isEmpty(accountEntity.ssoid)) {
                str = accountEntity.accountName;
            } else {
                str = accountEntity.ssoid;
            }
            BasicUserInfo userInfo = AccountPrefUtils.getUserInfo(context, str);
            if (userInfo != null) {
                Log.i(TAG, "postReqAccountInfoCache account userInfo = " + userInfo.toJson());
                signInAccount.isLogin = true;
                signInAccount.resultCode = StatusCodeUtil.SUCCESS_CODE_READ_CACHE;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.SUCCESS_CODE_READ_CACHE);
                signInAccount.userInfo = userInfo;
                signInAccount.token = accountEntity.authToken;
                signInAccount.deviceId = accountEntity.deviceId;
                onreqaccountcallback.onReqFinish(signInAccount);
                return;
            }
        }
        Log.i(TAG, "postReqAccountInfoCache account isLogin = false");
        signInAccount.isLogin = false;
        signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT;
        signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_NO_NETWORT_CONNECT);
        onreqaccountcallback.onReqFinish(signInAccount);
    }

    /* access modifiers changed from: private */
    @SuppressLint({"StaticFieldLeak"})
    public static void postReqAccountInfoResult(Context context, CoreResponse<BasicUserInfo> coreResponse, AccountEntity accountEntity, String str, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        CoreResponse.ErrorResp errorResp;
        String str2;
        SignInAccount signInAccount = new SignInAccount();
        boolean z = false;
        if (coreResponse == null || !coreResponse.isSuccess()) {
            StringBuilder sb = new StringBuilder("UCDataRepository postReqAccountInfoResult failure ");
            if (accountEntity != null) {
                z = true;
            }
            sb.append(z);
            UCLogUtil.i(sb.toString());
            if (!(coreResponse == null || coreResponse.error == null)) {
                if (StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID.equals("" + coreResponse.error.code)) {
                    UCLogUtil.e(TAG, "token invalid, cache authToken");
                    AccountPrefUtils.setString(context, OP_INVALID_TOKEN_MD5, MD5Util.md5Hex(str));
                }
            }
            if (accountEntity != null) {
                postReqAccountInfoCache(context, accountEntity, onreqaccountcallback);
                return;
            }
            signInAccount.isLogin = !TextUtils.isEmpty(str);
            signInAccount.token = str;
            if (coreResponse == null || (errorResp = coreResponse.error) == null) {
                signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_OTHER;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_OTHER);
            } else {
                signInAccount.resultCode = String.valueOf(errorResp.code);
                signInAccount.resultMsg = coreResponse.error.message;
            }
        } else {
            UCLogUtil.i("UCDataRepository postReqAccountInfoResult success");
            if (accountEntity == null) {
                UCLogUtil.i("UCDataRepository postReqAccountInfoResult success account null");
                signInAccount.isLogin = false;
                signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_ACCOUNT_LOGIN_FAIL);
            } else if (coreResponse.data == null) {
                UCLogUtil.i("UCDataRepository postReqAccountInfoResult success reqResult.data = null");
                postReqAccountInfoCache(context, accountEntity, onreqaccountcallback);
                return;
            } else {
                signInAccount.isLogin = true;
                signInAccount.resultCode = "1000";
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg("1000");
                signInAccount.token = accountEntity.authToken;
                signInAccount.deviceId = accountEntity.deviceId;
                BasicUserInfo basicUserInfo = coreResponse.data;
                signInAccount.userInfo = basicUserInfo;
                if (TextUtils.isEmpty(basicUserInfo.ssoid)) {
                    signInAccount.userInfo.ssoid = accountEntity.ssoid;
                }
                signInAccount.userInfo.validTime = System.currentTimeMillis() + 600000;
                if (TextUtils.isEmpty(signInAccount.userInfo.ssoid)) {
                    str2 = accountEntity.accountName;
                } else {
                    str2 = signInAccount.userInfo.ssoid;
                }
                AccountPrefUtils.saveUserInfo(context, str2, signInAccount.userInfo);
                UCLogUtil.i("UCDataRepository postReqAccountInfoResult success signInAccount = " + signInAccount.toString());
            }
        }
        onreqaccountcallback.onReqFinish(signInAccount);
    }

    @SuppressLint({"StaticFieldLeak"})
    public static void reqAccountInfo(Context context, String str, AccountEntity accountEntity, String str2, AccountNameTask.onReqAccountCallback<SignInAccount> onreqaccountcallback) {
        if (onreqaccountcallback != null) {
            if (!NoNetworkUtil.isConnectNet(context)) {
                UCLogUtil.i("netErr post cache");
                if (accountEntity != null) {
                    postReqAccountInfoCache(context, accountEntity, onreqaccountcallback);
                } else {
                    new a(context, str2, context, onreqaccountcallback);
                }
            } else if (TextUtils.equals(str, AccountPrefUtils.getString(context, OP_INVALID_TOKEN_MD5))) {
                UCLogUtil.e(TAG, "token invalid, return and callback");
                SignInAccount signInAccount = new SignInAccount();
                signInAccount.isLogin = !TextUtils.isEmpty(str);
                signInAccount.token = str;
                signInAccount.resultCode = StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID;
                signInAccount.resultMsg = StatusCodeUtil.matchResultMsg(StatusCodeUtil.ERROR_CODE_LOGIN_STATUS_INVALID);
                onreqaccountcallback.onReqFinish(signInAccount);
            } else {
                UCLogUtil.i("UCDataRepository start");
                sServiceApi.reqSignInAccount(new AccountBasicParam(str)).W7(new b(accountEntity, context, str, onreqaccountcallback, str2));
            }
        }
    }
}
