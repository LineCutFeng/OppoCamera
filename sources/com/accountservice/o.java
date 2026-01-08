package com.accountservice;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.heytap.usercenter.accountsdk.AccountAgent;
import com.heytap.usercenter.accountsdk.AccountAgentClient;
import com.heytap.usercenter.accountsdk.AccountSDKConfig;
import com.heytap.usercenter.accountsdk.http.AccountNameTask;
import com.heytap.usercenter.accountsdk.model.AccountEntity;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.aiunit.vision.ddo;
import com.oplus.aiunit.vision.lgo;
import com.oplus.aiunit.vision.mdo;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.RequestKeys;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import com.platform.usercenter.account.ams.helper.AcProcessForegroundMonitor;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.common.util.Submitter;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcOldAccountClient.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u00015B\u0011\b\u0002\u0012\u0006\u0010*\u001a\u00020\u0002¢\u0006\u0004\b3\u00104J,\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016J6\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u001c\u0010\u0010\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016J\u001c\u0010\u0011\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0016J\u001c\u0010\u0013\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00070\u0006H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007H\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0004H\u0016J,\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u00142\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0006H\u0002J$\u0010#\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0002J\u001c\u0010$\u001a\u00020\n2\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00070\u0006H\u0002J\u0010\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0004H\u0002R\u0014\u0010(\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R$\u0010-\u001a\u0004\u0018\u00010,8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u00066"}, d2 = {"Lcom/platform/usercenter/account/ams/clients/AcOldAccountClient;", "Lcom/platform/usercenter/account/ams/clients/AcBaseAccountClient;", "Landroid/content/Context;", "context", "", "isShowPage", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", Constants.METHOD_CALLBACK, "", "login", "Lcom/platform/usercenter/account/ams/bean/AcLoginParam;", SearchProtocol.ARG_REQUEST, "loginWithParam", "getAccountToken", "getAccountTokenAsync", "refreshToken", "Lcom/platform/usercenter/account/ams/ipc/AcAccountInfo;", "getAccountInfo", "", "getId", "", "env", "isOpOverSea", "switchEnv", "(ILjava/lang/Boolean;)Z", "isTokenExist", "traceId", "method", "", "innerCallback", "Lcom/heytap/usercenter/accountsdk/http/AccountNameTask$onReqAccountCallback;", "Lcom/heytap/usercenter/accountsdk/model/SignInAccount;", "getAccountCallback", "loginBeforeV82300", "realGetAccountInfo", "showPage", "resetConfig", "Lcom/platform/usercenter/account/ams/clients/AcAccountScheduler;", "acAccountScheduler", "Lcom/platform/usercenter/account/ams/clients/AcAccountScheduler;", "mContext", "Landroid/content/Context;", "Lcom/heytap/usercenter/accountsdk/AccountSDKConfig;", "originalConfig", "Lcom/heytap/usercenter/accountsdk/AccountSDKConfig;", "getOriginalConfig$account_service_sdk_release", "()Lcom/heytap/usercenter/accountsdk/AccountSDKConfig;", "setOriginalConfig$account_service_sdk_release", "(Lcom/heytap/usercenter/accountsdk/AccountSDKConfig;)V", "<init>", "(Landroid/content/Context;)V", "Companion", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class o extends k {
    public static final a c = new a();
    @SuppressLint({"StaticFieldLeak"})
    public static o d;
    public Context e;
    public final AcAccountScheduler f = new AcAccountScheduler("AcOldAccountClient", "");
    public AccountSDKConfig g;

    /* compiled from: AcOldAccountClient.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/platform/usercenter/account/ams/clients/AcOldAccountClient$Companion;", "", "()V", "TAG", "", "mInstance", "Lcom/platform/usercenter/account/ams/clients/AcOldAccountClient;", "get", "context", "Landroid/content/Context;", "setTimeout", "", RequestParamConstant.PARAM_KEY_TIME_OUT, "", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class a {
        @JvmStatic
        public final o a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            o oVar = o.d;
            if (oVar == null) {
                synchronized (this) {
                    oVar = o.d;
                    if (oVar == null) {
                        oVar = new o(context);
                        o.d = oVar;
                    }
                }
            }
            return oVar;
        }
    }

    /* compiled from: AcOldAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "submitter", "Lcom/platform/usercenter/common/util/Submitter;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class b extends Lambda implements Function1<Submitter<AcApiResponse<AcAccountToken>>, Unit> {
        public final /* synthetic */ o this$0;

        /* compiled from: AcOldAccountClient.kt */
        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/platform/usercenter/account/ams/clients/AcOldAccountClient$getAccountToken$res$1$1", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", NotificationCompat.CATEGORY_CALL, "", "response", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class a implements AcCallback<AcApiResponse<AcAccountToken>> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Submitter<AcApiResponse<AcAccountToken>> f440a;

            public a(Submitter<AcApiResponse<AcAccountToken>> submitter) {
                this.f440a = submitter;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // com.platform.usercenter.account.ams.apis.AcCallback
            public void call(AcApiResponse<AcAccountToken> acApiResponse) {
                AcApiResponse<AcAccountToken> acApiResponse2 = acApiResponse;
                Intrinsics.checkNotNullParameter(acApiResponse2, "response");
                this.f440a.submit(acApiResponse2);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(o oVar) {
            super(1);
            this.this$0 = oVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Submitter<AcApiResponse<AcAccountToken>> submitter) {
            invoke(submitter);
            return Unit.INSTANCE;
        }

        public final void invoke(Submitter<AcApiResponse<AcAccountToken>> submitter) {
            Intrinsics.checkNotNullParameter(submitter, "submitter");
            this.this$0.getAccountTokenAsync(new a(submitter));
        }
    }

    /* compiled from: AcOldAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "innerCallback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class c extends Lambda implements Function1<AcCallback<Object>, Unit> {
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(o oVar, String str) {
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
            mdo.a(ddo.a("getAccountTokenAsync, isLogin? ", isLogin, "，traceId: "), this.$traceId, "AcOldAccountClient");
            if (!isLogin) {
                ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
                acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null));
                return;
            }
            o oVar = this.this$0;
            AccountAgent.getSignInAccount(oVar.e, "", o.a(oVar, this.$traceId, RequestKeys.REQUEST_GET_ACCOUNT_TOKEN, acCallback));
        }
    }

    /* compiled from: AcOldAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "innerCallback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class d extends Lambda implements Function1<AcCallback<Object>, Unit> {
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $isShowPage;
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(o oVar, boolean z, Context context, String str) {
            super(1);
            this.this$0 = oVar;
            this.$isShowPage = z;
            this.$context = context;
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
            o.a(this.this$0, this.$isShowPage);
            AccountAgent.reqSignInAccount(this.$context, "", o.a(this.this$0, this.$traceId, RequestKeys.REQUEST_AUTH_SIGN_IN, acCallback));
        }
    }

    /* compiled from: AcOldAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "innerCallback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class e extends Lambda implements Function1<AcCallback<Object>, Unit> {
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ o this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, o oVar) {
            super(1);
            this.$traceId = str;
            this.this$0 = oVar;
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
            if (!AcProcessForegroundMonitor.getInstance().isForeground()) {
                AcLogUtil.e("AcOldAccountClient", "refreshToken failed, app is in background，traceId: " + this.$traceId);
                acCallback.call(new AcApiResponse(ResponseEnum.ERROR_JUMP_IN_BACKGROUND.getCode(), "Can't refresh token in background", null, 4, null));
                return;
            }
            boolean isLogin = AccountAgent.isLogin(this.this$0.e, "");
            mdo.a(ddo.a("refreshToken, isLogin? ", isLogin, "，traceId: "), this.$traceId, "AcOldAccountClient");
            if (!isLogin) {
                ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
                acCallback.call(new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            o.a(this.this$0, false);
            o oVar = this.this$0;
            AccountAgent.reqSignInAccount(oVar.e, "", o.a(oVar, this.$traceId, RequestKeys.REQUEST_REFRESH_TOKEN, acCallback));
        }
    }

    public o(Context context) {
        super(context);
        this.e = context;
    }

    public static final AccountNameTask.onReqAccountCallback a(o oVar, String str, String str2, AcCallback acCallback) {
        oVar.getClass();
        return new p(str2, str, oVar, acCallback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcThreadPoolUtils.Companion companion = AcThreadPoolUtils.Companion;
        if (companion.isMainThread()) {
            AcLogUtil.i("AcOldAccountClient", "run getAccountInfo on new thread");
            companion.runOnWorkerThread(new lgo(0, this, acCallback));
            return;
        }
        String createTraceId = AcTraceHelper.createTraceId();
        this.f.executeAsync(RequestKeys.REQUEST_GET_USER_INFO, createTraceId, acCallback, new q(this, createTraceId));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<AcAccountToken> getAccountToken() {
        AcThreadPoolUtils.Companion companion = AcThreadPoolUtils.Companion;
        if (companion.isMainThread()) {
            AcLogUtil.e("AcOldAccountClient", "getAccountToken error: main thread");
            ResponseEnum responseEnum = ResponseEnum.GET_TOKEN_IN_MAIN_ERROR;
            return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null);
        }
        AcApiResponse<AcAccountToken> acApiResponse = (AcApiResponse) companion.runInBlock(this.f.getTimeout(), new b(this));
        if (acApiResponse != null) {
            return acApiResponse;
        }
        AcLogUtil.e("AcOldAccountClient", "getAccountToken error, data is null");
        ResponseEnum responseEnum2 = ResponseEnum.ERROR_UNKNOWN_INNER_ERROR;
        return new AcApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        String createTraceId = AcTraceHelper.createTraceId();
        this.f.executeAsync(RequestKeys.REQUEST_GET_ACCOUNT_TOKEN, createTraceId, acCallback, new c(this, createTraceId));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<String> getId() {
        AccountEntity accountEntity = AccountAgent.getAccountEntity(this.e, "");
        if (accountEntity == null) {
            AcLogUtil.e("AcOldAccountClient", "getId failed! User didn't login");
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
            return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
        }
        String str = accountEntity.ssoid;
        if (str == null) {
            AcLogUtil.e("AcOldAccountClient", "getId failed! id is null");
            return new AcApiResponse<>(ResponseEnum.REMOTE_DATA_NULL.getCode(), "Id is null", null, 4, null);
        }
        AcLogUtil.i("AcOldAccountClient", "getId success");
        return new AcApiResponse<>(ResponseEnum.SUCCESS.getCode(), null, str, 2, null);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean isTokenExist() {
        return AccountAgent.isLogin(this.e, "");
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void login(Context context, boolean z, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        Intrinsics.checkNotNullParameter(context, "context");
        if (c0.b(context) < 82300) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 || z) {
            String createTraceId = AcTraceHelper.createTraceId();
            this.f.executeAsync(RequestKeys.REQUEST_AUTH_SIGN_IN, createTraceId, acCallback, new d(this, z, context, createTraceId));
        } else if (AccountAgent.isLogin(context, "")) {
            AcLogUtil.i("AcOldAccountClient", "account isLogin, start getAccountToken");
            getAccountTokenAsync(acCallback);
        } else {
            AcLogUtil.i("AcOldAccountClient", "account isUnLogin, isShowPage needs to be set to true");
            ResponseEnum responseEnum = ResponseEnum.AUTH_NOT_SHOW_PAGE;
            acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null));
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void loginWithParam(Context context, boolean z, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcOldAccountClient", "not support login with param, just common login");
        login(context, z, acCallback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        String createTraceId = AcTraceHelper.createTraceId();
        this.f.executeAsync(RequestKeys.REQUEST_REFRESH_TOKEN, createTraceId, acCallback, new e(createTraceId, this));
    }

    @Override // com.accountservice.k, com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean switchEnv(int i, Boolean bool) {
        super.switchEnv(i, bool);
        return true;
    }

    public static final void a(o oVar, boolean z) {
        oVar.getClass();
        oVar.g = AccountAgentClient.get().getConfig();
        AccountAgentClient.get().init(AccountAgentClient.get().getConfig().newBuilder().extension(new r(z)).create());
    }

    public static final void a(o oVar, AcCallback acCallback) {
        Intrinsics.checkNotNullParameter(oVar, "this$0");
        Intrinsics.checkNotNullParameter(acCallback, "$callback");
        oVar.getClass();
        String createTraceId = AcTraceHelper.createTraceId();
        oVar.f.executeAsync(RequestKeys.REQUEST_GET_USER_INFO, createTraceId, acCallback, new q(oVar, createTraceId));
    }
}
