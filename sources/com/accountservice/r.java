package com.accountservice;

import com.heytap.usercenter.accountsdk.AcExtension;
import com.platform.usercenter.account.ams.helper.AcProcessForegroundMonitor;
import kotlin.Metadata;

/* compiled from: AcOldAccountClient.kt */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/platform/usercenter/account/ams/clients/AcOldAccountClient$resetConfig$1$newConfig$1", "Lcom/heytap/usercenter/accountsdk/AcExtension;", "isForeground", "", "isShowAcPage", "account-service-sdk_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class r implements AcExtension {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f443a;

    public r(boolean z) {
        this.f443a = z;
    }

    @Override // com.heytap.usercenter.accountsdk.AcExtension
    public boolean isForeground() {
        return AcProcessForegroundMonitor.getInstance().isForeground();
    }

    @Override // com.heytap.usercenter.accountsdk.AcExtension
    public boolean isShowAcPage() {
        return this.f443a;
    }
}
