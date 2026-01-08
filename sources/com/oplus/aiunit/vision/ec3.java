package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import com.oplus.deepthinker.platform.server.IDeepThinkerBridge;
import java.util.NoSuchElementException;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: ClientConnection.java */
/* loaded from: classes7.dex */
public final class ec3 {
    public static final Object l = new Object();
    public static final ReentrantReadWriteLock m = new ReentrantReadWriteLock();

    /* renamed from: a  reason: collision with root package name */
    public final Context f3629a;
    public final Executor b;
    public final Handler c;
    public boolean g;
    public volatile IDeepThinkerBridge h;
    public volatile IBinder i;
    public CountDownLatch k;
    public final WeakHashMap<kzj, Object> d = new WeakHashMap<>();
    public final a e = new a();
    public final dc3 f = new dc3(this);
    public volatile int j = 0;

    /* compiled from: ClientConnection.java */
    /* loaded from: classes7.dex */
    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean z;
            CountDownLatch countDownLatch;
            StringBuilder sb = new StringBuilder("onServiceConnected ");
            if (iBinder != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            m8j.d("ClientConnection", sb.toString());
            if (iBinder != null) {
                try {
                    ReentrantReadWriteLock reentrantReadWriteLock = ec3.m;
                    reentrantReadWriteLock.writeLock().lock();
                    try {
                        ec3.this.i = iBinder;
                        ec3.this.h = IDeepThinkerBridge.Stub.asInterface(iBinder);
                        iBinder.linkToDeath(ec3.this.f, 0);
                        if (ec3.this.h != null) {
                            ec3.this.j = 2;
                        } else {
                            ec3.this.j = 3;
                        }
                        reentrantReadWriteLock.writeLock().unlock();
                        countDownLatch = ec3.this.k;
                        if (countDownLatch == null) {
                            return;
                        }
                    } catch (RemoteException e) {
                        m8j.c("ClientConnection", "onServiceConnected: ", e);
                        if (ec3.this.h != null) {
                            ec3.this.j = 2;
                        } else {
                            ec3.this.j = 3;
                        }
                        ec3.m.writeLock().unlock();
                        countDownLatch = ec3.this.k;
                        if (countDownLatch == null) {
                            return;
                        }
                    }
                    countDownLatch.countDown();
                } catch (Throwable th) {
                    if (ec3.this.h != null) {
                        ec3.this.j = 2;
                    } else {
                        ec3.this.j = 3;
                    }
                    ec3.m.writeLock().unlock();
                    CountDownLatch countDownLatch2 = ec3.this.k;
                    if (countDownLatch2 != null) {
                        countDownLatch2.countDown();
                    }
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            m8j.d("ClientConnection", "onServiceDisconnected");
            ec3 ec3 = ec3.this;
            IBinder iBinder = ec3.i;
            if (iBinder != null) {
                try {
                    iBinder.unlinkToDeath(ec3.f, 0);
                } catch (NoSuchElementException unused) {
                }
            }
            ec3.c();
        }
    }

    public ec3(Context context, ExecutorService executorService, Handler handler) {
        this.f3629a = context;
        this.b = executorService;
        this.c = handler;
        if (Process.myUid() == 1000) {
            this.g = true;
            return;
        }
        try {
            this.g = "android.uid.system".equals(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).sharedUserId);
        } catch (Exception e) {
            m8j.g("ClientConnection", "initIsSystemUser " + e);
        }
    }

    public final void a() {
        kzj[] kzjArr;
        kzj[] kzjArr2 = new kzj[0];
        synchronized (l) {
            try {
                kzjArr = (kzj[]) this.d.keySet().toArray(new kzj[0]);
            }
        }
        for (kzj kzj : kzjArr) {
        }
    }

    public final void b() {
        boolean z;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.b.execute(new on4(this, 2));
            return;
        }
        a();
    }

    /* JADX INFO: finally extract failed */
    public final void c() {
        ReentrantReadWriteLock reentrantReadWriteLock = m;
        reentrantReadWriteLock.writeLock().lock();
        if (this.j == 3) {
            try {
                m8j.d("ClientConnection", "serviceDied: already disconnected.");
                reentrantReadWriteLock.writeLock().unlock();
            } catch (Throwable th) {
                m.writeLock().unlock();
                throw th;
            }
        } else {
            try {
                try {
                    this.h.asBinder().unlinkToDeath(this.f, 0);
                    this.j = 3;
                    this.h = null;
                } catch (Exception e) {
                    m8j.c("ClientConnection", "serviceDied: ", e);
                    this.j = 3;
                    this.h = null;
                    reentrantReadWriteLock = m;
                }
                reentrantReadWriteLock.writeLock().unlock();
                b();
            } catch (Throwable th2) {
                this.j = 3;
                this.h = null;
                m.writeLock().unlock();
                b();
                throw th2;
            }
        }
    }
}
