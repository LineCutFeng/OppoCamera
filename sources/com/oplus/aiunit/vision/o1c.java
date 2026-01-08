package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: LottieTask.java */
/* loaded from: classes.dex */
public final class o1c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p1c f7867a;

    public o1c(p1c p1c) {
        this.f7867a = p1c;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        if (this.f7867a.d != null) {
            n1c<T> n1c = this.f7867a.d;
            V v = n1c.f7408a;
            if (v != 0) {
                p1c p1c = this.f7867a;
                synchronized (p1c) {
                    Iterator it = new ArrayList(p1c.f8311a).iterator();
                    while (it.hasNext()) {
                        ((j1c) it.next()).onResult(v);
                    }
                }
                return;
            }
            p1c p1c2 = this.f7867a;
            Throwable th = n1c.b;
            synchronized (p1c2) {
                ArrayList arrayList = new ArrayList(p1c2.b);
                if (arrayList.isEmpty()) {
                    p0c.c("Lottie encountered an error but no failure listener was added:", th);
                    return;
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((j1c) it2.next()).onResult(th);
                }
            }
        }
    }
}
