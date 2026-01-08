package com.accountservice;

import android.content.Context;
import com.oplus.channel.client.utils.Constants;
import com.oplus.dmp.sdk.search.SearchProtocol;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.apis.beans.FileConstants;
import com.platform.usercenter.account.ams.ipc.AuthResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import com.platform.usercenter.common.util.AcLogUtil;
import com.platform.usercenter.common.util.AcRequestHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcAuthApi.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J2\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016Jb\u0010\t\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0018\u0010\u0016\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¨\u0006\u001a"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcAuthApi;", "Lcom/platform/usercenter/account/ams/apis/IAuthApi;", "", "appId", "appKey", "", "isForeground", "isShowPage", "Lcom/platform/usercenter/account/ams/bean/AcLoginParam;", SearchProtocol.ARG_REQUEST, "Lcom/platform/usercenter/account/ams/ipc/AcAuthLoginRequestBean;", "createParams", "Landroid/content/Context;", "context", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/ipc/AuthResponse;", "getLocalAuthResponse", "Ljava/lang/ref/WeakReference;", "contextRef", "traceId", "Lkotlin/Function1;", "", Constants.METHOD_CALLBACK, "<init>", "()V", "Companion", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Companion f419a = new Companion();
    @Deprecated
    public static w b;

    /* compiled from: AcAuthApi.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/platform/usercenter/account/ams/apis/AcAuthApi$Companion;", "", "()V", "AUTH_FREQ_CONFIG_KEY", "", "TAG", "feqController", "Lcom/platform/usercenter/common/feq/AcFreqController;", "getFeqController", "context", "Landroid/content/Context;", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* renamed from: com.accountservice.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class Companion {
    }

    public AcApiResponse<AuthResponse> a(Context context, String str) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "appId");
        AuthResponse authResponse = (AuthResponse) AcRequestHelper.a(context, FileConstants.AUTH_SP_NAME, str, AuthResponse.class, false, 16);
        StringBuilder sb = new StringBuilder("getLocalAuthResponse cache is null ? ");
        if (authResponse == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AcLogUtil.i("AcAuthApi", sb.toString());
        if (authResponse != null) {
            return new AcApiResponse<>(ResponseEnum.SUCCESS.getCode(), null, authResponse, 2, null);
        }
        ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
        return new AcApiResponse<>(responseEnum.getCode(), responseEnum.getRemark(), null, 4, null);
    }
}
