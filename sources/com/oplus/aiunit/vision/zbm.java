package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jwb;
import com.oplus.aiunit.vision.r0m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: TimelineLocalMediaThreadPool.java */
/* loaded from: classes9.dex */
public final class zbm {

    /* renamed from: a  reason: collision with root package name */
    public final ThreadPoolExecutor f12924a;
    public final ArrayList b = new ArrayList();
    public final LinkedBlockingDeque c;

    /* compiled from: TimelineLocalMediaThreadPool.java */
    /* loaded from: classes9.dex */
    public interface a<T> extends r0m.b<T> {
    }

    public zbm() {
        new LinkedList();
        LinkedBlockingDeque linkedBlockingDeque = new LinkedBlockingDeque();
        this.c = linkedBlockingDeque;
        this.f12924a = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, linkedBlockingDeque);
    }

    /* compiled from: TimelineLocalMediaThreadPool.java */
    /* loaded from: classes9.dex */
    public class b<T> implements Runnable, qd8<T>, r0m.c {

        /* renamed from: a  reason: collision with root package name */
        public final a<T> f12925a;
        public final vd8 b;
        public boolean c;
        public jwb.a d;

        public b(nwb nwb, nwb nwb2) {
            this.f12925a = nwb;
            this.b = nwb2;
        }

        @Override // com.oplus.aiunit.vision.r0m.c
        public final boolean c(int i) {
            return false;
        }

        @Override // com.oplus.aiunit.vision.qd8
        public final synchronized T get() {
            while (!this.c) {
                try {
                    wait();
                } catch (Exception e) {
                    kg8.K("TimelineLocalMediaThreadPool", "ingore exception", e);
                }
            }
            return (T) this.d;
        }

        @Override // com.oplus.aiunit.vision.qd8, com.oplus.aiunit.vision.r0m.c
        public final boolean isCancelled() {
            return false;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            if (!zbm.this.b.contains(Long.valueOf(((nwb) this.f12925a).b()))) {
                try {
                    obj = ((nwb) this.f12925a).a(this);
                } catch (Exception unused) {
                    kg8.K("TimelineLocalMediaThreadPool", "run, Exception in running a job", null);
                    obj = null;
                }
                synchronized (this) {
                    this.d = (jwb.a) obj;
                    this.c = true;
                    notifyAll();
                }
                if (obj != null) {
                    zbm.this.b.add(Long.valueOf(((nwb) this.f12925a).b()));
                    zbm zbm = zbm.this;
                    long b = ((nwb) this.f12925a).b();
                    synchronized (zbm) {
                        Iterator it = zbm.c.iterator();
                        while (it.hasNext()) {
                            long b2 = ((nwb) ((b) it.next()).f12925a).b();
                            if (b == b2) {
                                kg8.e("TimelineLocalMediaThreadPool", "cutDownTasks, date: " + b2, null);
                                it.remove();
                            }
                        }
                    }
                }
                vd8 vd8 = this.b;
                if (vd8 != null) {
                    vd8.c(this);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.r0m.c
        public final void a(r0m.a aVar) {
        }
    }
}
