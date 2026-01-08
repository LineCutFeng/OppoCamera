package com.heytap.cloud.sdk.ocr;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.oplus.aiunit.vision.bw4;
import com.oplus.aiunit.vision.mnl;
import com.oplus.aiunit.vision.z7l;

/* loaded from: classes6.dex */
public abstract class BaseAgentService extends Service {

    /* renamed from: a  reason: collision with root package name */
    public IBinder f1500a;
    public a b;
    public Messenger c;
    public HandlerThread d;
    public HandlerThread e;

    /* loaded from: classes6.dex */
    public static class a extends z7l<BaseAgentService> {
        public final Handler b;
        public final Handler c;

        public a(BaseAgentService baseAgentService, Looper looper, z7l z7l, z7l z7l2) {
            super(baseAgentService, looper);
            this.b = z7l;
            this.c = z7l2;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.os.Message, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.z7l
        public final void a(Message message, BaseAgentService baseAgentService) {
            BaseAgentService baseAgentService2 = baseAgentService;
            int i = message.sendingUid;
            if (i == -1 || mnl.a(i, baseAgentService2)) {
                bw4.f(2, "BaseAgentService", "MessengerHandler handleMessage " + message.what + ", msg.arg1:" + message.arg1);
                int i2 = message.arg1;
                if (i2 == 0) {
                    this.b.sendMessage(Message.obtain(message));
                } else if (i2 == 1) {
                    this.c.sendMessage(Message.obtain(message));
                }
            } else {
                bw4.f(5, "BaseAgentService", "cloudServiceCall: false");
            }
        }
    }

    public static void e(Messenger messenger, int i, Bundle bundle) {
        bw4.f(3, "BaseAgentService", "returnMsg what = " + i);
        if (messenger == null) {
            bw4.f(5, "BaseAgentService", "returnMsg messenger is null, cloud app send message must has some problem!");
            return;
        }
        Message obtain = Message.obtain(null, i, 1, 0);
        obtain.setData(bundle);
        try {
            messenger.send(obtain);
        } catch (RemoteException e) {
            bw4.f(5, "BaseAgentService", "returnMsg messenger.send get exception: " + e.getMessage());
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public abstract void d();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!mnl.b(this)) {
            return null;
        }
        if (this.f1500a == null) {
            bw4.e("BaseAgentService", "onBind ");
            this.f1500a = this.c.getBinder();
        }
        return this.f1500a;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (mnl.b(this)) {
            bw4.b("BaseAgentService", "onCreate ");
            HandlerThread handlerThread = new HandlerThread("cloud_ocr_sync_thread");
            this.d = handlerThread;
            handlerThread.start();
            HandlerThread handlerThread2 = new HandlerThread("cloud_ocr_async_thread");
            this.e = handlerThread2;
            handlerThread2.start();
            b();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (mnl.b(this)) {
            bw4.e("BaseAgentService", "onDestroy");
            HandlerThread handlerThread = this.d;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            HandlerThread handlerThread2 = this.e;
            if (handlerThread2 != null) {
                handlerThread2.quitSafely();
            }
        }
    }
}
