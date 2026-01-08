package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import com.oplus.aiunit.vision.qco;
import com.oplus.ocs.base.IAuthenticationListener;
import com.oplus.ocs.base.IServiceBroker;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.constant.InternalClientConstants;
import com.oplus.ocs.base.utils.CapabilityBaseLog;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public final class NewAuthenticateCustomer implements IAuthenticateCustomer {
    public IServiceBroker b;
    public final Context c;
    public final String d;
    public final BaseClientHandler e;
    public final OnServiceStateChangeListener f;
    public final String g;

    /* renamed from: a  reason: collision with root package name */
    public c f15970a = null;
    public final b h = new b();

    /* loaded from: classes11.dex */
    public class a extends IAuthenticationListener.Stub {
        public a() {
        }

        @Override // com.oplus.ocs.base.IAuthenticationListener
        public final void onFail(int i) {
            NewAuthenticateCustomer.this.a(i);
        }

        @Override // com.oplus.ocs.base.IAuthenticationListener
        public final void onSuccess(CapabilityInfo capabilityInfo) {
            NewAuthenticateCustomer newAuthenticateCustomer = NewAuthenticateCustomer.this;
            newAuthenticateCustomer.getClass();
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.obj = capabilityInfo;
            newAuthenticateCustomer.e.sendMessage(obtain);
        }
    }

    /* loaded from: classes11.dex */
    public class b implements IBinder.DeathRecipient {
        public b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            IBinder asBinder;
            CapabilityBaseLog.e("NewAuthenticateCustomer", "binderDied()");
            NewAuthenticateCustomer newAuthenticateCustomer = NewAuthenticateCustomer.this;
            newAuthenticateCustomer.f15970a = null;
            IServiceBroker iServiceBroker = newAuthenticateCustomer.b;
            if (iServiceBroker != null && (asBinder = iServiceBroker.asBinder()) != null && asBinder.isBinderAlive()) {
                asBinder.unlinkToDeath(newAuthenticateCustomer.h, 0);
                newAuthenticateCustomer.b = null;
            }
        }
    }

    /* loaded from: classes11.dex */
    public class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            NewAuthenticateCustomer newAuthenticateCustomer = NewAuthenticateCustomer.this;
            CapabilityBaseLog.d("NewAuthenticateCustomer", "new ocs onServiceConnected");
            try {
                newAuthenticateCustomer.b = IServiceBroker.Stub.asInterface(iBinder);
                newAuthenticateCustomer.b.asBinder().linkToDeath(newAuthenticateCustomer.h, 0);
                newAuthenticateCustomer.e.sendEmptyMessage(3);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            NewAuthenticateCustomer newAuthenticateCustomer = NewAuthenticateCustomer.this;
            OnServiceStateChangeListener onServiceStateChangeListener = newAuthenticateCustomer.f;
            if (onServiceStateChangeListener != null) {
                onServiceStateChangeListener.onStateChange(13);
            }
            newAuthenticateCustomer.f15970a = null;
            newAuthenticateCustomer.b = null;
        }
    }

    public NewAuthenticateCustomer(Context context, String str, BaseClientHandler baseClientHandler, OnServiceStateChangeListener onServiceStateChangeListener, String str2) {
        this.c = context;
        this.d = str;
        this.e = baseClientHandler;
        this.f = onServiceStateChangeListener;
        this.g = str2;
    }

    public final void a(int i) {
        CapabilityBaseLog.i("NewAuthenticateCustomer", "errorCode " + i);
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.arg1 = i;
        this.e.sendMessage(obtain);
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final void authenticate() {
        IBinder asBinder;
        try {
            IServiceBroker iServiceBroker = this.b;
            if (iServiceBroker != null && (asBinder = iServiceBroker.asBinder()) != null && asBinder.isBinderAlive()) {
                this.b.handleAuthentication(this.d, "1.0.11", new a());
            }
        } catch (Exception e) {
            CapabilityBaseLog.e("NewAuthenticateCustomer", "the exception that service broker authenticates is" + e.getMessage());
            a(7);
        }
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final boolean connect() {
        OnServiceStateChangeListener onServiceStateChangeListener = this.f;
        if (onServiceStateChangeListener != null) {
            onServiceStateChangeListener.onStateChange(2);
        }
        Context context = this.c;
        if (e.checkInternalOptimize(context)) {
            Executors.newSingleThreadExecutor().execute(new qco(this));
        } else {
            try {
                if (context.getApplicationContext() != null) {
                    this.f15970a = new c();
                    Context applicationContext = context.getApplicationContext();
                    Intent intent = new Intent("com.oplus.ocs.openauthenticate");
                    intent.setComponent(new ComponentName(InternalClientConstants.OCS_SERVICE_PACKAGE_NAME_NEW, "com.oplus.ocs.service.OpenAuthenticateService"));
                    boolean bindService = applicationContext.bindService(intent, this.f15970a, 1);
                    CapabilityBaseLog.i("NewAuthenticateCustomer", "connect state " + bindService);
                    if (!bindService) {
                        a(3);
                    }
                } else {
                    if (onServiceStateChangeListener != null) {
                        onServiceStateChangeListener.onStateChange(2);
                    }
                    a(1009);
                }
            } catch (Exception e) {
                CapabilityBaseLog.e("NewAuthenticateCustomer", String.format("out bind get an exception %s", e.getMessage()));
            }
        }
        return true;
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final boolean connect4Stat() {
        return false;
    }

    @Override // com.oplus.ocs.base.common.api.IAuthenticateCustomer
    public final void disconnect() {
        if (this.f15970a != null) {
            Context context = this.c;
            if (context.getApplicationContext() != null) {
                try {
                    context.getApplicationContext().unbindService(this.f15970a);
                    this.b = null;
                } catch (Exception e) {
                    CapabilityBaseLog.e("NewAuthenticateCustomer", String.format("out unbind get an exception %s", e.getMessage()));
                }
            }
        }
    }
}
