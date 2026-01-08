package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.jci;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;

/* compiled from: TaskManager.java */
/* loaded from: classes10.dex */
public final class rtl {

    /* renamed from: a  reason: collision with root package name */
    public final re8 f9624a;
    public final jci b = new jci();
    public final np4 c = new np4();

    public rtl(q8h q8h) {
        this.f9624a = new re8(q8h);
    }

    public final re8.c a(re8.a aVar) {
        re8.c c;
        re8 re8 = this.f9624a;
        synchronized (re8) {
            c = re8.c(aVar, null);
        }
        return c;
    }

    public final re8.c b(re8.a aVar, na1.c cVar) {
        return this.f9624a.c(aVar, cVar);
    }

    public final na1.e c(na1.b bVar, na1.c cVar) {
        return this.c.f7693a.a(bVar, cVar);
    }

    public final jci.a d(na1.b bVar, na1.c cVar) {
        boolean isShutdown;
        jci jci = this.b;
        synchronized (jci) {
            na1 na1 = jci.f5840a;
            synchronized (na1) {
                isShutdown = na1.f7504a.isShutdown();
            }
            if (isShutdown) {
                return null;
            }
            jci.a aVar = new jci.a(bVar, cVar);
            jci.b.add(aVar);
            jci.b();
            return aVar;
        }
    }
}
