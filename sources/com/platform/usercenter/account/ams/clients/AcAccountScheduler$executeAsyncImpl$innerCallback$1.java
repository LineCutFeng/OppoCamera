package com.platform.usercenter.account.ams.clients;

import androidx.core.app.NotificationCompat;
import com.platform.usercenter.account.ams.apis.AcCallback;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AcAccountScheduler.kt */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/platform/usercenter/account/ams/clients/AcAccountScheduler$executeAsyncImpl$innerCallback$1", "Lcom/platform/usercenter/account/ams/apis/AcCallback;", "", NotificationCompat.CATEGORY_CALL, "", "response", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcAccountScheduler$executeAsyncImpl$innerCallback$1 implements AcCallback<Object> {
    final /* synthetic */ String $methodId;
    final /* synthetic */ String $traceId;
    final /* synthetic */ AcAccountScheduler this$0;

    public AcAccountScheduler$executeAsyncImpl$innerCallback$1(AcAccountScheduler acAccountScheduler, String str, String str2) {
        this.this$0 = acAccountScheduler;
        this.$traceId = str;
        this.$methodId = str2;
    }

    @Override // com.platform.usercenter.account.ams.apis.AcCallback
    public void call(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "response");
        this.this$0.requestFinish(this.$traceId, this.$methodId, obj);
    }
}
