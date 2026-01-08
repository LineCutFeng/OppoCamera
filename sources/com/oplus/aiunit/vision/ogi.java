package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RealtimeWorker.kt */
/* loaded from: classes11.dex */
public final class ogi {

    /* renamed from: a  reason: collision with root package name */
    public final Object f8041a = new Object();
    public final a b;
    public final long c;

    /* compiled from: RealtimeWorker.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final roa f8042a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, roa roa) {
            super(looper);
            Intrinsics.checkParameterIsNotNull(looper, "looper");
            Intrinsics.checkParameterIsNotNull(roa, "trackUploadManager");
            this.f8042a = roa;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkParameterIsNotNull(message, NotificationCompat.CATEGORY_MESSAGE);
            try {
                int i = message.arg2;
                i0c i0c = tmm.f10424a;
                i0c.b(i0c, "RealtimeWorker", "appId[" + ((long) message.arg1) + "] do upload messageId=[" + message.what + ']', null, 12);
                int i2 = message.what;
                roa roa = this.f8042a;
                if (i2 == 20) {
                    Object obj = message.obj;
                    if (obj != null) {
                        roa.b((TrackBean) obj);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.record.TrackBean");
                } else if (i2 == 200) {
                    roa.g(UploadType.REALTIME.value(), i);
                } else if (i2 != 500) {
                    i0c i0c2 = tmm.f10424a;
                    i0c.h(i0c2, "RealtimeWorker", "Unexpected message received by TrackData worker: " + message, null, 12);
                } else {
                    roa.f();
                }
            } catch (RuntimeException e) {
                i0c.h(tmm.f10424a, "RealtimeWorker", "Worker throw an unhandled exception", e, 8);
            }
        }
    }

    public ogi(long j, roa roa) {
        Intrinsics.checkParameterIsNotNull(roa, "trackUploadManager");
        this.c = j;
        HandlerThread handlerThread = new HandlerThread(aw.a("com.oplus.nearx.track.internal.upload.TrackUploadManager.RealTimeWorker.", j), 10);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "thread.looper");
        this.b = new a(looper, roa);
    }

    public final void a(Message message) {
        synchronized (this.f8041a) {
            a aVar = this.b;
            if (aVar == null) {
                i0c i0c = tmm.f10424a;
                i0c.h(i0c, "RealtimeWorker", "Dead worker dropping a message: " + message.what, null, 12);
            } else {
                int i = message.what;
                if (i == 20 || !aVar.hasMessages(i)) {
                    i0c i0c2 = tmm.f10424a;
                    i0c.b(i0c2, "RealtimeWorker", "appId=[" + this.c + "] send immediately messageId=[" + message.what + "]---current thread[" + Thread.currentThread() + ']', null, 12);
                    this.b.sendMessage(message);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void b(int i) {
        Message obtain = Message.obtain();
        obtain.what = 200;
        obtain.arg1 = (int) this.c;
        obtain.arg2 = i;
        Intrinsics.checkExpressionValueIsNotNull(obtain, "m");
        a(obtain);
    }
}
