package com.oplus.aiunit.vision;

import com.heytap.common.iinterface.SpeedListener;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpeedDetector.kt */
/* loaded from: classes6.dex */
public final class p3l extends Lambda implements Function0<Runnable> {
    final /* synthetic */ r3l this$0;

    /* compiled from: SpeedDetector.kt */
    /* loaded from: classes6.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ p3l f8330a;

        public a(p3l p3l) {
            this.f8330a = p3l;
        }

        @Override // java.lang.Runnable
        public final void run() {
            double andSet = (((double) ((AtomicLong) this.f8330a.this$0.f.getValue()).getAndSet(0)) / ((double) this.f8330a.this$0.k)) * 0.9765625d;
            double andSet2 = (((double) ((AtomicLong) this.f8330a.this$0.e.getValue()).getAndSet(0)) / ((double) this.f8330a.this$0.k)) * 0.9765625d;
            double d = (double) 1024;
            this.f8330a.this$0.d = (long) (andSet * d);
            this.f8330a.this$0.c = (long) (d * andSet2);
            if (this.f8330a.this$0.f9267a <= 0) {
                r3l r3l = this.f8330a.this$0;
                r3l.f9267a = r3l.c;
            }
            if (this.f8330a.this$0.b <= 0) {
                r3l r3l2 = this.f8330a.this$0;
                r3l2.b = r3l2.d;
            }
            SpeedListener speedListener = this.f8330a.this$0.j;
            if (speedListener != null) {
                speedListener.upSpeedCallback(andSet, this.f8330a.this$0.l.c);
            }
            SpeedListener speedListener2 = this.f8330a.this$0.j;
            if (speedListener2 != null) {
                speedListener2.downSpeedCallback(andSet2, this.f8330a.this$0.l.d);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public p3l(r3l r3l) {
        super(0);
        this.this$0 = r3l;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Runnable invoke() {
        return new a(this);
    }
}
