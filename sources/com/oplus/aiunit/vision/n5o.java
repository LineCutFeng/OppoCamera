package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: WorkThread.java */
/* loaded from: classes11.dex */
public final class n5o extends HandlerThread {
    public static final /* synthetic */ int d = 0;

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7444a = new ArrayList();
    public final SparseArray<a> b = new SparseArray<>();
    public Handler c;

    /* compiled from: WorkThread.java */
    /* loaded from: classes11.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Runnable f7445a;
        public final long b = 300000;

        public a(@NonNull uyb uyb) {
            this.f7445a = uyb;
        }
    }

    /* compiled from: WorkThread.java */
    /* loaded from: classes11.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final n5o f7446a = new n5o();
    }

    public n5o() {
        super("OplusTrack-thread");
        start();
    }

    public static void a(Runnable runnable) {
        n5o n5o = b.f7446a;
        synchronized (n5o) {
            Handler handler = n5o.c;
            if (handler != null) {
                handler.post(runnable);
            } else {
                n5o.f7444a.add(runnable);
            }
        }
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        super.onLooperPrepared();
        Looper looper = getLooper();
        if (looper == null) {
            Log.e("OplusTrack-".concat("WorkThread"), "onLooperPrepared, but looper is null");
            return;
        }
        synchronized (this) {
            this.c = new Handler(looper);
            Iterator it = this.f7444a.iterator();
            while (it.hasNext()) {
                this.c.post((Runnable) it.next());
            }
            this.f7444a.clear();
            for (int i = 0; i < this.b.size(); i++) {
                a valueAt = this.b.valueAt(i);
                this.c.postDelayed(valueAt.f7445a, valueAt.b);
            }
            this.b.clear();
        }
    }
}
