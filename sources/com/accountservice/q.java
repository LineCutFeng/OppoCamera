package com.accountservice;

import com.heytap.usercenter.accountsdk.AccountAgent;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.model.BasicUserInfo;
import com.heytap.usercenter.accountsdk.model.SignInAccount;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.mdo;
import com.oplus.aiunit.vision.s13;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcOldAccountClient.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "innerCallback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class q extends Lambda implements Function1<AcCallback<Object>, Unit> {
    public final /* synthetic */ String $traceId;
    public final /* synthetic */ o this$0;

    /* compiled from: AcOldAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/platform/usercenter/account/ams/clients/AcOldAccountClient$realGetAccountInfo$1$1", "Lcom/heytap/usercenter/accountsdk/http/AccountNameTask$onReqAccountCallback;", "Lcom/heytap/usercenter/accountsdk/model/SignInAccount;", "onReqFinish", "", "reqResult", "onReqLoading", "onReqStart", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class a implements AccountNameTask.onReqAccountCallback<SignInAccount> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f442a;
        public final /* synthetic */ AcCallback<Object> b;

        public a(String str, AcCallback<Object> acCallback) {
            this.f442a = str;
            this.b = acCallback;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
        public void onReqFinish(SignInAccount signInAccount) {
            boolean z;
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            SignInAccount signInAccount2 = signInAccount;
            AcLogUtil.s("AcOldAccountClient", "request realGetAccountInfo finish, data: " + signInAccount2 + "，traceId: " + this.f442a);
            StringBuilder sb = new StringBuilder("request realGetAccountInfo finish, data is null? ");
            boolean z2 = true;
            if (signInAccount2 == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append("，traceId: ");
            mdo.a(sb, this.f442a, "AcOldAccountClient");
            String str11 = null;
            if (signInAccount2 == null) {
                AcCallback<Object> acCallback = this.b;
                ResponseEnum responseEnum = ResponseEnum.REMOTE_DATA_NULL;
                acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null));
                return;
            }
            String str12 = "";
            if (!signInAccount2.isLogin) {
                int a2 = s.f444a.a(signInAccount2.resultCode);
                String str13 = signInAccount2.resultMsg;
                if (str13 != null) {
                    str12 = str13;
                }
                StringBuilder b = s13.b("request realGetAccountInfo fail, code: ", a2, ", msg: ", str12, "，traceId: ");
                b.append(this.f442a);
                AcLogUtil.e("AcOldAccountClient", b.toString());
                this.b.call(new AcApiResponse(a2, str12, null));
                return;
            }
            mdo.a(new StringBuilder("realGetAccountInfo success，traceId: "), this.f442a, "AcOldAccountClient");
            BasicUserInfo basicUserInfo = signInAccount2.userInfo;
            if (basicUserInfo != null) {
                str = basicUserInfo.avatarUrl;
            } else {
                str = null;
            }
            if (str == null) {
                str = str12;
            }
            if (basicUserInfo != null) {
                str2 = basicUserInfo.userName;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = str12;
            }
            if (basicUserInfo != null) {
                str3 = basicUserInfo.accountName;
            } else {
                str3 = null;
            }
            if (str3 == null) {
                str3 = str12;
            }
            if (basicUserInfo != null) {
                str4 = basicUserInfo.ssoid;
            } else {
                str4 = null;
            }
            if (str4 != null) {
                str12 = str4;
            }
            AcAccountInfo acAccountInfo = new AcAccountInfo(str, str2, str3, str12);
            if (basicUserInfo != null) {
                str5 = basicUserInfo.gender;
            } else {
                str5 = null;
            }
            acAccountInfo.setSex(str5);
            if (basicUserInfo != null) {
                str6 = basicUserInfo.classifyByAge;
            } else {
                str6 = null;
            }
            acAccountInfo.setClassifyByAge(str6);
            if (basicUserInfo != null) {
                str7 = basicUserInfo.status;
            } else {
                str7 = null;
            }
            acAccountInfo.setStatus(str7);
            if (basicUserInfo != null) {
                str8 = basicUserInfo.boundPhone;
            } else {
                str8 = null;
            }
            acAccountInfo.setMaskedMobile(str8);
            if (basicUserInfo != null) {
                str9 = basicUserInfo.boundEmail;
            } else {
                str9 = null;
            }
            acAccountInfo.setMaskedEmail(str9);
            if (basicUserInfo != null) {
                str10 = basicUserInfo.country;
            } else {
                str10 = null;
            }
            acAccountInfo.setCountry(str10);
            if (basicUserInfo == null || basicUserInfo.userNameNeedModify) {
                z2 = false;
            }
            acAccountInfo.setNameHasModified(z2);
            if (basicUserInfo != null) {
                str11 = basicUserInfo.registerTime;
            }
            acAccountInfo.setRegisterTime(str11);
            AcCallback<Object> acCallback2 = this.b;
            ResponseEnum responseEnum2 = ResponseEnum.SUCCESS;
            acCallback2.call(new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), acAccountInfo));
        }

        @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
        public void onReqLoading() {
            mdo.a(new StringBuilder("realGetAccountInfo loading..traceId: "), this.f442a, "AcOldAccountClient");
        }

        @Override // com.heytap.usercenter.accountsdk.http.AccountNameTask.onReqAccountCallback
        public void onReqStart() {
            mdo.a(new StringBuilder("realGetAccountInfo start..traceId: "), this.f442a, "AcOldAccountClient");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q(o oVar, String str) {
        super(1);
        this.this$0 = oVar;
        this.$traceId = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AcCallback<Object> acCallback) {
        invoke(acCallback);
        return Unit.INSTANCE;
    }

    public final void invoke(AcCallback<Object> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, "innerCallback");
        boolean isLogin = AccountAgent.isLogin(this.this$0.e, "");
        mdo.a(ddo.a("realGetAccountInfo, isLogin? ", isLogin, "，traceId: "), this.$traceId, "AcOldAccountClient");
        if (!isLogin) {
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
            acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
            return;
        }
        AccountAgent.getSignInAccount(this.this$0.e, "", new a(this.$traceId, acCallback));
    }
}
