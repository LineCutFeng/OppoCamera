package com.accountservice;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.WorkerThread;
import androidx.core.app.NotificationCompat;
import com.accountservice.w;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.mdo;
import com.oplus.aiunit.vision.nx9;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.platform.usercenter.account.ams.AcAccountConfig;
import com.platform.usercenter.account.ams.AcAccountManager;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.FileConstants;
import com.platform.usercenter.account.ams.apis.beans.RequestKeys;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.clients.AcAccountScheduler;
import com.platform.usercenter.account.ams.helper.AcProcessForegroundMonitor;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthLoginRequestBean;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.BasicInfoBean;
import com.platform.usercenter.account.ams.ipc.IpcRequest;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.account.ams.trace.Chain;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import com.platform.usercenter.common.util.AcThreadPoolUtils;
import com.platform.usercenter.common.util.Submitter;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcInnerAccountClient.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00016B\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0015\u0012\u0006\u0010(\u001a\u00020\u0004¢\u0006\u0004\b4\u00105J\b\u0010\u0003\u001a\u00020\u0002H\u0016J6\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0016J,\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0017J\u001c\u0010\u0011\u001a\u00020\r2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0016J\u001c\u0010\u0012\u001a\u00020\r2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0016J\u001c\u0010\u0014\u001a\u00020\r2\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n0\tH\u0016J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\nH\u0016J,\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00022\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0002J\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\nH\u0002R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u0010.\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u0010$\u001a\u0004\b1\u00102¨\u00067"}, d2 = {"Lcom/platform/usercenter/account/ams/clients/AcInnerAccountClient;", "Lcom/platform/usercenter/account/ams/clients/AcBaseAccountClient;", "", "isTokenExist", "Landroid/content/Context;", "context", "isShowPage", "Lcom/platform/usercenter/account/ams/bean/AcLoginParam;", SearchProtocol.ARG_REQUEST, "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", Constants.METHOD_CALLBACK, "", "loginWithParam", "login", "getAccountToken", "getAccountTokenAsync", "refreshToken", "Lcom/platform/usercenter/account/ams/ipc/AcAccountInfo;", "getAccountInfo", "", "getId", "isRefreshOldToken", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "response", "transferAuthResponse", "Lcom/platform/usercenter/account/ams/clients/AcAccountScheduler;", "acAccountScheduler", "Lcom/platform/usercenter/account/ams/clients/AcAccountScheduler;", "appId", "Ljava/lang/String;", "getAppId", "()Ljava/lang/String;", "Lcom/platform/usercenter/account/ams/apis/AcAuthApi;", "authApi$delegate", "Lkotlin/Lazy;", "getAuthApi", "()Lcom/platform/usercenter/account/ams/apis/AcAuthApi;", "authApi", "mContext", "Landroid/content/Context;", "Lcom/platform/usercenter/account/ams/apis/AcGetProfileApi;", "profileApi$delegate", "getProfileApi", "()Lcom/platform/usercenter/account/ams/apis/AcGetProfileApi;", "profileApi", "Lcom/platform/usercenter/account/ams/apis/AcRefreshTokenApi;", "refreshApi$delegate", "getRefreshApi", "()Lcom/platform/usercenter/account/ams/apis/AcRefreshTokenApi;", "refreshApi", "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "Companion", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class n extends k {
    public final String c;
    public Context d;
    public final AcAccountScheduler e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcAuthApi;", "invoke", "()Lcom/platform/usercenter/account/ams/apis/AcAuthApi;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    /* loaded from: classes.dex */
    public static final class a extends Lambda implements Function0<a> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "innerCallback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class b extends Lambda implements Function1<AcCallback<Object>, Unit> {
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ n this$0;

        /* compiled from: AcInnerAccountClient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "res", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/ipc/AcAccountInfo;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class a extends Lambda implements Function1<AcApiResponse<AcAccountInfo>, Unit> {
            public final /* synthetic */ AcCallback<Object> $innerCallback;
            public final /* synthetic */ String $traceId;
            public final /* synthetic */ n this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(n nVar, String str, AcCallback<Object> acCallback) {
                super(1);
                this.this$0 = nVar;
                this.$traceId = str;
                this.$innerCallback = acCallback;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AcApiResponse<AcAccountInfo> acApiResponse) {
                invoke(acApiResponse);
                return Unit.INSTANCE;
            }

            public final void invoke(AcApiResponse<AcAccountInfo> acApiResponse) {
                Intrinsics.checkNotNullParameter(acApiResponse, "res");
                StringBuilder sb = new StringBuilder("getAccountInfo response ");
                sb.append(acApiResponse.getCode());
                sb.append(", appId: ");
                sb.append(this.this$0.c);
                sb.append(", traceId: ");
                mdo.a(sb, this.$traceId, "AcInnerAccountClient");
                this.$innerCallback.call(acApiResponse);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(n nVar, String str) {
            super(1);
            this.this$0 = nVar;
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
            AcAccountConfig config = AcAccountManager.getConfig(this.this$0.c);
            String appKey = config != null ? config.getAppKey() : null;
            if (appKey == null) {
                appKey = "";
            }
            n nVar = this.this$0;
            Context context = nVar.d;
            String str = nVar.c;
            String str2 = this.$traceId;
            a aVar = new a(nVar, str2, acCallback);
            ((d) this.this$0.h.getValue()).getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str, "appId");
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            Intrinsics.checkNotNullParameter(str2, "traceId");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            if (((AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, str, AuthResponse.class, false, 16)) == null) {
                AcLogUtil.e("AcGetProfileApi", "request error: auth token is null, traceId: " + str2);
                ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
                aVar.invoke((a) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            w wVar = d.b;
            if (wVar == null) {
                wVar = new w.a(context, "profileApiControl").a("STRATEGY_ERROR").a();
                d.b = wVar;
                Intrinsics.checkNotNullExpressionValue(wVar, "Builder(context, GET_PRO… = this\n                }");
            }
            String a2 = wVar.a(str + "_get_profile_api");
            if (a2 != null) {
                AcLogUtil.e("AcGetProfileApi", "request freq, interrupted by " + a2 + " , traceId: " + str2);
                ResponseEnum responseEnum2 = ResponseEnum.GET_PROFILE_FREQUENTLY_ERROR;
                aVar.invoke((a) new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null));
                return;
            }
            IpcRequest ipcRequest = new IpcRequest();
            ipcRequest.setRequestType(-1002);
            BasicInfoBean basicInfo = AcEnvUtil.getBasicInfo(context);
            basicInfo.setBizAppId(str);
            basicInfo.setBizAppKey(appKey);
            AcRequestHelper.a(false, context, ipcRequest, basicInfo, AcAccountInfo.class, str2, false, new e(str2, wVar, str, aVar));
        }
    }

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "submitter", "Lcom/platform/usercenter/common/util/Submitter;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class c extends Lambda implements Function1<Submitter<AcApiResponse<AcAccountToken>>, Unit> {
        public final /* synthetic */ n this$0;

        /* compiled from: AcInnerAccountClient.kt */
        @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/platform/usercenter/account/ams/clients/AcInnerAccountClient$getAccountToken$response$1$1", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", NotificationCompat.CATEGORY_CALL, "", "response", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class a implements AcCallback<AcApiResponse<AcAccountToken>> {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Submitter<AcApiResponse<AcAccountToken>> f435a;

            public a(Submitter<AcApiResponse<AcAccountToken>> submitter) {
                this.f435a = submitter;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // com.platform.usercenter.account.ams.apis.AcCallback
            public void call(AcApiResponse<AcAccountToken> acApiResponse) {
                AcApiResponse<AcAccountToken> acApiResponse2 = acApiResponse;
                Intrinsics.checkNotNullParameter(acApiResponse2, "response");
                this.f435a.submit(acApiResponse2);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(n nVar) {
            super(1);
            this.this$0 = nVar;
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

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/platform/usercenter/account/ams/clients/AcInnerAccountClient$getAccountTokenAsync$innerCallback$1", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", NotificationCompat.CATEGORY_CALL, "", "response", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class d implements AcCallback<AcApiResponse<AcAccountToken>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ n f436a;
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> b;

        public d(n nVar, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            this.f436a = nVar;
            this.b = acCallback;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcAccountToken> acApiResponse) {
            boolean z;
            AcApiResponse<AcAccountToken> acApiResponse2 = acApiResponse;
            Intrinsics.checkNotNullParameter(acApiResponse2, "response");
            AcLogUtil.s("AcInnerAccountClient", "getAccountTokenAsync callback " + AcJsonUtils.toJson(acApiResponse2) + ", appId: " + this.f436a.c);
            StringBuilder sb = new StringBuilder("getAccountTokenAsync callback code: ");
            sb.append(acApiResponse2.getCode());
            sb.append(", data is null? ");
            if (acApiResponse2.getData() == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            AcLogUtil.i("AcInnerAccountClient", sb.toString());
            if (acApiResponse2.isSuccess()) {
                this.b.call(acApiResponse2);
                return;
            }
            AcCallback<AcApiResponse<AcAccountToken>> acCallback = this.b;
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
            acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
        }
    }

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "innerCallback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class e extends Lambda implements Function1<AcCallback<Object>, Unit> {
        public final /* synthetic */ AcAccountConfig $config;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $isShowPage;
        public final /* synthetic */ AcLoginParam $request;
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ n this$0;

        /* compiled from: AcInnerAccountClient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "res", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class a extends Lambda implements Function1<AcApiResponse<AuthResponse>, Unit> {
            public final /* synthetic */ AcCallback<Object> $innerCallback;
            public final /* synthetic */ String $traceId;
            public final /* synthetic */ n this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(n nVar, String str, AcCallback<Object> acCallback) {
                super(1);
                this.this$0 = nVar;
                this.$traceId = str;
                this.$innerCallback = acCallback;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AcApiResponse<AuthResponse> acApiResponse) {
                invoke(acApiResponse);
                return Unit.INSTANCE;
            }

            public final void invoke(AcApiResponse<AuthResponse> acApiResponse) {
                Intrinsics.checkNotNullParameter(acApiResponse, "res");
                StringBuilder sb = new StringBuilder("login response ");
                sb.append(acApiResponse.getCode());
                sb.append(", appId: ");
                sb.append(this.this$0.c);
                sb.append(", traceId: ");
                mdo.a(sb, this.$traceId, "AcInnerAccountClient");
                this.$innerCallback.call(this.this$0.a(acApiResponse));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, n nVar, String str, AcAccountConfig acAccountConfig, boolean z, AcLoginParam acLoginParam) {
            super(1);
            this.$context = context;
            this.this$0 = nVar;
            this.$traceId = str;
            this.$config = acAccountConfig;
            this.$isShowPage = z;
            this.$request = acLoginParam;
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
            WeakReference weakReference = new WeakReference(this.$context);
            a a2 = this.this$0.a();
            Context context = this.this$0.d;
            String str = this.$traceId;
            AcAccountConfig acAccountConfig = this.$config;
            String str2 = null;
            String appId = acAccountConfig != null ? acAccountConfig.getAppId() : null;
            String str3 = "";
            if (appId == null) {
                appId = str3;
            }
            AcAccountConfig acAccountConfig2 = this.$config;
            if (acAccountConfig2 != null) {
                str2 = acAccountConfig2.getAppKey();
            }
            if (str2 != null) {
                str3 = str2;
            }
            boolean z = this.$isShowPage;
            AcLoginParam acLoginParam = this.$request;
            a aVar = new a(this.this$0, this.$traceId, acCallback);
            a2.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(weakReference, "contextRef");
            Intrinsics.checkNotNullParameter(str, "traceId");
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(str3, "appKey");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            w wVar = a.b;
            if (wVar == null) {
                wVar = new w.a(context, "authApiControl").a("STRATEGY_SUCCESS").a("STRATEGY_ERROR").a();
                a.b = wVar;
                Intrinsics.checkNotNullExpressionValue(wVar, "Builder(context, AUTH_FR… = this\n                }");
            }
            String a3 = wVar.a(appId.concat("_auth_api"));
            if (a3 != null) {
                AcLogUtil.e("AcAuthApi", "request freq, interrupted by " + a3 + " , traceId: " + str);
                if (Intrinsics.areEqual(a3, "STRATEGY_SUCCESS")) {
                    aVar.invoke((a) a2.a(context, appId));
                    return;
                }
                ResponseEnum responseEnum = ResponseEnum.AUTH_CALLED_FREQUENTLY_ERROR;
                aVar.invoke((a) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            boolean isForeground = AcProcessForegroundMonitor.getInstance().isForeground();
            String json = AcJsonUtils.toJson(new AcAuthLoginRequestBean(appId, str3, isForeground, z, null, null, acLoginParam));
            IpcRequest ipcRequest = new IpcRequest();
            ipcRequest.setRequestType(-1001);
            ipcRequest.setParamsJson(json);
            ipcRequest.setTraceId(str);
            mdo.a(nx9.b("request by isShowPage: ", z, ", isForeground: ", isForeground, ", traceId: "), str, "AcAuthApi");
            AcChainManager.addChainNode$default(str, context, AcTraceHelper.INSTANCE.mapOfBizRequest(appId, str3), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_AUTH_API_REQUEST, null, MapsKt.mapOf(TuplesKt.to("isShowPage", Boolean.valueOf(z)), TuplesKt.to("isForeground", Boolean.valueOf(isForeground))).toString(), null, null, 512, null);
            BasicInfoBean basicInfo = AcEnvUtil.getBasicInfo(context);
            basicInfo.setBizAppId(appId);
            basicInfo.setBizAppKey(str3);
            AcRequestHelper.a(true, context, weakReference, ipcRequest, basicInfo, AuthResponse.class, str, true, new b(str, context, appId, str3, wVar, aVar));
        }
    }

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/platform/usercenter/account/ams/clients/AcInnerAccountClient$loginWithParam$traceCallback$1", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", NotificationCompat.CATEGORY_CALL, "", "response", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class f implements AcCallback<AcApiResponse<AcAccountToken>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Chain f437a;
        public final /* synthetic */ n b;
        public final /* synthetic */ AcAccountConfig c;
        public final /* synthetic */ String d;
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> e;

        public f(Chain chain, n nVar, AcAccountConfig acAccountConfig, String str, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            this.f437a = chain;
            this.b = nVar;
            this.c = acAccountConfig;
            this.d = str;
            this.e = acCallback;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcAccountToken> acApiResponse) {
            String str;
            AcApiResponse<AcAccountToken> acApiResponse2 = acApiResponse;
            Intrinsics.checkNotNullParameter(acApiResponse2, "response");
            Chain chain = this.f437a;
            n nVar = this.b;
            Context context = nVar.d;
            AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
            String str2 = nVar.c;
            AcAccountConfig acAccountConfig = this.c;
            if (acAccountConfig != null) {
                str = acAccountConfig.getAppKey();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            chain.add(context, acTraceHelper.mapOfBizResponse(str2, str, acApiResponse2.getCode(), acApiResponse2.getMsg()), System.currentTimeMillis(), System.currentTimeMillis(), AcTraceConstant.METHOD_ID_INNER_LOGIN_RESPONSE, "end", null, acTraceHelper.mapOfAccountToken(acApiResponse2.getData()).toString(), Boolean.valueOf(acApiResponse2.isSuccess()));
            Context context2 = this.b.d;
            z a2 = z.a(context2);
            Intrinsics.checkNotNullExpressionValue(a2, "getInstance(mContext)");
            AcChainManager.closeChain(context2, a2, this.d, !acApiResponse2.isSuccess());
            this.e.call(acApiResponse2);
        }
    }

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcGetProfileApi;", "invoke", "()Lcom/platform/usercenter/account/ams/apis/AcGetProfileApi;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    /* loaded from: classes.dex */
    public static final class g extends Lambda implements Function0<d> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final d invoke() {
            return new d();
        }
    }

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcRefreshTokenApi;", "invoke", "()Lcom/platform/usercenter/account/ams/apis/AcRefreshTokenApi;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    /* loaded from: classes.dex */
    public static final class h extends Lambda implements Function0<f> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final f invoke() {
            return new f();
        }
    }

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "innerCallback", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class i extends Lambda implements Function1<AcCallback<Object>, Unit> {
        public final /* synthetic */ AcAccountConfig $config;
        public final /* synthetic */ Context $context;
        public final /* synthetic */ boolean $isRefreshOldToken;
        public final /* synthetic */ String $traceId;
        public final /* synthetic */ n this$0;

        /* compiled from: AcInnerAccountClient.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "res", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes.dex */
        public static final class a extends Lambda implements Function1<AcApiResponse<AuthResponse>, Unit> {
            public final /* synthetic */ AcCallback<Object> $innerCallback;
            public final /* synthetic */ String $traceId;
            public final /* synthetic */ n this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(n nVar, String str, AcCallback<Object> acCallback) {
                super(1);
                this.this$0 = nVar;
                this.$traceId = str;
                this.$innerCallback = acCallback;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AcApiResponse<AuthResponse> acApiResponse) {
                invoke(acApiResponse);
                return Unit.INSTANCE;
            }

            public final void invoke(AcApiResponse<AuthResponse> acApiResponse) {
                Intrinsics.checkNotNullParameter(acApiResponse, "res");
                StringBuilder sb = new StringBuilder("refreshToken response ");
                sb.append(acApiResponse.getCode());
                sb.append(", appId: ");
                sb.append(this.this$0.c);
                sb.append(", traceId: ");
                mdo.a(sb, this.$traceId, "AcInnerAccountClient");
                this.$innerCallback.call(this.this$0.a(acApiResponse));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(n nVar, Context context, AcAccountConfig acAccountConfig, String str, boolean z) {
            super(1);
            this.this$0 = nVar;
            this.$context = context;
            this.$config = acAccountConfig;
            this.$traceId = str;
            this.$isRefreshOldToken = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AcCallback<Object> acCallback) {
            invoke(acCallback);
            return Unit.INSTANCE;
        }

        public final void invoke(AcCallback<Object> acCallback) {
            String str;
            Intrinsics.checkNotNullParameter(acCallback, "innerCallback");
            f fVar = (f) this.this$0.g.getValue();
            Context context = this.$context;
            AcAccountConfig acAccountConfig = this.$config;
            String str2 = null;
            String appId = acAccountConfig != null ? acAccountConfig.getAppId() : null;
            String str3 = appId == null ? "" : appId;
            AcAccountConfig acAccountConfig2 = this.$config;
            if (acAccountConfig2 != null) {
                str2 = acAccountConfig2.getAppKey();
            }
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            String str4 = this.$traceId;
            boolean z = this.$isRefreshOldToken;
            a aVar = new a(this.this$0, str4, acCallback);
            fVar.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(str3, "appId");
            Intrinsics.checkNotNullParameter(str, "appKey");
            Intrinsics.checkNotNullParameter(str4, "traceId");
            Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
            AuthResponse authResponse = (AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, str3, AuthResponse.class, false, 16);
            if (authResponse == null) {
                AcLogUtil.e("AcRefreshTokenApi", "request error: auth token is null, traceId: " + str4);
                ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
                aVar.invoke((a) new AcApiResponse(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            w wVar = f.b;
            if (wVar == null) {
                wVar = new w.a(context, "refreshApiControl").a("STRATEGY_SUCCESS").a("STRATEGY_ERROR").a();
                f.b = wVar;
                Intrinsics.checkNotNullExpressionValue(wVar, "Builder(context, REFRESH… = this\n                }");
            }
            String a2 = wVar.a(str3.concat("_refresh_token_api"));
            if (a2 != null) {
                AcLogUtil.e("AcRefreshTokenApi", "request freq, interrupted by " + a2 + " , traceId: " + str4);
                if (Intrinsics.areEqual(a2, "STRATEGY_SUCCESS")) {
                    aVar.invoke((a) new AcApiResponse(ResponseEnum.SUCCESS.getCode(), "request frequently", authResponse));
                    return;
                }
                ResponseEnum responseEnum2 = ResponseEnum.REFRESH_FREQUENTLY_ERROR;
                aVar.invoke((a) new AcApiResponse(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null));
                return;
            }
            fVar.a(context, authResponse, str3, str, str4, new g(str4, context, str3, wVar, aVar));
            if (z) {
                o.c.a(context).refreshToken(new h());
            }
        }
    }

    /* compiled from: AcInnerAccountClient.kt */
    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/platform/usercenter/account/ams/clients/AcInnerAccountClient$refreshToken$traceCallback$1", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", NotificationCompat.CATEGORY_CALL, "", "response", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class j implements AcCallback<AcApiResponse<AcAccountToken>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Chain f438a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ n c;
        public final /* synthetic */ AcAccountConfig d;
        public final /* synthetic */ String e;
        public final /* synthetic */ AcCallback<AcApiResponse<AcAccountToken>> f;

        public j(Chain chain, Context context, n nVar, AcAccountConfig acAccountConfig, String str, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
            this.f438a = chain;
            this.b = context;
            this.c = nVar;
            this.d = acAccountConfig;
            this.e = str;
            this.f = acCallback;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.platform.usercenter.account.ams.apis.AcCallback
        public void call(AcApiResponse<AcAccountToken> acApiResponse) {
            String str;
            AcApiResponse<AcAccountToken> acApiResponse2 = acApiResponse;
            Intrinsics.checkNotNullParameter(acApiResponse2, "response");
            Chain chain = this.f438a;
            Context context = this.b;
            AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
            String str2 = this.c.c;
            AcAccountConfig acAccountConfig = this.d;
            if (acAccountConfig != null) {
                str = acAccountConfig.getAppKey();
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            chain.add(context, acTraceHelper.mapOfBizResponse(str2, str, acApiResponse2.getCode(), acApiResponse2.getMsg()), System.currentTimeMillis(), System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REFRESH_TOKEN_RESPONSE, "end", null, acTraceHelper.mapOfAccountToken(acApiResponse2.getData()).toString(), Boolean.valueOf(acApiResponse2.isSuccess()));
            Context context2 = this.c.d;
            z a2 = z.a(context2);
            Intrinsics.checkNotNullExpressionValue(a2, "getInstance(mContext)");
            AcChainManager.closeChain(context2, a2, this.e, !acApiResponse2.isSuccess());
            this.f.call(acApiResponse2);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, Context context) {
        super(context);
        long j2;
        Intrinsics.checkNotNullParameter(str, "appId");
        Intrinsics.checkNotNullParameter(context, "mContext");
        this.c = str;
        this.d = context;
        AcAccountScheduler acAccountScheduler = new AcAccountScheduler("AcInnerAccountClient", str);
        AcAccountConfig config = AcAccountManager.getConfig(str);
        if (config != null) {
            j2 = config.getTimeout();
        } else {
            j2 = AcAccountConfig.DEFAULT_REQ_TIMEOUT;
        }
        acAccountScheduler.setTimeout(j2);
        this.e = acAccountScheduler;
        this.f = LazyKt.lazy(a.INSTANCE);
        this.g = LazyKt.lazy(h.INSTANCE);
        this.h = LazyKt.lazy(g.INSTANCE);
    }

    public final a a() {
        return (a) this.f.getValue();
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountInfo(AcCallback<AcApiResponse<AcAccountInfo>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        Context context = this.d;
        z a2 = z.a(context);
        Intrinsics.checkNotNullExpressionValue(a2, "getInstance(mContext)");
        AcChainManager.checkUpload(context, a2);
        String createTraceId = AcTraceHelper.createTraceId();
        this.e.executeAsync(RequestKeys.REQUEST_ACCOUNT_INFO, createTraceId, acCallback, new b(this, createTraceId));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    @WorkerThread
    public AcApiResponse<AcAccountToken> getAccountToken() {
        AcThreadPoolUtils.Companion companion = AcThreadPoolUtils.Companion;
        if (companion.isMainThread()) {
            AcLogUtil.e("AcInnerAccountClient", "getAccountToken error: main thread");
            ResponseEnum responseEnum = ResponseEnum.GET_TOKEN_IN_MAIN_ERROR;
            return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null);
        }
        AcApiResponse<AcAccountToken> acApiResponse = (AcApiResponse) companion.runInBlock(this.e.getTimeout(), new c(this));
        if (acApiResponse == null) {
            ResponseEnum responseEnum2 = ResponseEnum.ERROR_UNKNOWN_INNER_ERROR;
            acApiResponse = new AcApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null);
        }
        StringBuilder sb = new StringBuilder("getAccountToken response on thread: ");
        sb.append(Thread.currentThread().getId());
        sb.append(", code: ");
        sb.append(acApiResponse.getCode());
        sb.append(", appId: ");
        mdo.a(sb, this.c, "AcInnerAccountClient");
        Context context = this.d;
        z a2 = z.a(context);
        Intrinsics.checkNotNullExpressionValue(a2, "getInstance(mContext)");
        AcChainManager.checkUpload(context, a2);
        return acApiResponse;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void getAccountTokenAsync(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        long j2;
        long j3;
        long j4;
        long j5;
        Long accessTokenRfAdv;
        Long accessTokenExp;
        Long refreshTokenRfAdv;
        Long refreshTokenExp;
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        int a2 = b0.a(this.d);
        AcApiResponse<AuthResponse> a3 = a().a(this.d, this.c);
        AcLogUtil.s("AcInnerAccountClient", "getAccountTokenAsync cache " + AcJsonUtils.toJson(a3) + ", appId: " + this.c);
        AcLogUtil.i("AcInnerAccountClient", "loginStatus " + a2 + ", has cache? " + a3.isSuccess());
        d dVar = new d(this, acCallback);
        if (a2 == 1 && !a3.isSuccess()) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync to login");
            login(this.d, false, dVar);
        } else if (a2 == 2 && a3.isSuccess() && a3.getData() != null) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync， ac logout, clear");
            AcRequestHelper.a(this.d);
            ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
            acCallback.call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
        } else if (!a3.isSuccess() || a3.getData() == null) {
            AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync no cache");
            ResponseEnum responseEnum2 = ResponseEnum.ERROR_NOT_AUTH;
            acCallback.call(new AcApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null));
        } else {
            AuthResponse data = a3.getData();
            if (data == null || (refreshTokenExp = data.getRefreshTokenExp()) == null) {
                j2 = 0;
            } else {
                j2 = refreshTokenExp.longValue();
            }
            if (data == null || (refreshTokenRfAdv = data.getRefreshTokenRfAdv()) == null) {
                j3 = 0;
            } else {
                j3 = refreshTokenRfAdv.longValue();
            }
            long j6 = j3 * 1000;
            if (data == null || (accessTokenExp = data.getAccessTokenExp()) == null) {
                j4 = 0;
            } else {
                j4 = accessTokenExp.longValue();
            }
            if (data == null || (accessTokenRfAdv = data.getAccessTokenRfAdv()) == null) {
                j5 = 0;
            } else {
                j5 = accessTokenRfAdv.longValue();
            }
            long j7 = j2 - j6;
            long j8 = j4 - (j5 * 1000);
            if (j7 < 0 || j8 < 0) {
                AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync expTime is null, return");
                acCallback.call(a(a3));
            } else if (j2 == 0 && j4 == 0) {
                AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync refreshTokenExp=0 ,  to refresh");
                a(this.d, false, dVar);
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                StringBuilder a4 = gq.a("now ", currentTimeMillis, ", refreshTokenGap ");
                a4.append(j7);
                a4.append(", accessTokenGap ");
                a4.append(j8);
                AcLogUtil.d("AcInnerAccountClient", a4.toString());
                if (currentTimeMillis >= j7) {
                    AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync rf exp, to login");
                    login(this.d, false, dVar);
                } else if (currentTimeMillis >= j8) {
                    AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync ac exp, to refresh");
                    a(this.d, false, dVar);
                } else {
                    AcLogUtil.i("AcInnerAccountClient", "getAccountTokenAsync callback finish");
                    acCallback.call(a(a3));
                }
            }
        }
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public AcApiResponse<String> getId() {
        AcApiResponse<String> acApiResponse;
        boolean z;
        Context context = this.d;
        String str = this.c;
        ((d) this.h.getValue()).getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appId");
        AuthResponse authResponse = (AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, str, AuthResponse.class, false, 16);
        if (authResponse != null) {
            String id = authResponse.getId();
            boolean z2 = false;
            if (id == null || id.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && AcRequestHelper.a(authResponse)) {
                AcRequestHelper.a(context, authResponse, str);
            }
            String id2 = authResponse.getId();
            if (id2 == null || id2.length() == 0) {
                z2 = true;
            }
            if (!z2) {
                acApiResponse = new AcApiResponse<>(ResponseEnum.SUCCESS.getCode(), null, authResponse.getId(), 2, null);
            } else {
                AcLogUtil.e("AcGetProfileApi", "parse token to id error. id is null!");
                ResponseEnum responseEnum = ResponseEnum.PARSE_ID_ERROR;
                acApiResponse = new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
            }
        } else {
            AcLogUtil.e("AcGetProfileApi", "Can't get id for it didn't auth login");
            ResponseEnum responseEnum2 = ResponseEnum.ERROR_NOT_AUTH;
            acApiResponse = new AcApiResponse<>(responseEnum2.getCode(), responseEnum2.getRemark(), null, 4, null);
        }
        StringBuilder sb = new StringBuilder("getId response on ");
        sb.append(Thread.currentThread().getId());
        sb.append(", code: ");
        sb.append(acApiResponse.getCode());
        sb.append(", appId: ");
        mdo.a(sb, this.c, "AcInnerAccountClient");
        return acApiResponse;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public boolean isTokenExist() {
        boolean z = false;
        if (b0.a(this.d) == 2) {
            AcLogUtil.i("AcInnerAccountClient", "isTokenExist， ac logout, clear");
            AcRequestHelper.a(this.d);
            return false;
        }
        if (a().a(this.d, this.c).getData() != null) {
            z = true;
        }
        AcLogUtil.i("AcInnerAccountClient", "isTokenExist " + z);
        return z;
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void login(Context context, boolean z, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcInnerAccountClient", "common login");
        loginWithParam(context, z, null, acCallback);
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void loginWithParam(Context context, boolean z, AcLoginParam acLoginParam, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        AcLogUtil.i("AcInnerAccountClient", "loginWithParam request == " + acLoginParam);
        long currentTimeMillis = System.currentTimeMillis();
        String createTraceId = AcTraceHelper.createTraceId();
        AcAccountConfig config = AcAccountManager.getConfig(this.c);
        String str2 = null;
        Chain createChain$default = AcChainManager.createChain$default(createTraceId, this.c, null, 4, null);
        f fVar = new f(createChain$default, this, config, createTraceId, acCallback);
        Context context2 = this.d;
        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
        String str3 = this.c;
        if (config != null) {
            str2 = config.getAppKey();
        }
        if (str2 == null) {
            str2 = "";
        }
        Chain.add$default(createChain$default, context2, acTraceHelper.mapOfBizRequest(str3, str2), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_INNER_LOGIN_REQUEST, "start", MapsKt.mapOf(TuplesKt.to("isShowPage", String.valueOf(z))).toString(), null, null, 256, null);
        if (context instanceof Activity) {
            str = "1";
        } else {
            str = "0";
        }
        this.e.executeAsync("REQUEST_AUTH_SIGN_IN_".concat(str), createTraceId, fVar, new e(context, this, createTraceId, config, z, acLoginParam));
    }

    @Override // com.platform.usercenter.account.ams.clients.IAcAccountClient
    public void refreshToken(AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        Intrinsics.checkNotNullParameter(acCallback, Constants.METHOD_CALLBACK);
        a(this.d, true, acCallback);
    }

    public final void a(Context context, boolean z, AcCallback<AcApiResponse<AcAccountToken>> acCallback) {
        String createTraceId = AcTraceHelper.createTraceId();
        AcAccountConfig config = AcAccountManager.getConfig(this.c);
        String str = null;
        Chain createChain$default = AcChainManager.createChain$default(createTraceId, this.c, null, 4, null);
        long currentTimeMillis = System.currentTimeMillis();
        j jVar = new j(createChain$default, context, this, config, createTraceId, acCallback);
        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
        String str2 = this.c;
        if (config != null) {
            str = config.getAppKey();
        }
        if (str == null) {
            str = "";
        }
        Chain.add$default(createChain$default, context, acTraceHelper.mapOfBizRequest(str2, str), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_REFRESH_TOKEN_REQUEST, "start", null, null, null, 256, null);
        this.e.executeAsync(RequestKeys.REQUEST_REFRESH_TOKEN, createTraceId, jVar, new i(this, context, config, createTraceId, z));
    }

    public final AcApiResponse<AcAccountToken> a(AcApiResponse<AuthResponse> acApiResponse) {
        if (!acApiResponse.isSuccess()) {
            return new AcApiResponse<>(acApiResponse.getCode(), acApiResponse.getMsg(), null, 4, null);
        }
        int code = acApiResponse.getCode();
        AuthResponse data = acApiResponse.getData();
        Intrinsics.checkNotNull(data);
        String accessToken = data.getAccessToken();
        AuthResponse data2 = acApiResponse.getData();
        Intrinsics.checkNotNull(data2);
        String deviceId = data2.getDeviceId();
        AuthResponse data3 = acApiResponse.getData();
        Intrinsics.checkNotNull(data3);
        String id = data3.getId();
        if (id == null) {
            id = "";
        }
        AuthResponse data4 = acApiResponse.getData();
        Intrinsics.checkNotNull(data4);
        String brand = data4.getBrand();
        AuthResponse data5 = acApiResponse.getData();
        Intrinsics.checkNotNull(data5);
        String country = data5.getCountry();
        AuthResponse data6 = acApiResponse.getData();
        Intrinsics.checkNotNull(data6);
        return new AcApiResponse<>(code, null, new AcAccountToken(accessToken, deviceId, id, brand, country, data6.getIdc()), 2, null);
    }
}
