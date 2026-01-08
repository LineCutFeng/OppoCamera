package com.accountservice;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.mdo;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcGetProfileApi.kt */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/platform/usercenter/account/ams/apis/AcGetProfileApi$requestBasicInfo$2", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/ipc/AcAccountInfo;", NotificationCompat.CATEGORY_CALL, "", "response", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class e implements AcCallback<AcApiResponse<AcAccountInfo>> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f425a;
    public final /* synthetic */ w b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Function1<AcApiResponse<AcAccountInfo>, Unit> d;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super com.platform.usercenter.account.ams.apis.beans.AcApiResponse<com.platform.usercenter.account.ams.ipc.AcAccountInfo>, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public e(String str, w wVar, String str2, Function1<? super AcApiResponse<AcAccountInfo>, Unit> function1) {
        this.f425a = str;
        this.b = wVar;
        this.c = str2;
        this.d = function1;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public void call(AcApiResponse<AcAccountInfo> acApiResponse) {
        AcApiResponse<AcAccountInfo> acApiResponse2 = acApiResponse;
        Intrinsics.checkNotNullParameter(acApiResponse2, "response");
        StringBuilder sb = new StringBuilder("requestBasicInfo response code: ");
        sb.append(acApiResponse2.getCode());
        sb.append("，traceId: ");
        mdo.a(sb, this.f425a, "AcGetProfileApi");
        w wVar = this.b;
        String str = this.c;
        wVar.a(str + "_get_profile_api", acApiResponse2);
        this.d.invoke(acApiResponse2);
    }
}
