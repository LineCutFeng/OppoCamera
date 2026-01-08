package com.accountservice;

import android.content.Context;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AcRefreshTokenApi.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class g extends Lambda implements Function1<AcApiResponse<AuthResponse>, Unit> {
    public final /* synthetic */ String $appId;
    public final /* synthetic */ Function1<AcApiResponse<AuthResponse>, Unit> $callback;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ w $feqController;
    public final /* synthetic */ String $traceId;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super com.platform.usercenter.account.ams.apis.beans.AcApiResponse<com.platform.usercenter.account.ams.ipc.AuthResponse>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, Context context, String str2, w wVar, Function1<? super AcApiResponse<AuthResponse>, Unit> function1) {
        super(1);
        this.$traceId = str;
        this.$context = context;
        this.$appId = str2;
        this.$feqController = wVar;
        this.$callback = function1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AcApiResponse<AuthResponse> acApiResponse) {
        invoke(acApiResponse);
        return Unit.INSTANCE;
    }

    public final void invoke(AcApiResponse<AuthResponse> acApiResponse) {
        Intrinsics.checkNotNullParameter(acApiResponse, "response");
        StringBuilder sb = new StringBuilder("refreshToken response code: ");
        sb.append(acApiResponse.getCode());
        sb.append(", data is null? ");
        sb.append(acApiResponse.getData() == null);
        sb.append(", traceId: ");
        sb.append(this.$traceId);
        AcLogUtil.i("AcRefreshTokenApi", sb.toString());
        if (acApiResponse.getData() != null) {
            Context context = this.$context;
            AuthResponse data = acApiResponse.getData();
            Intrinsics.checkNotNull(data);
            AcRequestHelper.a(context, data, this.$appId);
        }
        w wVar = this.$feqController;
        String str = this.$appId;
        wVar.a(str + "_refresh_token_api", acApiResponse);
        this.$callback.invoke(acApiResponse);
    }
}
