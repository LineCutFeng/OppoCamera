package com.accountservice;

import androidx.core.app.NotificationCompat;
import com.platform.usercenter.account.ams.apis.AcCallback;
import com.platform.usercenter.account.ams.apis.beans.AcAccountToken;
import com.platform.usercenter.account.ams.apis.beans.AcApiResponse;
import com.platform.usercenter.common.util.AcLogUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcRefreshTokenApi.kt */
@Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/platform/usercenter/account/ams/apis/AcRefreshTokenApi$request$3", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "Lcom/platform/usercenter/account/ams/apis/beans/AcApiResponse;", "Lcom/platform/usercenter/account/ams/apis/beans/AcAccountToken;", NotificationCompat.CATEGORY_CALL, "", "response", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class h implements AcCallback<AcApiResponse<AcAccountToken>> {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public void call(AcApiResponse<AcAccountToken> acApiResponse) {
        boolean z;
        AcApiResponse<AcAccountToken> acApiResponse2 = acApiResponse;
        Intrinsics.checkNotNullParameter(acApiResponse2, "response");
        StringBuilder sb = new StringBuilder("refreshOldToken response code: ");
        sb.append(acApiResponse2.getCode());
        sb.append(", data is null? ");
        if (acApiResponse2.getData() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AcLogUtil.i("AcRefreshTokenApi", sb.toString());
    }
}
