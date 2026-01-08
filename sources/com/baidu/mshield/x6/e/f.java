package com.baidu.mshield.x6.e;

import android.content.Context;
import com.baidu.mshield.b.a.d;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.f.c;

/* compiled from: NetworkGoodDataFail.java */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static volatile f f1022a;
    public final Context b;
    public final Runnable c = new a();

    /* compiled from: NetworkGoodDataFail.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = f.this;
                fVar.a(fVar.b);
            } catch (Throwable th) {
                com.baidu.mshield.x6.f.f.b(th);
            }
        }
    }

    public f(Context context) {
        this.b = context;
    }

    public static f b(Context context) {
        if (f1022a == null) {
            synchronized (f.class) {
                if (f1022a == null) {
                    f1022a = new f(context);
                }
            }
        }
        return f1022a;
    }

    public synchronized void a(long j) {
        try {
            com.baidu.mshield.b.c.a.a("startCheckDelayTime=" + j);
            c.b().postDelayed(this.c, j);
        } catch (Throwable th) {
            try {
                com.baidu.mshield.x6.f.f.b(th);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(Context context) {
        try {
            if (d.b(context)) {
                com.baidu.mshield.b.c.a.a(" doDelayWork ");
                b bVar = new b(context);
                if (!com.baidu.mshield.x6.f.f.c().equals(bVar.c())) {
                    h.a(context).a(1, true);
                }
                if (!bVar.n() && !h.b) {
                    h.a(context).a(4);
                }
            }
        } catch (Throwable th) {
            com.baidu.mshield.x6.f.f.b(th);
        }
    }
}
