package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.aiunit.vision.mtb;

/* compiled from: LoadingHelper.java */
/* loaded from: classes9.dex */
public class rtb {

    /* renamed from: a  reason: collision with root package name */
    public c f9614a;
    public ff b;
    public qim c;
    public final int d;
    public final Context e;
    public final a f;
    public mtb g;
    public long h;

    /* compiled from: LoadingHelper.java */
    /* loaded from: classes9.dex */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            rtb rtb = rtb.this;
            if (i == 1) {
                a aVar = rtb.f;
                aVar.removeCallbacks(rtb.b);
                aVar.post(rtb.b);
            } else if (i == 2) {
                a aVar2 = rtb.f;
                aVar2.removeCallbacks(rtb.b);
                aVar2.removeCallbacks(rtb.c);
                mtb mtb = rtb.g;
                if (mtb != null && mtb.f()) {
                    aVar2.post(rtb.c);
                }
            } else if (i == 3) {
                sendEmptyMessageDelayed(2, ((Long) message.obj).longValue() - (System.currentTimeMillis() - rtb.h));
            }
            super.handleMessage(message);
        }
    }

    /* compiled from: LoadingHelper.java */
    /* loaded from: classes9.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            rtb rtb = rtb.this;
            rtb.getClass();
            rtb.b = new ff(rtb, 2);
            rtb.c = new qim(rtb, 4);
        }
    }

    /* compiled from: LoadingHelper.java */
    /* loaded from: classes9.dex */
    public interface c {
        void i();
    }

    public rtb(Context context, int i) {
        this(context);
        this.d = i;
    }

    public final void a(long j) {
        c();
        this.f.sendEmptyMessageDelayed(2, j);
    }

    public final boolean b() {
        mtb mtb = this.g;
        if (mtb == null || !mtb.f()) {
            return false;
        }
        return true;
    }

    public final synchronized void c() {
        this.f.removeMessages(1);
        this.f.removeMessages(2);
        this.f.removeMessages(3);
    }

    public final void e(long j) {
        c();
        this.f.sendEmptyMessageDelayed(1, j);
    }

    public mtb f(Context context) {
        mtb.a aVar = new mtb.a(context, false);
        aVar.k(this.d);
        aVar.e(false);
        mtb mtb = (mtb) aVar.a();
        mtb.k();
        COUIThemeOverlay.getInstance().applyThemeOverlays(mtb.d());
        return mtb;
    }

    public rtb(Context context) {
        this.b = null;
        this.c = null;
        this.h = 0;
        this.e = context;
        a aVar = new a(context.getMainLooper());
        this.f = aVar;
        aVar.post(new b());
    }

    public void d(mtb mtb) {
    }

    public void g(RectF rectF) {
    }
}
