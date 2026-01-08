package com.heytap.cloud.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import com.oplus.aiunit.vision.bw4;
import com.oplus.aiunit.vision.mnl;
import com.oplus.aiunit.vision.z7l;

/* loaded from: classes6.dex */
public abstract class PushAgentService extends Service {

    /* renamed from: a  reason: collision with root package name */
    public a f1499a;
    public HandlerThread b;
    public IBinder c;
    public Messenger d;

    /* loaded from: classes6.dex */
    public static class a extends z7l<PushAgentService> {
        public a(PushAgentService pushAgentService, Looper looper) {
            super(pushAgentService, looper);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [android.os.Message, java.lang.Object] */
        @Override // com.oplus.aiunit.vision.z7l
        public final void a(Message message, PushAgentService pushAgentService) {
            PushAgentService pushAgentService2 = pushAgentService;
            bw4.f(2, "PushAgentService", "PushMessengerHandler handleMessage " + message.what + ", msg.arg1:" + message.arg1);
            int i = message.sendingUid;
            if (i == -1 || mnl.a(i, pushAgentService2)) {
                Bundle data = message.getData();
                data.setClassLoader(a.class.getClassLoader());
                bw4.f(2, "PushAgentService", "handleMessage() msg id = " + message.what + ", msgType = " + message.arg1);
                if (message.what == 64) {
                    data.getString("key_push_transparent_data");
                    pushAgentService2.a();
                    bw4.f(2, "PushAgentService", "handleMessage  onPushDataTransparent end");
                    return;
                }
                return;
            }
            bw4.f(5, "PushAgentService", "cloudServiceCall: false");
        }
    }

    public abstract void a();

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (!mnl.b(this)) {
            bw4.c("PushAgentService", "CloudService Not Legal");
            return null;
        }
        if (this.c == null) {
            bw4.e("PushAgentService", "onBind");
            this.c = this.d.getBinder();
        }
        return this.c;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        if (!mnl.b(this)) {
            bw4.f(5, "PushAgentService", "CloudService Not Legal");
            return;
        }
        bw4.f(2, "PushAgentService", "onCreate");
        HandlerThread handlerThread = new HandlerThread("cloud_async_thread");
        this.b = handlerThread;
        handlerThread.start();
        this.f1499a = new a(this, getMainLooper());
        this.d = new Messenger(this.f1499a);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        if (!mnl.b(this)) {
            bw4.c("PushAgentService", "CloudService Not Legal");
            return;
        }
        bw4.e("PushAgentService", "onDestroy");
        HandlerThread handlerThread = this.b;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }
}
