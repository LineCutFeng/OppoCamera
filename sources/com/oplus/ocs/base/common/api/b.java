package com.oplus.ocs.base.common.api;

import android.os.Message;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.utils.CapabilityBaseLog;

/* loaded from: classes11.dex */
public final class b extends IAuthenticationListener.Stub {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AuthenticateCustomer f15975a;

    public b(AuthenticateCustomer authenticateCustomer) {
        this.f15975a = authenticateCustomer;
    }

    @Override // com.oplus.ocs.base.IAuthenticationListener
    public final void onFail(int i) {
        CapabilityBaseLog.w("AuthenticateCustomer", "handleAsyncAuthenticate, onFailed errorCode: " + i);
        this.f15975a.a(i);
    }

    @Override // com.oplus.ocs.base.IAuthenticationListener
    public final void onSuccess(CapabilityInfo capabilityInfo) {
        CapabilityBaseLog.i("AuthenticateCustomer", "handleAsyncAuthenticate, onSuccess");
        AuthenticateCustomer authenticateCustomer = this.f15975a;
        authenticateCustomer.getClass();
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = capabilityInfo;
        authenticateCustomer.e.sendMessage(obtain);
    }
}
