package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.api.BaseInternalClient;
import com.oplus.ocs.base.common.api.IAuthenticateCustomer;
import com.oplus.ocs.base.common.constant.InternalClientConstants;
import com.oplus.ocs.base.utils.CapabilityBaseLog;

/* loaded from: classes11.dex */
public final class hjd implements IAuthenticateCustomer {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5109a;
    public a b;
    public final IAuthenticationListener c;
    public final BaseInternalClient d;

    /* loaded from: classes11.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                BaseInternalClient baseInternalClient = hjd.this.d;
                if (baseInternalClient != null) {
                    baseInternalClient.serviceUnbind();
                }
            } catch (Exception unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            CapabilityBaseLog.i("NewInternalCustomer", "onServiceDisconnected()");
            hjd.this.b = null;
        }
    }

    public hjd(Context context, BaseInternalClient baseInternalClient, IAuthenticationListener iAuthenticationListener) {
        this.f5109a = context;
        this.d = baseInternalClient;
        this.c = iAuthenticationListener;
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final boolean connect() {
        Context context = this.f5109a;
        boolean z = false;
        try {
            Context applicationContext = context.getApplicationContext();
            IAuthenticationListener iAuthenticationListener = this.c;
            if (applicationContext != null) {
                this.b = new a();
                Context applicationContext2 = context.getApplicationContext();
                Intent serviceIntent = this.d.getServiceIntent("com.oplus.ocs.openauthenticate", InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW, "com.oplus.ocs.service.OpenAuthenticateService");
                if (iAuthenticationListener != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBinder("internal_binder", iAuthenticationListener.asBinder());
                    serviceIntent.putExtra("internal_bundle", bundle);
                }
                z = applicationContext2.bindService(serviceIntent, this.b, 1);
                CapabilityBaseLog.e("NewInternalCustomer", "connect state - " + z);
                if (!z && iAuthenticationListener != null) {
                    try {
                        iAuthenticationListener.onFail(3);
                    } catch (Exception unused) {
                    }
                }
            } else if (iAuthenticationListener != null) {
                iAuthenticationListener.onFail(1009);
            }
        } catch (Exception e) {
            CapabilityBaseLog.e("NewInternalCustomer", String.format("in bind get an exception %s", e.getMessage()));
        }
        return z;
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final boolean connect4Stat() {
        Context context = this.f5109a;
        boolean z = false;
        try {
            Context applicationContext = context.getApplicationContext();
            IAuthenticationListener iAuthenticationListener = this.c;
            if (applicationContext != null) {
                this.b = new a();
                z = context.getApplicationContext().bindService(this.d.getServiceIntent4Stat("com.oplus.ocs.openauthenticate", InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW, "com.oplus.ocs.service.OpenAuthenticateService"), this.b, 1);
                CapabilityBaseLog.e("NewInternalCustomer", "connect stat state - " + z);
                if (!z && iAuthenticationListener != null) {
                    iAuthenticationListener.onFail(3);
                }
            } else if (iAuthenticationListener != null) {
                iAuthenticationListener.onFail(1009);
            }
        } catch (Exception e) {
            CapabilityBaseLog.e("NewInternalCustomer", String.format("in bind get an exception %s", e.getMessage()));
        }
        return z;
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final void disconnect() {
        if (this.b == null) {
            CapabilityBaseLog.e("NewInternalCustomer", "mServiceConnectionImpl is null");
            return;
        }
        Context context = this.f5109a;
        if (context.getApplicationContext() != null) {
            try {
                context.getApplicationContext().unbindService(this.b);
            } catch (Exception e) {
                CapabilityBaseLog.e("NewInternalCustomer", String.format("in unbind get an exception %s", e.getMessage()));
            }
        }
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final void authenticate() {
    }
}
