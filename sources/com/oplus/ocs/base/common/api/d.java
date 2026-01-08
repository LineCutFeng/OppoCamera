package com.oplus.ocs.base.common.api;

import android.os.Message;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.utils.CapabilityBaseLog;

/* loaded from: classes11.dex */
public final class d extends IAuthenticationListener.Stub {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ NewAuthenticateCustomer f15976a;

    public d(NewAuthenticateCustomer newAuthenticateCustomer) {
        this.f15976a = newAuthenticateCustomer;
    }

    @Override // com.oplus.ocs.base.IAuthenticationListener
    public final void onFail(int i) {
        CapabilityBaseLog.w("NewAuthenticateCustomer", "handleAsyncAuthenticate, onFailed errorCode: " + i);
        this.f15976a.a(i);
    }

    @Override // com.oplus.ocs.base.IAuthenticationListener
    public final void onSuccess(CapabilityInfo capabilityInfo) {
        CapabilityBaseLog.i("NewAuthenticateCustomer", "handleAsyncAuthenticate, onSuccess");
        NewAuthenticateCustomer newAuthenticateCustomer = this.f15976a;
        newAuthenticateCustomer.getClass();
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = capabilityInfo;
        newAuthenticateCustomer.e.sendMessage(obtain);
    }
}
