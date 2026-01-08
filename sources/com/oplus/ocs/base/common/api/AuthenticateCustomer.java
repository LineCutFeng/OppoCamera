package com.oplus.ocs.base.common.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import com.coloros.ocs.base.IAuthenticationListener;
import com.coloros.ocs.base.IServiceBroker;
import com.oplus.aiunit.vision.ibo;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.utils.CapabilityBaseLog;
import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public final class AuthenticateCustomer implements IAuthenticateCustomer {
    public IServiceBroker b;
    public final Context c;
    public final String d;
    public final BaseClientHandler e;
    public final OnServiceStateChangeListener f;
    public final String g;

    /* renamed from: a  reason: collision with root package name */
    public c f15961a = null;
    public final b h = new b();

    /* loaded from: classes11.dex */
    public class a extends IAuthenticationListener.Stub {
        public a() {
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public final void onFail(int i) {
            AuthenticateCustomer.this.a(i);
        }

        @Override // com.coloros.ocs.base.IAuthenticationListener
        public final void onSuccess(CapabilityInfo capabilityInfo) {
            if (capabilityInfo == null) {
                AuthenticateCustomer.this.a(7);
                return;
            }
            AuthenticateCustomer authenticateCustomer = AuthenticateCustomer.this;
            authenticateCustomer.getClass();
            Message obtain = Message.obtain();
            obtain.what = 1;
            obtain.obj = capabilityInfo;
            authenticateCustomer.e.sendMessage(obtain);
        }
    }

    /* loaded from: classes11.dex */
    public class b implements IBinder.DeathRecipient {
        public b() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            IBinder asBinder;
            CapabilityBaseLog.e("AuthenticateCustomer", "binderDied()");
            AuthenticateCustomer authenticateCustomer = AuthenticateCustomer.this;
            authenticateCustomer.f15961a = null;
            IServiceBroker iServiceBroker = authenticateCustomer.b;
            if (iServiceBroker != null && (asBinder = iServiceBroker.asBinder()) != null && asBinder.isBinderAlive()) {
                asBinder.unlinkToDeath(authenticateCustomer.h, 0);
                authenticateCustomer.b = null;
            }
        }
    }

    /* loaded from: classes11.dex */
    public class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            AuthenticateCustomer authenticateCustomer = AuthenticateCustomer.this;
            CapabilityBaseLog.d("AuthenticateCustomer", "onServiceConnected");
            try {
                authenticateCustomer.b = IServiceBroker.Stub.asInterface(iBinder);
                authenticateCustomer.b.asBinder().linkToDeath(authenticateCustomer.h, 0);
                authenticateCustomer.e.sendEmptyMessage(3);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            AuthenticateCustomer authenticateCustomer = AuthenticateCustomer.this;
            OnServiceStateChangeListener onServiceStateChangeListener = authenticateCustomer.f;
            if (onServiceStateChangeListener != null) {
                onServiceStateChangeListener.onStateChange(13);
            }
            authenticateCustomer.f15961a = null;
            authenticateCustomer.b = null;
        }
    }

    public AuthenticateCustomer(Context context, String str, BaseClientHandler baseClientHandler, OnServiceStateChangeListener onServiceStateChangeListener, String str2) {
        this.c = context;
        this.d = str;
        this.e = baseClientHandler;
        this.f = onServiceStateChangeListener;
        this.g = str2;
    }

    public final void a(int i) {
        CapabilityBaseLog.i("AuthenticateCustomer", "errorCode " + i);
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
            e.printStackTrace();
            CapabilityBaseLog.e("AuthenticateCustomer", "the exception that service broker authenticates is" + e.getMessage());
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
            Executors.newSingleThreadExecutor().execute(new ibo(this));
        } else {
            try {
                if (context.getApplicationContext() != null) {
                    this.f15961a = new c();
                    Context applicationContext = context.getApplicationContext();
                    Intent intent = new Intent("com.coloros.opencapabilityservice");
                    intent.setComponent(new ComponentName("com.coloros.ocs.opencapabilityservice", "com.coloros.ocs.opencapabilityservice.service.ColorOcsService"));
                    boolean bindService = applicationContext.bindService(intent, this.f15961a, 1);
                    CapabilityBaseLog.i("AuthenticateCustomer", "connect state " + bindService);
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
                CapabilityBaseLog.e("AuthenticateCustomer", String.format("out bind get an exception %s", e.getMessage()));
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
        if (this.f15961a != null) {
            Context context = this.c;
            if (context.getApplicationContext() != null) {
                try {
                    context.getApplicationContext().unbindService(this.f15961a);
                    this.b = null;
                } catch (Exception e) {
                    CapabilityBaseLog.e("AuthenticateCustomer", String.format("out unbind get an exception %s", e.getMessage()));
                }
            }
        }
    }
}
