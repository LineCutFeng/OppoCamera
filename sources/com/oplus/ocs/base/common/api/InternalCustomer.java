package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.coloros.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.utils.CapabilityBaseLog;
import java.util.Random;

/* loaded from: classes11.dex */
public final class InternalCustomer implements IAuthenticateCustomer {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15967a;
    public b b;
    public final IAuthenticationListener c;
    public final BaseInternalClient d;
    public final a e = new a();

    /* loaded from: classes11.dex */
    public class a extends IAuthenticationListener.Stub {
        public a() {
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public final void onFail(int i) {
            com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener = InternalCustomer.this.c;
            if (iAuthenticationListener != null) {
                iAuthenticationListener.onFail(i);
            }
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public final void onSuccess(CapabilityInfo capabilityInfo) {
            com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener = InternalCustomer.this.c;
            if (iAuthenticationListener == null) {
                return;
            }
            if (capabilityInfo == null) {
                iAuthenticationListener.onFail(7);
            } else {
                iAuthenticationListener.onSuccess(capabilityInfo);
            }
        }
    }

    /* loaded from: classes11.dex */
    public class b implements ServiceConnection {
        public b() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                BaseInternalClient baseInternalClient = InternalCustomer.this.d;
                if (baseInternalClient != null) {
                    baseInternalClient.serviceUnbind();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            CapabilityBaseLog.i("InternalCustomer", "onServiceDisconnected()");
            InternalCustomer.this.b = null;
        }
    }

    public InternalCustomer(Context context, BaseInternalClient baseInternalClient, com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener) {
        this.f15967a = context;
        this.d = baseInternalClient;
        this.c = iAuthenticationListener;
    }

    public final Intent a(a aVar) {
        Intent serviceIntent = this.d.getServiceIntent("com.coloros.opencapabilityservice", "com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService");
        Random random = new Random();
        String str = this.f15967a.getApplicationContext().hashCode() + "-" + System.currentTimeMillis() + "-" + random.nextInt(1000000);
        serviceIntent.setType(str);
        CapabilityBaseLog.i("InternalCustomer", "packageIntent hashCode = " + str);
        if (aVar != null) {
            Bundle bundle = new Bundle();
            bundle.putBinder("internal_binder", aVar.asBinder());
            serviceIntent.putExtra("internal_bundle", bundle);
        }
        return serviceIntent;
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final boolean connect() {
        Context context = this.f15967a;
        boolean z = false;
        try {
            Context applicationContext = context.getApplicationContext();
            com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener = this.c;
            if (applicationContext != null) {
                this.b = new b();
                z = context.getApplicationContext().bindService(a(this.e), this.b, 1);
                CapabilityBaseLog.e("InternalCustomer", "InternalCustomer connect state - " + z);
                if (!z && iAuthenticationListener != null) {
                    iAuthenticationListener.onFail(3);
                }
            } else if (iAuthenticationListener != null) {
                iAuthenticationListener.onFail(1009);
            }
        } catch (Exception e) {
            CapabilityBaseLog.e("InternalCustomer", String.format("in bind get an exception %s", e.getMessage()));
        }
        return z;
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final boolean connect4Stat() {
        Context context = this.f15967a;
        boolean z = false;
        try {
            Context applicationContext = context.getApplicationContext();
            com.oplus.ocs.base.IAuthenticationListener iAuthenticationListener = this.c;
            if (applicationContext != null) {
                this.b = new b();
                z = context.getApplicationContext().bindService(this.d.getServiceIntent4Stat("com.coloros.opencapabilityservice", "com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"), this.b, 1);
                CapabilityBaseLog.e("InternalCustomer", "connect stat state - " + z);
                if (!z && iAuthenticationListener != null) {
                    iAuthenticationListener.onFail(3);
                }
            } else if (iAuthenticationListener != null) {
                iAuthenticationListener.onFail(1009);
            }
        } catch (Exception e) {
            CapabilityBaseLog.e("InternalCustomer", String.format("in bind get an exception %s", e.getMessage()));
        }
        return z;
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final void disconnect() {
        if (this.b == null) {
            CapabilityBaseLog.e("InternalCustomer", "mServiceConnectionImpl is null");
            return;
        }
        Context context = this.f15967a;
        if (context.getApplicationContext() != null) {
            try {
                context.getApplicationContext().unbindService(this.b);
            } catch (Exception e) {
                CapabilityBaseLog.e("InternalCustomer", String.format("in unbind get an exception %s", e.getMessage()));
            }
        }
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final void authenticate() {
    }
}
