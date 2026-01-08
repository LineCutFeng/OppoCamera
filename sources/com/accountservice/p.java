package com.accountservice;

import com.heytap.usercenter.accountsdk.AccountAgentClient;
import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.SignInAccount;
import com.oplus.aiunit.vision.mdo;
import com.oplus.aiunit.vision.q2o;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.Metadata;

/* compiled from: AcOldAccountClient.kt */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/platform/usercenter/account/ams/clients/AcOldAccountClient$getAccountCallback$1", "Lcom/heytap/usercenter/accountsdk/http/AccountNameTask$onReqAccountCallback;", "Lcom/heytap/usercenter/accountsdk/model/SignInAccount;", "onReqFinish", "", "reqResult", "onReqLoading", "onReqStart", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class p implements AccountNameTask.onReqAccountCallback<SignInAccount> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f441a;
    public final /* synthetic */ String b;
    public final /* synthetic */ o c;
    public final /* synthetic */ AcCallback<Object> d;

    public p(String str, String str2, o oVar, AcCallback<Object> acCallback) {
        this.f441a = str;
        this.b = str2;
        this.c = oVar;
        this.d = acCallback;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
    public void onReqFinish(SignInAccount signInAccount) {
        boolean z;
        String str;
        String str2;
        String str3;
        SignInAccount signInAccount2 = signInAccount;
        AccountSDKConfig accountSDKConfig = this.c.g;
        if (accountSDKConfig != null) {
            AccountAgentClient.get().init(accountSDKConfig);
        }
        AcLogUtil.s("AcOldAccountClient", "request " + this.f441a + " finish, data: " + signInAccount2 + "，traceId: " + this.b);
        StringBuilder sb = new StringBuilder("request ");
        sb.append(this.f441a);
        sb.append(" finish, data is null? ");
        if (signInAccount2 == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("，traceId: ");
        mdo.a(sb, this.b, "AcOldAccountClient");
        if (signInAccount2 == null) {
            AcCallback<Object> acCallback = this.d;
            ResponseEnum responseEnum = ResponseEnum.REMOTE_DATA_NULL;
            acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null));
            return;
        }
        String str4 = signInAccount2.token;
        String str5 = signInAccount2.deviceId;
        String str6 = "";
        if (str5 == null) {
            str5 = str6;
        }
        BasicUserInfo basicUserInfo = signInAccount2.userInfo;
        if (basicUserInfo != null) {
            str = basicUserInfo.ssoid;
        } else {
            str = null;
        }
        if (str == null) {
            str = str6;
        }
        if (basicUserInfo != null) {
            str2 = basicUserInfo.country;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str3 = str6;
        } else {
            str3 = str2;
        }
        if (str4 == null) {
            int a2 = s.f444a.a(signInAccount2.resultCode);
            String str7 = signInAccount2.resultMsg;
            if (str7 != null) {
                str6 = str7;
            }
            StringBuilder sb2 = new StringBuilder("request ");
            q2o.a(sb2, this.f441a, " fail, code: ", a2, ", msg: ");
            sb2.append(str6);
            sb2.append("，traceId: ");
            sb2.append(this.b);
            AcLogUtil.e("AcOldAccountClient", sb2.toString());
            this.d.call(new AcApiResponse(a2, str6, null));
            return;
        }
        StringBuilder sb3 = new StringBuilder("request ");
        sb3.append(this.f441a);
        sb3.append(" success，traceId: ");
        mdo.a(sb3, this.b, "AcOldAccountClient");
        this.d.call(new AcApiResponse(ResponseEnum.SUCCESS.getCode(), null, new AcAccountToken(str4, str5, str, null, str3, null), 2, null));
    }

    @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
    public void onReqLoading() {
        StringBuilder sb = new StringBuilder("request ");
        sb.append(this.f441a);
        sb.append(" loading..traceId: ");
        mdo.a(sb, this.b, "AcOldAccountClient");
    }

    @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
    public void onReqStart() {
        StringBuilder sb = new StringBuilder("request ");
        sb.append(this.f441a);
        sb.append(" start..traceId: ");
        mdo.a(sb, this.b, "AcOldAccountClient");
    }
}
