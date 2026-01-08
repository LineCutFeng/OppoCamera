package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import java.util.LinkedList;

/* compiled from: QueueLoader.java */
/* loaded from: classes10.dex */
public final class jci<T> implements na1.c<T> {
    public final LinkedList<a> b = new LinkedList<>();
    public int c = 1;

    /* renamed from: a  reason: collision with root package name */
    public final na1 f5840a = new na1(1, "queue");

    /* compiled from: QueueLoader.java */
    /* loaded from: classes10.dex */
    public class a<T> implements na1.b<T>, na1.a<T> {

        /* renamed from: a  reason: collision with root package name */
        public final na1.b<T> f5841a;
        public final na1.c c;
        public na1.a<T> d;
        public volatile boolean b = false;
        public T e = null;

        public a(na1.b bVar, na1.c cVar) {
            this.f5841a = bVar;
            this.c = cVar;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean a() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final T b(na1.d dVar) {
            try {
                if (this.f5841a.a() && !this.b) {
                    this.e = this.f5841a.b(dVar);
                }
                this.f5841a.onRelease();
                na1.c cVar = this.c;
                if (cVar != null) {
                    cVar.a(this.e);
                }
                synchronized (this) {
                    try {
                        notifyAll();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    kg8.M("JobWrapper", th2);
                    na1.c cVar2 = this.c;
                    if (cVar2 != null) {
                        cVar2.a(this.e);
                    }
                    synchronized (this) {
                        try {
                            notifyAll();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    na1.c cVar3 = this.c;
                    if (cVar3 != null) {
                        cVar3.a(this.e);
                    }
                    synchronized (this) {
                        try {
                            notifyAll();
                            throw th4;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            }
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.na1.a
        public final synchronized void cancel() {
            if (!this.b) {
                na1.a<T> aVar = this.d;
                if (aVar != null) {
                    aVar.cancel();
                }
                this.b = true;
            }
        }

        @Override // com.oplus.aiunit.vision.na1.b
        public final boolean onRelease() {
            return false;
        }
    }

    @Override // com.oplus.aiunit.vision.na1.c
    public final synchronized void a(T t) {
        this.c++;
        b();
    }

    public final synchronized void b() {
        boolean isShutdown;
        na1 na1 = this.f5840a;
        synchronized (na1) {
            isShutdown = na1.f7504a.isShutdown();
        }
        if (!isShutdown) {
            while (this.c > 0 && !this.b.isEmpty()) {
                a removeFirst = this.b.removeFirst();
                if (removeFirst != null && !removeFirst.b) {
                    this.c--;
                    na1.e a2 = this.f5840a.a(removeFirst, this);
                    synchronized (removeFirst) {
                        removeFirst.d = a2;
                    }
                }
            }
        }
    }
}
