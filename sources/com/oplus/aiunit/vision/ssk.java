package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.rsk;

/* compiled from: SingletonConnectivityReceiver.java */
/* loaded from: classes5.dex */
public final class ssk implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f10062a;
    public final /* synthetic */ rsk.c.a b;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    public ssk(rsk.c.a aVar, boolean z) {
        this.b = aVar;
        this.f10062a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rsk.c.a aVar = this.b;
        aVar.getClass();
        l9n.a();
        rsk.c cVar = rsk.c.this;
        boolean z = cVar.f9608a;
        boolean z2 = this.f10062a;
        cVar.f9608a = z2;
        if (z != z2) {
            cVar.b.a(z2);
        }
    }
}
