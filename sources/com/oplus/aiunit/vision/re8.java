package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.na1;
import com.oplus.gallery.photoeditor.gl.widget.a;
import java.util.LinkedList;

/* compiled from: GLESLoader.java */
/* loaded from: classes10.dex */
public final class re8<T> extends a.AbstractC0968a implements na1.c<T> {
    public final LinkedList<c> c = new LinkedList<>();
    public final com.oplus.gallery.photoeditor.gl.widget.a d;

    /* compiled from: GLESLoader.java */
    /* loaded from: classes10.dex */
    public interface a<T> {
        boolean a(c cVar);

        Object b(c cVar);

        boolean onRelease();
    }

    /* compiled from: GLESLoader.java */
    /* loaded from: classes10.dex */
    public interface b extends na1.d {
    }

    /* compiled from: GLESLoader.java */
    /* loaded from: classes10.dex */
    public class c<T> implements a<T>, na1.a<T>, b {

        /* renamed from: a  reason: collision with root package name */
        public final a<T> f9394a;
        public final na1.c c;
        public pe8 d;
        public volatile boolean b = false;
        public T e = null;

        public c(a aVar, na1.c cVar) {
            this.f9394a = aVar;
            this.c = cVar;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean a(c cVar) {
            return true;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final Object b(c cVar) {
            try {
                if (this.f9394a.a(cVar) && !this.b) {
                    this.e = (T) this.f9394a.b(cVar);
                }
                this.f9394a.onRelease();
                na1.c cVar2 = this.c;
                if (cVar2 != null) {
                    cVar2.a(this.e);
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
                    na1.c cVar3 = this.c;
                    if (cVar3 != null) {
                        cVar3.a(this.e);
                    }
                    synchronized (this) {
                        try {
                            notifyAll();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    na1.c cVar4 = this.c;
                    if (cVar4 != null) {
                        cVar4.a(this.e);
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
        public final void cancel() {
            if (!this.b) {
                synchronized (this) {
                    this.b = true;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.na1.d
        public final boolean isCancelled() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.re8.a
        public final boolean onRelease() {
            return true;
        }
    }

    public re8(q8h q8h) {
        this.d = null;
        this.d = q8h.e1();
    }

    @Override // com.oplus.gallery.photoeditor.gl.widget.a.AbstractC0968a
    public final boolean b(uf8 uf8) {
        c cVar;
        boolean z = true;
        if (uf8 == null) {
            return true;
        }
        while (true) {
            synchronized (this) {
                if (this.c.peek() == null) {
                    cVar = null;
                } else {
                    cVar = this.c.pop();
                }
            }
            if (cVar == null) {
                break;
            }
            cVar.d = uf8;
            cVar.b(cVar);
        }
        synchronized (this) {
            if (this.c.isEmpty()) {
                z = false;
            }
        }
        return z;
    }

    public final synchronized c c(a aVar, na1.c cVar) {
        c cVar2 = new c(aVar, cVar);
        this.c.offer(cVar2);
        synchronized (this) {
            if (this.d != null && !this.c.isEmpty()) {
                this.d.b(this);
            }
        }
        return cVar2;
        return cVar2;
    }

    @Override // com.oplus.aiunit.vision.na1.c
    public final void a(T t) {
    }
}
