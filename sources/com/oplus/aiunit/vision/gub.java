package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: LoadingTimer.kt */
/* loaded from: classes9.dex */
public final class gub<Data> {

    /* renamed from: a  reason: collision with root package name */
    public final long f4757a;
    public final ptb<Data> b;
    public final Lazy c = LazyKt.lazy(new a(this));
    public boolean d;
    public boolean e;
    public long f;
    public long g;
    public boolean h;

    /* compiled from: LoadingTimer.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0 {
        final /* synthetic */ gub<Data> this$0;

        /* compiled from: LoadingTimer.kt */
        /* renamed from: com.oplus.aiunit.vision.gub$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class HandlerC0218a extends Handler {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ gub<Data> f4758a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public HandlerC0218a(gub<Data> gub, Looper looper) {
                super(looper);
                this.f4758a = gub;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: com.oplus.aiunit.vision.ptb<Data> */
            /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: com.oplus.aiunit.vision.ptb<Data> */
            /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: com.oplus.aiunit.vision.ptb<Data> */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                int i = message.what;
                gub<Data> gub = this.f4758a;
                if (i == 1) {
                    gub.b.a(message.obj);
                } else if (i == 2) {
                    gub.d = true;
                    gub.f = SystemClock.elapsedRealtime();
                    gub.g = gub.b.b(message.obj);
                } else if (i != 3) {
                    kg8.o("LoadingTimer", "initHandler error msg:" + message, null);
                } else {
                    gub.b.c(message.obj);
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(gub<Data> gub) {
            super(0);
            this.this$0 = gub;
        }

        @Override // kotlin.jvm.functions.Function0
        public final HandlerC0218a invoke() {
            this.this$0.h = true;
            return new HandlerC0218a(this.this$0, Looper.getMainLooper());
        }
    }

    public gub(long j, ptb<Data> ptb) {
        Intrinsics.checkNotNullParameter(ptb, "listener");
        this.f4757a = j;
        this.b = ptb;
    }

    public final void a() {
        if (this.h) {
            c().removeMessages(1);
            c().removeMessages(2);
            c().removeMessages(3);
        }
    }

    public final void b(Data data) {
        if (!this.e) {
            kg8.K("LoadingTimer", "endTiming, no start timing!", null);
            return;
        }
        this.e = false;
        c().removeMessages(2);
        Message obtain = Message.obtain();
        obtain.obj = data;
        boolean z = this.d;
        ptb<Data> ptb = this.b;
        if (z) {
            this.d = false;
            long j = this.g;
            if (j > 0) {
                long elapsedRealtime = (this.f + j) - SystemClock.elapsedRealtime();
                c().removeMessages(3);
                obtain.what = 3;
                if (elapsedRealtime > 0) {
                    c().sendMessageDelayed(obtain, elapsedRealtime);
                } else if (s6o.j()) {
                    ptb.c(data);
                } else {
                    c().sendMessage(obtain);
                }
            }
        } else {
            c().removeMessages(1);
            if (s6o.j()) {
                ptb.a(data);
                return;
            }
            obtain.what = 1;
            c().sendMessage(obtain);
        }
    }

    public final a.HandlerC0218a c() {
        return (a.HandlerC0218a) this.c.getValue();
    }

    public final void d(Data data) {
        if (this.e) {
            kg8.K("LoadingTimer", "startTiming, repeat start and cancel existing timing!", null);
        }
        this.e = true;
        a();
        this.d = false;
        c().removeMessages(2);
        a.HandlerC0218a c = c();
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = data;
        c.sendMessageDelayed(obtain, this.f4757a);
    }
}
