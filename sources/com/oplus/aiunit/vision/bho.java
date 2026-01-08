package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: BaseHelper.java */
/* loaded from: classes3.dex */
public final class bho extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ aho f2375a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bho(aho aho, Looper looper) {
        super(looper);
        this.f2375a = aho;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        ServiceConnection serviceConnection;
        super.handleMessage(message);
        String string = message.getData().getString("IdType");
        int i = message.what;
        if (i == 1) {
            aho aho = this.f2375a;
            aho.getClass();
            if (aho.f1936a == null) {
                Log.e("IDHelper", this.f2375a.b + " 1009");
                return;
            }
            try {
                String f = this.f2375a.f(string);
                aho aho2 = this.f2375a;
                aho2.b(aho2.h, string, f);
                synchronized (this.f2375a.d) {
                    this.f2375a.d.notify();
                }
            } catch (RemoteException e) {
                d65.d("1005", e);
            } catch (Exception e2) {
                d65.d("1054", e2);
            }
        } else if (i == 2) {
            aho aho3 = this.f2375a;
            synchronized (aho3) {
                try {
                    if (aho3.f1936a != null) {
                        Context context = aho3.h;
                        if (!(context == null || (serviceConnection = aho3.e) == null)) {
                            context.unbindService(serviceConnection);
                        }
                        aho3.f1936a = null;
                    }
                } catch (Exception e3) {
                    d65.d("1010", e3);
                }
            }
        } else if (i == 3) {
            if (this.f2375a.f1936a == null) {
                Log.e("IDHelper", this.f2375a.b + " 1009");
                return;
            }
            try {
                this.f2375a.f(string);
                synchronized (this.f2375a.d) {
                    this.f2375a.d.notify();
                }
            } catch (RemoteException e4) {
                d65.d("1055", e4);
            } catch (Exception e5) {
                d65.d("1056", e5);
            }
        }
    }
}
