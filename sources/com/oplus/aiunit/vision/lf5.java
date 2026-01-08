package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.oplus.aiunit.vision.lf5;
import com.oplus.aiunit.vision.r0m;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* compiled from: DetailsAddressResolver.java */
/* loaded from: classes8.dex */
public final class lf5 {
    public static final boolean g = fo7.h("detail.address.single.thread", true);
    public c b;
    public Deferred<eq4> c;
    public b d;
    public Handler e;

    /* renamed from: a  reason: collision with root package name */
    public final Object f6740a = new Object();
    public Locale f = Locale.getDefault();

    /* compiled from: DetailsAddressResolver.java */
    /* loaded from: classes8.dex */
    public class a implements r0m.b<eq4> {

        /* renamed from: a  reason: collision with root package name */
        public final double[] f6741a;

        public a(double[] dArr) {
            this.f6741a = dArr;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final eq4 a(r0m.c cVar) {
            eq4 b;
            try {
                cVar.c(2);
                synchronized (lf5.this.f6740a) {
                    double[] dArr = this.f6741a;
                    double d = ((double) ((int) (dArr[0] * 1000000.0d))) / 1000000.0d;
                    dArr[0] = d;
                    double d2 = ((double) ((int) (dArr[1] * 1000000.0d))) / 1000000.0d;
                    dArr[1] = d2;
                    b = tyb.f10576a.b(d, d2, 3);
                }
                return b;
            } finally {
                cVar.c(0);
            }
        }
    }

    /* compiled from: DetailsAddressResolver.java */
    /* loaded from: classes8.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final double[] f6742a;
        public volatile boolean b = false;

        public b(double[] dArr) {
            this.f6742a = dArr;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (lf5.this.f6740a) {
                double[] dArr = this.f6742a;
                double d = ((double) ((int) (dArr[0] * 1000000.0d))) / 1000000.0d;
                dArr[0] = d;
                double d2 = ((double) ((int) (dArr[1] * 1000000.0d))) / 1000000.0d;
                dArr[1] = d2;
                eq4 b = tyb.f10576a.b(d, d2, 3);
                String str = null;
                lf5.this.d = null;
                if (!this.b) {
                    lf5 lf5 = lf5.this;
                    if (b != null) {
                        lf5.getClass();
                        str = b.e(", ", 0, 6, true);
                    }
                    c cVar = lf5.b;
                    if (cVar != null) {
                        cVar.a(str, b);
                    }
                }
            }
        }
    }

    /* compiled from: DetailsAddressResolver.java */
    /* loaded from: classes8.dex */
    public interface c {
        void a(String str, eq4 eq4);
    }

    public lf5(Context context) {
        context.getApplicationContext();
        if (g) {
            HandlerThread handlerThread = new HandlerThread("DetailsGeocoder");
            handlerThread.start();
            Looper looper = handlerThread.getLooper();
            if (looper != null) {
                this.e = new Handler(looper);
                return;
            }
            throw new NullPointerException("looper is null");
        }
    }

    public final void a() {
        this.b = null;
        Deferred<eq4> deferred = this.c;
        if (deferred != null) {
            deferred.cancel((CancellationException) null);
        }
        b bVar = this.d;
        if (bVar != null) {
            bVar.b = true;
        }
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    public final void b(double[] dArr, c cVar) {
        this.b = cVar;
        if (!g) {
            this.c = ew4.a(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new a(dArr), new vd8() { // from class: com.oplus.aiunit.vision.kf5
                @Override // com.oplus.aiunit.vision.vd8
                public final void c(qd8 qd8) {
                    lf5 lf5 = lf5.this;
                    String str = null;
                    lf5.c = null;
                    if (!qd8.isCancelled()) {
                        eq4 eq4 = (eq4) qd8.get();
                        if (eq4 != null) {
                            str = eq4.e(", ", 0, 6, true);
                        }
                        lf5.c cVar2 = lf5.b;
                        if (cVar2 != null) {
                            cVar2.a(str, eq4);
                        }
                    }
                }
            });
            return;
        }
        Handler handler = this.e;
        if (handler != null) {
            b bVar = new b(dArr);
            this.d = bVar;
            handler.post(bVar);
            return;
        }
        kg8.K("DetailsAddressResolver", "mWorkHandler is null, so resolver job don`t start!", null);
    }
}
