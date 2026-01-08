package com.accountservice;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.FileConstants;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.account.ams.trace.AcChainManager;
import com.platform.usercenter.account.ams.trace.AcTraceConstant;
import com.platform.usercenter.account.ams.trace.AcTraceHelper;
import com.platform.usercenter.common.util.AcEnvUtil;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcAuthApi.kt */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/platform/usercenter/account/ams/apis/AcAuthApi$request$2", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", NotificationCompat.CATEGORY_CALL, "", "response", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class b implements AcCallback<AcApiResponse<AuthResponse>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f421a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ w e;
    public final /* synthetic */ Function1<AcApiResponse<AuthResponse>, Unit> f;

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: kotlin.jvm.functions.Function1<? super com.platform.usercenter.account.ams.apis.beans.AcApiResponse<com.platform.usercenter.account.ams.ipc.AuthResponse>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public b(String str, Context context, String str2, String str3, w wVar, Function1<? super AcApiResponse<AuthResponse>, Unit> function1) {
        this.f421a = str;
        this.b = context;
        this.c = str2;
        this.d = str3;
        this.e = wVar;
        this.f = function1;
    }

    /* renamed from: a */
    public void call(AcApiResponse<AuthResponse> acApiResponse) {
        AcApiResponse<AuthResponse> acApiResponse2;
        boolean z;
        Intrinsics.checkNotNullParameter(acApiResponse, "response");
        long currentTimeMillis = System.currentTimeMillis();
        int a2 = s.f444a.a(acApiResponse.getCode());
        if (a2 != acApiResponse.getCode()) {
            acApiResponse2 = new AcApiResponse<>(a2, acApiResponse.getMsg(), acApiResponse.getData());
        } else {
            acApiResponse2 = acApiResponse;
        }
        StringBuilder sb = new StringBuilder("auth finish. response: ");
        sb.append(acApiResponse2.getCode());
        sb.append(", data is null? ");
        if (acApiResponse2.getData() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("，traceId: ");
        sb.append(this.f421a);
        AcLogUtil.i("AcAuthApi", sb.toString());
        AcLogUtil.s("AcAuthApi", "auth finish, response " + AcJsonUtils.toJson(acApiResponse2));
        String str = this.f421a;
        Context context = this.b;
        AcTraceHelper acTraceHelper = AcTraceHelper.INSTANCE;
        AcChainManager.addChainNode$default(str, context, acTraceHelper.mapOfBizResponse(this.c, this.d, acApiResponse2.getCode(), acApiResponse2.getMsg()), currentTimeMillis, System.currentTimeMillis(), AcTraceConstant.METHOD_ID_AUTH_API_RESPONSE, null, null, acTraceHelper.mapOfAuthResponse(acApiResponse2.getData()).toString(), null, 512, null);
        AuthResponse data = acApiResponse2.getData();
        if (data != null) {
            Context context2 = this.b;
            String str2 = this.c;
            if (!AcRequestHelper.a(data)) {
                AcLogUtil.e("AcAuthApi", "it parse error!");
                ResponseEnum responseEnum = ResponseEnum.PARSE_ID_ERROR;
                call(new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null));
                return;
            }
            AcRequestHelper.a(context2, data, str2);
        }
        if (a2 == ResponseEnum.REMOTE_SERVICE_DEAD.getCode()) {
            String str3 = this.c;
            String str4 = this.d;
            String pkgName = AcEnvUtil.getPkgName(this.b);
            String pkgVersion = AcEnvUtil.getPkgVersion(this.b);
            long currentTimeMillis2 = System.currentTimeMillis();
            String msg = acApiResponse.getMsg();
            if (msg == null) {
                msg = "";
            }
            acTraceHelper.binderDepthTrace(str3, str4, pkgName, pkgVersion, currentTimeMillis2, a2, msg, this.f421a);
        } else if (a2 == ResponseEnum.NET_AUTH_EXPIRED.getCode()) {
            Context context3 = this.b;
            String str5 = this.c;
            Intrinsics.checkNotNullParameter(context3, "context");
            Intrinsics.checkNotNullParameter(str5, "appId");
            AcRequestHelper.a(context3, FileConstants.AUTH_SP_NAME, str5, false, 8);
        }
        this.e.a(this.c + "_auth_api", acApiResponse2);
        this.f.invoke(acApiResponse2);
    }
}
