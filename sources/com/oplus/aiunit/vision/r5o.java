package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.glm;
import com.oplus.nearx.track.internal.common.UploadType;
import com.oplus.nearx.track.internal.record.TrackBean;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Worker.kt */
/* loaded from: classes11.dex */
public final class r5o {

    /* renamed from: a  reason: collision with root package name */
    public final Object f9291a = new Object();
    public final a b;
    public final long c;

    /* compiled from: Worker.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public final roa f9292a;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Looper looper, roa roa) {
            super(looper);
            Intrinsics.checkParameterIsNotNull(looper, "looper");
            Intrinsics.checkParameterIsNotNull(roa, "trackUploadManager");
            this.f9292a = roa;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkParameterIsNotNull(message, NotificationCompat.CATEGORY_MESSAGE);
            try {
                long j = (long) message.arg1;
                int i = message.arg2;
                i0c i0c = tmm.f10424a;
                i0c.b(i0c, "Worker", "appId[" + j + "] do upload messageId=[" + message.what + ']', null, 12);
                int i2 = message.what;
                roa roa = this.f9292a;
                if (i2 == 10) {
                    Object obj = message.obj;
                    if (obj != null) {
                        roa.b((TrackBean) obj);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.record.TrackBean");
                } else if (i2 == 400) {
                    roa.a();
                } else if (i2 == 1281) {
                    Object obj2 = message.obj;
                    if (obj2 != null) {
                        String str = (String) obj2;
                        int i3 = message.arg2;
                        i0c i0c2 = tmm.f10424a;
                        i0c.b(i0c2, "Worker", "do delay notifyUpdate(" + str + ", " + i3 + ')', null, 12);
                        glm.v.getClass();
                        glm.b.a(j).j.n(i3, str);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                } else if (i2 == 50351) {
                    Object obj3 = message.obj;
                    if (obj3 != null) {
                        String str2 = (String) obj3;
                        int i4 = message.arg2;
                        i0c i0c3 = tmm.f10424a;
                        i0c.b(i0c3, "Worker", "do delay notifyUpdate(" + str2 + ", " + i4 + ')', null, 12);
                        glm.v.getClass();
                        glm.b.a(j).j.n(i4, str2);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                } else if (i2 == 100) {
                    roa.g(UploadType.TIMING.value(), i);
                } else if (i2 == 101) {
                    roa.g(UploadType.TIMING.value(), i);
                } else if (i2 == 110) {
                    roa.g(UploadType.TIMING.value(), i);
                } else if (i2 == 111) {
                    roa.g(UploadType.TIMING.value(), i);
                } else if (i2 == 300) {
                    roa.g(UploadType.HASH.value(), i);
                } else if (i2 == 301) {
                    roa.g(UploadType.HASH.value(), i);
                } else if (i2 == 310) {
                    roa.g(UploadType.HASH.value(), i);
                } else if (i2 != 311) {
                    i0c i0c4 = tmm.f10424a;
                    i0c.h(i0c4, "Worker", "Unexpected message received by TrackData worker: " + message, null, 12);
                } else {
                    roa.g(UploadType.HASH.value(), i);
                }
            } catch (RuntimeException e) {
                i0c.h(tmm.f10424a, "Worker", "Worker throw an unhandled exception", e, 8);
            }
        }
    }

    public r5o(long j, roa roa) {
        Intrinsics.checkParameterIsNotNull(roa, "trackUploadManager");
        this.c = j;
        HandlerThread handlerThread = new HandlerThread(aw.a("com.oplus.nearx.track.internal.upload.TrackUploadManager.Worker.", j), 5);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "thread.looper");
        this.b = new a(looper, roa);
    }

    public final void a(Message message) {
        synchronized (this.f9291a) {
            a aVar = this.b;
            if (aVar == null) {
                i0c i0c = tmm.f10424a;
                i0c.h(i0c, "Worker", "Dead worker dropping a message: " + message.what, null, 12);
            } else {
                int i = message.what;
                if (i == 10 || !aVar.hasMessages(i)) {
                    i0c i0c2 = tmm.f10424a;
                    i0c.b(i0c2, "Worker", "appId=[" + this.c + "] send immediately messageId=[" + message.what + "]---current thread[" + Thread.currentThread() + ']', null, 12);
                    this.b.sendMessage(message);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void b(Message message, long j) {
        synchronized (this.f9291a) {
            a aVar = this.b;
            if (aVar == null) {
                i0c i0c = tmm.f10424a;
                i0c.h(i0c, "Worker", "Dead worker dropping a message: " + message.what, null, 12);
                Unit unit = Unit.INSTANCE;
            } else if (!aVar.hasMessages(message.what)) {
                i0c i0c2 = tmm.f10424a;
                i0c.b(i0c2, "Worker", "appId=[" + this.c + "] delay " + j + "ms send messageId=[" + message.what + "]---current thread[" + Thread.currentThread() + ']', null, 12);
                this.b.sendMessageDelayed(message, j);
            } else {
                i0c i0c3 = tmm.f10424a;
                i0c.h(i0c3, "Worker", "appId=[" + this.c + "] mHandler has Messages what: " + message.what, null, 12);
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final void c(int i, int i2, long j, String str) {
        Intrinsics.checkParameterIsNotNull(str, "productId");
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.arg1 = (int) this.c;
        obtain.arg2 = i2;
        obtain.obj = str;
        Intrinsics.checkExpressionValueIsNotNull(obtain, "m");
        b(obtain, j);
    }
}
