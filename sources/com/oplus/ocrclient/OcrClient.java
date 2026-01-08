package com.oplus.ocrclient;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.RemoteException;
import com.coloros.ocrservice.IClassifyEngine;
import com.coloros.ocrservice.IClassifyObserver;
import com.coloros.ocrservice.IDetEngine;
import com.coloros.ocrservice.IDetObserver;
import com.coloros.ocrservice.IOcrEngine;
import com.coloros.ocrservice.IOcrObserver;
import com.coloros.ocrservice.IOcrService;
import com.coloros.ocrservice.IPaddleEngine;
import com.coloros.ocrservice.IPaddleObserver;
import com.oplus.aiunit.vision.btd;
import com.oplus.aiunit.vision.ctd;
import com.oplus.aiunit.vision.dtd;
import com.oplus.aiunit.vision.etd;
import com.oplus.aiunit.vision.pz9;
import com.oplus.aiunit.vision.u0m;
import com.oplus.aiunit.vision.u9n;
import com.oplus.ocrservice.ClassifyLabel;
import com.oplus.ocrservice.DetResult;
import com.oplus.ocrservice.OcrResult;
import com.oplus.ocrservice.PaddleResult;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class OcrClient {
    @SuppressLint({"StaticFieldLeak"})
    public static Context k;
    public d b;
    public volatile Connection c;

    /* renamed from: a  reason: collision with root package name */
    public final Object f15949a = new Object();
    public final String d = "youtu";
    public final String e = "shangtang";
    public final String f = "baidu";
    public final String g = "self-dependent";
    public int h = -1;
    public final Semaphore i = new Semaphore(1);
    public final a j = new a();

    /* loaded from: classes11.dex */
    public final class Connection implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        public volatile IOcrService f15950a;
        public IOcrEngine b;
        public IClassifyEngine c;
        public IPaddleEngine d;
        public IDetEngine e;
        public final IOcrObserver.Stub f = new IOcrObserver.Stub() { // from class: com.oplus.ocrclient.OcrClient.Connection.1
            @Override // com.coloros.ocrservice.IOcrObserver
            public void onError(int i, String str) {
                OcrClient ocrClient = OcrClient.this;
                ocrClient.getClass();
                u0m.a(new c(ocrClient, i, str));
            }

            @Override // com.coloros.ocrservice.IOcrObserver
            public void onResult(OcrResult ocrResult) {
                OcrClient ocrClient = OcrClient.this;
                ocrClient.getClass();
                u0m.a(new d(ocrClient, ocrResult));
            }
        };

        public Connection() {
            new IClassifyObserver.Stub() { // from class: com.oplus.ocrclient.OcrClient.Connection.2
                @Override // com.coloros.ocrservice.IClassifyObserver
                public void onError(int i, String str) {
                    OcrClient ocrClient = OcrClient.this;
                    ocrClient.getClass();
                    u0m.a(new btd(ocrClient, i, str));
                }

                @Override // com.coloros.ocrservice.IClassifyObserver
                public void onResult(ClassifyLabel[] classifyLabelArr) {
                    OcrClient ocrClient = OcrClient.this;
                    ocrClient.getClass();
                    u0m.a(new ctd(ocrClient, classifyLabelArr));
                }
            };
            new IPaddleObserver.Stub() { // from class: com.oplus.ocrclient.OcrClient.Connection.3
                @Override // com.coloros.ocrservice.IPaddleObserver
                public void onResult(PaddleResult paddleResult) {
                    OcrClient ocrClient = OcrClient.this;
                    ocrClient.getClass();
                    u0m.a(new dtd(ocrClient, paddleResult));
                }
            };
            new IDetObserver.Stub() { // from class: com.oplus.ocrclient.OcrClient.Connection.4
                @Override // com.coloros.ocrservice.IDetObserver
                public void onResult(DetResult detResult) {
                    OcrClient ocrClient = OcrClient.this;
                    ocrClient.getClass();
                    u0m.a(new etd(ocrClient, detResult));
                }
            };
        }

        public static void b(Connection connection) {
            try {
                IOcrService iOcrService = connection.f15950a;
                if (iOcrService != null) {
                    iOcrService.asBinder().unlinkToDeath(OcrClient.this.j, 0);
                }
            } catch (Exception e) {
                pz9.a(5, "OcrClient", "disconnect, unlinkToDeath: " + e.getMessage());
            }
            Context context = OcrClient.k;
            if (context != null) {
                context.unbindService(connection);
            }
            connection.a();
        }

        public final void a() {
            synchronized (OcrClient.this.f15949a) {
                this.f15950a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                if (OcrClient.this.c == this) {
                    OcrClient.this.c = null;
                }
                OcrClient.this.getClass();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            pz9.a(4, "OcrClient", "Connect Service Successful! Connected to " + componentName);
            synchronized (OcrClient.this.f15949a) {
                this.f15950a = IOcrService.Stub.asInterface(iBinder);
                OcrClient.this.c = this;
                OcrClient.this.getClass();
                OcrClient.this.c();
                try {
                    this.f15950a.asBinder().linkToDeath(OcrClient.this.j, 0);
                } catch (RemoteException e) {
                    pz9.a(5, "OcrClient", "linkToDeath exception: " + e.getMessage());
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            pz9.a(3, "OcrClient", "Asked to disconnect from " + componentName);
            a();
        }
    }

    /* loaded from: classes11.dex */
    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            try {
                pz9.a(5, "OcrClient", "before availablePermits: " + OcrClient.this.i.availablePermits());
                synchronized (OcrClient.this.f15949a) {
                    OcrClient.this.c();
                }
                pz9.a(5, "OcrClient", "after availablePermits: " + OcrClient.this.i.availablePermits());
                Connection connection = OcrClient.this.c;
                if (connection != null) {
                    IOcrService iOcrService = connection.f15950a;
                    if (iOcrService != null) {
                        pz9.a(5, "OcrClient", "unlinkToDeath");
                        iOcrService.asBinder().unlinkToDeath(OcrClient.this.j, 0);
                    }
                    connection.a();
                }
            } catch (Exception e) {
                pz9.a(6, "OcrClient", e.getMessage());
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface b<R> {
        R a(IOcrEngine iOcrEngine, IClassifyEngine iClassifyEngine, IPaddleEngine iPaddleEngine, IDetEngine iDetEngine);
    }

    /* loaded from: classes11.dex */
    public static class c {
        @SuppressLint({"StaticFieldLeak"})

        /* renamed from: a  reason: collision with root package name */
        public static final OcrClient f15952a = new OcrClient();
    }

    /* loaded from: classes11.dex */
    public interface d {
        void onError(int i, String str);

        void onResult(OcrResult ocrResult);
    }

    public final int a() {
        boolean z;
        synchronized (this.f15949a) {
            try {
                if (this.c != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    pz9.a(3, "OcrClient", "connectToEngine has connected, return");
                    return 1;
                }
                Context context = k;
                if (context == null) {
                    pz9.a(6, "OcrClient", "mContext is null, return");
                    return -1;
                }
                Intent a2 = u9n.a(context);
                if (a2 == null) {
                    pz9.a(3, "OcrClient", "explicitIntent is null");
                    return -1;
                }
                k.bindService(a2, new Connection(), 513);
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object b(b bVar, Boolean bool, String str) {
        pz9.a(3, "OcrClient", "runAction()");
        pz9.a(3, "OcrClient", "connectToEngineSync connecting...");
        try {
            boolean tryAcquire = this.i.tryAcquire(3, TimeUnit.SECONDS);
            pz9.a(3, "OcrClient", "connectToEngineSync start acquire " + tryAcquire);
        } catch (InterruptedException e) {
            pz9.d("connectToEngineSync mSemaphore.tryAcquire() exception: ", e);
        }
        if (a() == 0) {
            try {
                boolean tryAcquire2 = this.i.tryAcquire(3, TimeUnit.SECONDS);
                pz9.a(3, "OcrClient", "connectToEngineSync end acquire " + tryAcquire2);
            } catch (InterruptedException e2) {
                pz9.d("runAction(), mSemaphore.tryAcquire() exception: ", e2);
            }
        }
        synchronized (this.f15949a) {
            c();
        }
        Connection connection = this.c;
        if (connection == null) {
            pz9.a(5, "OcrClient", str.concat(" failed: not bind to OCR engine"));
            return bool;
        }
        pz9.a(3, "OcrClient", "exe mServiceConnection.runAction()");
        try {
            IOcrService iOcrService = connection.f15950a;
            if (iOcrService == null) {
                pz9.a(5, "OcrClient", str.concat(" failed: not connected to OCR service"));
                return bool;
            }
            OcrClient ocrClient = OcrClient.this;
            if ((ocrClient.h & 1) != 0) {
                if (connection.b == null) {
                    connection.b = iOcrService.generateOcrEngine(ocrClient.d);
                }
                if (connection.b == null) {
                    pz9.a(5, "OcrClient", str + " failed: not generate to OCR engine:" + OcrClient.this.d);
                    return bool;
                }
            }
            OcrClient ocrClient2 = OcrClient.this;
            if ((ocrClient2.h & 2) != 0) {
                if (connection.c == null) {
                    connection.c = iOcrService.generateClassifyEngine(ocrClient2.e);
                }
                if (connection.c == null) {
                    pz9.a(5, "OcrClient", str + " failed: not generate to Classify engine:" + OcrClient.this.e);
                    return bool;
                }
            }
            OcrClient ocrClient3 = OcrClient.this;
            if ((ocrClient3.h & 4) != 0) {
                if (connection.d == null) {
                    connection.d = iOcrService.generatePaddleEngine(ocrClient3.f);
                }
                if (connection.d == null) {
                    pz9.a(5, "OcrClient", str + " failed: not generate to Paddle engine:" + OcrClient.this.f);
                    return bool;
                }
            }
            OcrClient ocrClient4 = OcrClient.this;
            if ((ocrClient4.h & 8) != 0) {
                if (connection.e == null) {
                    connection.e = iOcrService.generateDetEnginge(ocrClient4.g);
                }
                if (connection.e == null) {
                    pz9.a(5, "OcrClient", str + " failed: not generate to det engine:" + OcrClient.this.g);
                    return bool;
                }
            }
            return bVar.a(connection.b, connection.c, connection.d, connection.e);
        } catch (RemoteException e3) {
            pz9.d(str.concat(" failed"), e3);
            return bool;
        }
    }

    public final void c() {
        Semaphore semaphore = this.i;
        if (semaphore.availablePermits() <= 0) {
            semaphore.release();
            pz9.a(5, "OcrClient", "releaseSemaphore, current thread: " + Thread.currentThread().getId());
        }
    }

    public final synchronized int d() {
        return this.h;
    }

    public final void e(Context context) {
        k = context.getApplicationContext();
        pz9.a(4, "OcrClient", "init 2.0.0-beta4b86934");
        a();
    }

    public final void f(Bitmap bitmap, int i, boolean z) {
        ((Boolean) b(new b(this, bitmap, z, z, i), Boolean.FALSE, "ocr")).booleanValue();
    }

    public final synchronized void g(int i) {
        pz9.a(3, "OcrClient", "setAllowedEngineTypes flags:" + i);
        this.h = i;
    }
}
